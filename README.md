# SOS Intervention

Mini-projet DS2 — Développement Mobile — 3ème BI, FSEGT (2026-2027)

**Réalisé par : Eya Riahi** (travail individuel)

---

## Description

Application Android native (Java) qui sert d'annuaire d'intervenants pour les urgences domestiques : plombiers, serruriers, électriciens, réparateurs de machines à café, réparateurs télécom, vitriers et réparateurs électroménager.

---

## Fonctionnalités demandées par l'énoncé

### Modèle de données

- Classe `Expert` avec les attributs : `nom`, `specialite`, `tarifHoraire`, `telephone`, `email`, `latitude`, `longitude`, `estDisponible`, `iconeResId`.
- `ArrayList<Expert>` de 12 experts (disponibles et indisponibles) chargée au lancement.

### Activité 1 : l'annuaire (`MainActivity`)

- CheckBox « Afficher uniquement les disponibles » en haut de l'écran.
- `ListView` alimentée par `ExpertAdapter`, qui hérite de `ArrayAdapter<Expert>`.
- Chaque ligne (`item_expert.xml`) affiche l'icône, le nom en gras, la spécialité, le tarif (ex. : 45 DT/h) et une pastille verte ou rouge.
- Règle dans `getView()` : un expert indisponible dont le tarif est strictement supérieur à 50 DT a un fond gris clair et un tarif rouge barré.
- Le filtre met à jour l'adapter existant, sans créer de nouvelle instance de `ExpertAdapter`.
- Un clic ouvre `DetailActivity` par Intent explicite, avec toutes les informations de l'expert et sa position dans la liste affichée.

### Activité 2 : la fiche d'intervention (`DetailActivity`)

- Profil complet de l'expert et rang dans la liste (ex. : « Intervenant n°4 sur 12 »).
- Trois actions par Intents implicites :
    - **Appeler** : composeur pré-rempli (`ACTION_DIAL`) ;
    - **Localiser** : application de cartographie sur les coordonnées GPS (`geo:`) ;
    - **Demander un devis** : e-mail ou SMS (`ACTION_SENDTO`) avec destinataire, objet et message mentionnant le nom et la spécialité.

### Contraintes respectées

- `ListView` et classe héritant de `ArrayAdapter` utilisées.
- Rafraîchissement du filtre sans réinstancier l'adapter (`clear()`, `addAll()`, `notifyDataSetChanged()`).
- `intent.resolveActivity(getPackageManager())` vérifié avant chaque `startActivity()` implicite, avec un Toast explicite sinon.
- Toutes les clés `putExtra` sont préfixées par les initiales `ER_` (ex. : `ER_EXPERT_NOM`, `ER_EXPERT_TARIF`).
- Le message `ACTION_SENDTO` se termine par la signature **Eya Riahi**.
- Code commenté en arabe avec les chiffres.

---

## Fonctionnalités en plus

L'énoncé autorise l'ajout de fonctionnalités non demandées (« liberté totale »).

### Écran 1 – L'annuaire (`MainActivity`)

1. Recherche instantanée par nom ou par spécialité, qui ignore les accents (« electricien » trouve « Électricien »).
2. Chips de spécialités (Plomberie, Serrurerie, Électricité…) pour filtrer la liste.
3. Tri par tarif : croissant (Tarif ↑) ou décroissant (Tarif ↓).
4. Note sur 5 étoiles pour chaque expert (attribut `note` ajouté à la classe `Expert`).
5. Compteur « X experts trouvés ».
6. Message « Aucun expert ne correspond à votre recherche » quand la liste est vide.
7. Bouton flottant **SOS urgence** : ouvre directement la fiche de l'expert disponible le moins cher (le mieux noté en cas d'égalité).
8. Design en cartes arrondies, avec un cercle de couleur derrière chaque icône et le statut « Dispo » ou « Occupé » écrit à côté de la pastille.

### Écran 2 – La fiche d'intervention (`DetailActivity`)

9. Bandeau bleu avec l'icône, la note en étoiles et le rang.
10. Badge de disponibilité (vert ou rouge) et alerte jaune si l'expert est occupé.
11. Estimateur de coût : un curseur de 1 à 8 heures calcule « tarif × heures + 10 DT de déplacement ».
12. Choix du canal pour le devis : par e-mail **ou** par SMS.
13. La durée et le budget estimés sont ajoutés automatiquement dans le message du devis.
14. Bouton **Partager le contact** (`ACTION_SEND`), lui aussi sécurisé par `resolveActivity()` et un Toast.
15. Bouton retour (flèche) dans le bandeau.

### Organisation du travail

16. Une branche Git par partie du projet, fusionnées à la fin dans `master` :

| Branche | Contenu |
|---|---|
| `feature/modele-expert` | Couleurs, styles, drawables et icônes |
| `feature/adapter-liste` | Layouts, classe `Expert` et `ExpertAdapter` |
| `feature/main-activity` | Annuaire : filtre, recherche, chips, tri, navigation et bouton SOS |
| `feature/detail-activity` | Fiche d'intervention, Intents implicites et manifest |