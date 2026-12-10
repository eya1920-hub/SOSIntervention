package com.example.sosintervention;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.content.Intent;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

// 1 MainActivity : l annuaire (l liste mta3 les experts +  filtre)
public class MainActivity extends AppCompatActivity {

    // 2 les clés mta3 putExtra : lezem yebdew b les initiales ER (Eya Riahi) en majuscules
    public static final String ER_EXPERT_NOM = "ER_EXPERT_NOM";
    public static final String ER_EXPERT_SPECIALITE = "ER_EXPERT_SPECIALITE";
    public static final String ER_EXPERT_TARIF = "ER_EXPERT_TARIF";
    public static final String ER_EXPERT_TELEPHONE = "ER_EXPERT_TELEPHONE";
    public static final String ER_EXPERT_EMAIL = "ER_EXPERT_EMAIL";
    public static final String ER_EXPERT_LATITUDE = "ER_EXPERT_LATITUDE";
    public static final String ER_EXPERT_LONGITUDE = "ER_EXPERT_LONGITUDE";
    public static final String ER_EXPERT_DISPONIBLE = "ER_EXPERT_DISPONIBLE";
    public static final String ER_EXPERT_ICONE = "ER_EXPERT_ICONE";
    public static final String ER_EXPERT_NOTE = "ER_EXPERT_NOTE";
    public static final String ER_EXPERT_POSITION = "ER_EXPERT_POSITION";
    public static final String ER_EXPERT_TOTAL = "ER_EXPERT_TOTAL";

    // 3 les modes mta3  tri  aa tarif
    private static final int TRI_AUCUN = 0;
    private static final int TRI_CROISSANT = 1;
    private static final int TRI_DECROISSANT = 2;

    // 4 tousLesExperts :  liste  kemla (12 experts), ma tetbadalch
    private ArrayList<Expert> tousLesExperts;

    // 5 adapter we7ed bark : na3mlouh mara wa7da w ba3d nbadlou ken l contenu mte3ou
    private ExpertAdapter adapter;

    // 6 les vues li nesta3mlouhom fel filtre
    private TextView tvCompteur;
    private TextView tvTri;
    private CheckBox cbDisponibles;
    private EditText etRecherche;

    // 7 l filtre mta3  spécialité  et mode  tri
    private int specialiteChoisie = 0;
    private int modeTri = TRI_AUCUN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 8 chargement  mtaa les experts fel mémoire wa9t l lancement
        tousLesExperts = chargerExperts();

        // 9 nejbdou les vues mel layout b les ids mte3hom
        ListView lvExperts = findViewById(R.id.er_lv_experts);
        tvCompteur = findViewById(R.id.er_tv_compteur);
        tvTri = findViewById(R.id.er_tv_tri);
        cbDisponibles = findViewById(R.id.er_cb_disponibles);
        etRecherche = findViewById(R.id.er_et_recherche);
        ChipGroup cgSpecialites = findViewById(R.id.er_cg_specialites);
        ExtendedFloatingActionButton fabSos = findViewById(R.id.er_fab_sos);

        // 10 na3mlou l adapter MARA WA7DA b copie mta3 l liste
        //    (copie 5ater adapter.clear() yfasa5 l liste li 3andou)
        adapter = new ExpertAdapter(this, new ArrayList<>(tousLesExperts));
        lvExperts.setAdapter(adapter);

        // 11 ki tabda liste fergha, afficher un msg "aucun résultat"
        lvExperts.setEmptyView(findViewById(R.id.er_tv_vide));

        // 12 L FILTRE (imposé) : kol ma ncochiw wala na7iw l coche,
        //    nbadlou l contenu mta3 nafs l adapter (bla new ExpertAdapter)
        cbDisponibles.setOnCheckedChangeListener((bouton, coche) -> appliquerFiltres());

        // 13 l recherche (bonus) : kol 7arf yetkteb, n3awdou nfiltriw
        etRecherche.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) { }
            @Override public void onTextChanged(CharSequence s, int a, int b, int c) {
                appliquerFiltres();
            }
            @Override public void afterTextChanged(Editable s) { }
        });

        // 14 l tri (bonus) : kol clic ybadel l mode (par défaut -> croissant -> décroissant)
        tvTri.setOnClickListener(v -> {
            modeTri = (modeTri + 1) % 3;
            majTexteTri();
            appliquerFiltres();
        });

        // 15 les chips mta3 les spécialités (bonus)
        creerChips(cgSpecialites);

        // 16 clic 3al expert (imposé) : n7elou l fiche b Intent explicite
        lvExperts.setOnItemClickListener((parent, view, position, id) -> ouvrirFiche(position));

        // 16.1 bouton SOS (bonus) : yal9a a9al expert disponible soum w y7el l fiche mte3ou
        fabSos.setOnClickListener(v -> lancerSos());

        appliquerFiltres();
    }

    // 17 appliquerFiltres : t7adher l liste affichée w t7otha fi NAFS l adapter
    private void appliquerFiltres() {
        String recherche = normaliser(etRecherche.getText().toString().trim());
        boolean uniquementDispo = cbDisponibles.isChecked();

        // 17.1 nchoufou kol expert ken y3adi les filtres l koll
        ArrayList<Expert> resultat = new ArrayList<>();
        for (Expert e : tousLesExperts) {
            if (uniquementDispo && !e.isEstDisponible()) continue;
            if (specialiteChoisie != 0 && e.getIconeResId() != specialiteChoisie) continue;
            if (!recherche.isEmpty()
                    && !normaliser(e.getNom()).contains(recherche)
                    && !normaliser(e.getSpecialite()).contains(recherche)) continue;
            resultat.add(e);
        }

        // 17.2 l tri 3al tarif
        if (modeTri == TRI_CROISSANT) {
            Collections.sort(resultat, (a, b) -> Double.compare(a.getTarifHoraire(), b.getTarifHoraire()));
        } else if (modeTri == TRI_DECROISSANT) {
            Collections.sort(resultat, (a, b) -> Double.compare(b.getTarifHoraire(), a.getTarifHoraire()));
        }

        // 17.3 nbadlou l contenu mta3 l adapter li mawjoud (bla new ExpertAdapter)
        adapter.clear();
        adapter.addAll(resultat);
        adapter.notifyDataSetChanged();

        mettreAJourCompteur();
    }

    // 18 ouvrirFiche : nab3thou kol les infos mta3 l expert l DetailActivity b Intent explicite
    private void ouvrirFiche(int position) {
        Expert expert = adapter.getItem(position);
        if (expert == null) {
            return;
        }

        // 18.1 Intent explicite : na3rfou b dhabt l activité li bech tet7al (DetailActivity)
        Intent intent = new Intent(MainActivity.this, DetailActivity.class);
        intent.putExtra(ER_EXPERT_NOM, expert.getNom());
        intent.putExtra(ER_EXPERT_SPECIALITE, expert.getSpecialite());
        intent.putExtra(ER_EXPERT_TARIF, expert.getTarifHoraire());
        intent.putExtra(ER_EXPERT_TELEPHONE, expert.getTelephone());
        intent.putExtra(ER_EXPERT_EMAIL, expert.getEmail());
        intent.putExtra(ER_EXPERT_LATITUDE, expert.getLatitude());
        intent.putExtra(ER_EXPERT_LONGITUDE, expert.getLongitude());
        intent.putExtra(ER_EXPERT_DISPONIBLE, expert.isEstDisponible());
        intent.putExtra(ER_EXPERT_ICONE, expert.getIconeResId());
        intent.putExtra(ER_EXPERT_NOTE, expert.getNote());

        // 18.2 l position fel liste AFFICHÉE (+1 5ater l index yebda men 0)
        //      w 3add les experts affichés, bech n9oulou "Intervenant n°4 sur 12"
        intent.putExtra(ER_EXPERT_POSITION, position + 1);
        intent.putExtra(ER_EXPERT_TOTAL, adapter.getCount());

        // 18.3 n7elou l fiche
        startActivity(intent);
    }

    // 18 bis lancerSos : fi west l liste affichée, yal9a l expert disponible
    //    li tarifou a9al (w ken ta3adoul, li 3andou a7sen note)
    private void lancerSos() {
        int meilleur = -1;
        for (int i = 0; i < adapter.getCount(); i++) {
            Expert e = adapter.getItem(i);
            if (e == null || !e.isEstDisponible()) continue;
            if (meilleur == -1) {
                meilleur = i;
                continue;
            }
            Expert m = adapter.getItem(meilleur);
            if (m == null
                    || e.getTarifHoraire() < m.getTarifHoraire()
                    || (e.getTarifHoraire() == m.getTarifHoraire() && e.getNote() > m.getNote())) {
                meilleur = i;
            }
        }

        // 18 bis.1 ken ma famech 7ad disponible, nwarriw Toast
        if (meilleur == -1) {
            Toast.makeText(this, "Aucun expert disponible dans la liste affichée.",
                    Toast.LENGTH_LONG).show();
            return;
        }

        // 18 bis.2 nwarriw esm l expert w n7elou l fiche mte3ou
        Expert choisi = adapter.getItem(meilleur);
        if (choisi != null) {
            Toast.makeText(this, "SOS : " + choisi.getNom() + " est disponible au meilleur tarif.",
                    Toast.LENGTH_SHORT).show();
        }
        ouvrirFiche(meilleur);
    }

    // 19 creerChips : chip lkol spécialité,  chip ya3rf l icone mte3ha
    private void creerChips(ChipGroup groupe) {
        String[] libelles = {"Tous", "Plomberie", "Serrurerie", "Électricité",
                "Machines à café", "Télécom", "Vitrerie", "Électroménager"};
        int[] icones = {0, R.drawable.ic_plombier, R.drawable.ic_serrurier,
                R.drawable.ic_electricien, R.drawable.ic_cafe, R.drawable.ic_telecom,
                R.drawable.ic_vitrier, R.drawable.ic_electromenager};

        for (int i = 0; i < libelles.length; i++) {
            Chip chip = new Chip(this);
            chip.setId(View.generateViewId());
            chip.setText(libelles[i]);
            chip.setCheckable(true);
            if (icones[i] != 0) {
                chip.setChipIconResource(icones[i]);
            }
            final int icone = icones[i];
            chip.setOnCheckedChangeListener((b, coche) -> {
                if (coche) {
                    specialiteChoisie = icone;
                    appliquerFiltres();
                }
            });
            groupe.addView(chip);
            if (i == 0) {
                chip.setChecked(true); // 19.1 "Tous" mcochi par défaut
            }
        }
    }

    // 20 normaliser : yna7i les accents w ykhali kol chay en minuscule
    //    (bech "electricien" yel9a "Électricien")
    private String normaliser(String texte) {
        return Normalizer.normalize(texte, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "")
                .toLowerCase(Locale.ROOT);
    }

    // 21 majTexteTri : ybaddel l texte mta3 l bouton tri
    private void majTexteTri() {
        if (modeTri == TRI_CROISSANT) {
            tvTri.setText("Tarif ↑");
        } else if (modeTri == TRI_DECROISSANT) {
            tvTri.setText("Tarif ↓");
        } else {
            tvTri.setText("Trier");
        }
    }

    // 22 mettreAJourCompteur : tktb 9adeh men expert affiché tawa
    private void mettreAJourCompteur() {
        int n = adapter.getCount();
        tvCompteur.setText(n + (n > 1 ? " experts trouvés" : " expert trouvé"));
    }

    // 23 chargerExperts : t7adher ArrayList fiha 12 experts (disponibles w indisponibles)
    //    les coordonnées GPS fi Tunis
    private ArrayList<Expert> chargerExperts() {
        ArrayList<Expert> liste = new ArrayList<>();

        liste.add(new Expert("Karim Ben Salah", "Plombier", 40,
                "+21622145870", "karim.bensalah@example.com",
                36.8135, 10.1805, true, R.drawable.ic_plombier, 4.6f));

        liste.add(new Expert("Sami Trabelsi", "Serrurier", 55,
                "+21698332104", "sami.trabelsi@example.com",
                36.8625, 10.1956, false, R.drawable.ic_serrurier, 4.2f));

        liste.add(new Expert("Leila Mansour", "Électricienne", 45,
                "+21655610928", "leila.mansour@example.com",
                36.8782, 10.3247, true, R.drawable.ic_electricien, 4.8f));

        liste.add(new Expert("Mohamed Jaziri", "Réparateur de machine à café", 35,
                "+21624789013", "mohamed.jaziri@example.com",
                36.8092, 10.1342, false, R.drawable.ic_cafe, 3.9f));

        liste.add(new Expert("Nour Hamdi", "Réparatrice Télécom", 60,
                "+21650417762", "nour.hamdi@example.com",
                36.7531, 10.2189, true, R.drawable.ic_telecom, 4.5f));

        liste.add(new Expert("Hichem Gharbi", "Vitrier", 70,
                "+21697254381", "hichem.gharbi@example.com",
                36.8101, 10.0956, false, R.drawable.ic_vitrier, 4.1f));

        liste.add(new Expert("Amira Belhaj", "Plombière", 50,
                "+21629863157", "amira.belhaj@example.com",
                36.8528, 10.3233, false, R.drawable.ic_plombier, 4.7f));

        liste.add(new Expert("Walid Chebbi", "Serrurier", 48,
                "+21652190476", "walid.chebbi@example.com",
                36.8406, 10.1667, true, R.drawable.ic_serrurier, 4.0f));

        liste.add(new Expert("Yassine Dridi", "Électricien", 65,
                "+21693508241", "yassine.dridi@example.com",
                36.8380, 10.2400, false, R.drawable.ic_electricien, 4.4f));

        liste.add(new Expert("Rim Ayari", "Réparatrice électroménager", 42,
                "+21621674395", "rim.ayari@example.com",
                36.7300, 10.2100, true, R.drawable.ic_electromenager, 4.3f));

        liste.add(new Expert("Fares Kefi", "Réparateur Télécom", 37.5,
                "+21658926013", "fares.kefi@example.com",
                36.8580, 10.1640, true, R.drawable.ic_telecom, 3.8f));

        liste.add(new Expert("Sonia Zribi", "Réparatrice de machine à café", 52,
                "+21690371548", "sonia.zribi@example.com",
                36.8183, 10.3050, true, R.drawable.ic_cafe, 4.9f));

        return liste;
    }
}