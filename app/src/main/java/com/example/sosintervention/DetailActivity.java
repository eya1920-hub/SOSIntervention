package com.example.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import java.util.Locale;

// 1 DetailActivity : l fiche d'intervention mta3 expert we7ed
public class DetailActivity extends AppCompatActivity {

    // 2 les données li jew men MainActivity
    private String nom;
    private String specialite;
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;
    private double tarif;
    private float note;
    private boolean disponible;

    // 2.1 frais de déplacement fixes (choix personnel, mouch mel 3onwen)
    private static final double ER_FRAIS_DEPLACEMENT = 10.0;

    // 2.2 l signature li lezem tkoun fi e5er l message mta3 l devis (imposée)
    private static final String ER_SIGNATURE = "Eya Riahi";

    // 2.3 l estimateur : 9adeh men se3a (par défaut 2 h)
    private int heures = 2;
    private TextView tvDuree;
    private TextView tvEstimation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // 3 nejbdou l Intent w les extras b les clés ER_ mta3 MainActivity
        Intent intent = getIntent();
        nom = intent.getStringExtra(MainActivity.ER_EXPERT_NOM);
        specialite = intent.getStringExtra(MainActivity.ER_EXPERT_SPECIALITE);
        tarif = intent.getDoubleExtra(MainActivity.ER_EXPERT_TARIF, 0);
        telephone = intent.getStringExtra(MainActivity.ER_EXPERT_TELEPHONE);
        email = intent.getStringExtra(MainActivity.ER_EXPERT_EMAIL);
        latitude = intent.getDoubleExtra(MainActivity.ER_EXPERT_LATITUDE, 0);
        longitude = intent.getDoubleExtra(MainActivity.ER_EXPERT_LONGITUDE, 0);
        disponible = intent.getBooleanExtra(MainActivity.ER_EXPERT_DISPONIBLE, false);
        note = intent.getFloatExtra(MainActivity.ER_EXPERT_NOTE, 0f);
        int iconeResId = intent.getIntExtra(MainActivity.ER_EXPERT_ICONE, R.drawable.ic_electromenager);
        int position = intent.getIntExtra(MainActivity.ER_EXPERT_POSITION, 0);
        int total = intent.getIntExtra(MainActivity.ER_EXPERT_TOTAL, 0);

        // 4 nejbdou les vues mel layout b les ids mte3hom
        ImageButton btnRetour = findViewById(R.id.er_btn_retour);
        TextView tvRang = findViewById(R.id.er_tv_rang);
        ImageView ivIcone = findViewById(R.id.er_iv_icone_detail);
        TextView tvNom = findViewById(R.id.er_tv_nom_detail);
        TextView tvSpecialite = findViewById(R.id.er_tv_specialite_detail);
        RatingBar rbNote = findViewById(R.id.er_rb_note_detail);
        TextView tvNote = findViewById(R.id.er_tv_note_detail);
        TextView tvDisponibilite = findViewById(R.id.er_tv_disponibilite);
        TextView tvAlerte = findViewById(R.id.er_tv_alerte);
        TextView tvTarif = findViewById(R.id.er_tv_tarif_detail);
        TextView tvTelephone = findViewById(R.id.er_tv_telephone);
        TextView tvEmail = findViewById(R.id.er_tv_email);
        TextView tvGps = findViewById(R.id.er_tv_gps);
        Button btnAppeler = findViewById(R.id.er_btn_appeler);
        Button btnLocaliser = findViewById(R.id.er_btn_localiser);
        Button btnDevis = findViewById(R.id.er_btn_devis);
        Button btnPartager = findViewById(R.id.er_btn_partager);

        // 5 bouton retour : nsakrou l fiche w nraj3ou lel liste
        btnRetour.setOnClickListener(v -> finish());

        // 6 n3abiw l profil l kamel (imposé)
        tvRang.setText("Intervenant n°" + position + " sur " + total);
        ivIcone.setImageResource(iconeResId);
        tvNom.setText(nom);
        tvSpecialite.setText(specialite);
        rbNote.setRating(note);
        tvNote.setText(String.format(Locale.FRANCE, "%.1f / 5", note));
        tvTarif.setText(Expert.formaterTarif(tarif));
        tvTelephone.setText(telephone);
        tvEmail.setText(email);
        tvGps.setText(String.format(Locale.US, "%.4f, %.4f", latitude, longitude));

        // 7 badge l disponibilité : a5dhar wala a7mar
        if (disponible) {
            tvDisponibilite.setText("● Disponible maintenant");
            tvDisponibilite.setTextColor(ContextCompat.getColor(this, R.color.er_vert));
            tvDisponibilite.setBackgroundResource(R.drawable.er_badge_vert);
            tvAlerte.setVisibility(View.GONE);
        } else {
            tvDisponibilite.setText("● Indisponible");
            tvDisponibilite.setTextColor(ContextCompat.getColor(this, R.color.er_rouge));
            tvDisponibilite.setBackgroundResource(R.drawable.er_badge_rouge);
            // 7.1 message d'alerte ken l expert mech disponible (bonus)
            tvAlerte.setVisibility(View.VISIBLE);
        }

        // 8 l estimateur de coût (bonus) : SeekBar men 1 h l 8 h
        SeekBar sbDuree = findViewById(R.id.er_sb_duree);
        tvDuree = findViewById(R.id.er_tv_duree);
        tvEstimation = findViewById(R.id.er_tv_estimation);

        sbDuree.setMax(7);              // 0..7  ->  1..8 h
        sbDuree.setProgress(heures - 1);
        sbDuree.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar s, int progress, boolean user) {
                heures = progress + 1;
                majEstimation();
            }
            @Override public void onStartTrackingTouch(SeekBar s) { }
            @Override public void onStopTrackingTouch(SeekBar s) { }
        });
        majEstimation();

        // 9 les boutons mta3 les actions rapides (Intents implicites, imposés)
        btnAppeler.setOnClickListener(v -> appeler());
        btnLocaliser.setOnClickListener(v -> localiser());
        btnDevis.setOnClickListener(v -> choisirCanalDevis());
        btnPartager.setOnClickListener(v -> partagerContact());
    }

    // 10 majEstimation : t7seb l coût : tarif x heures + déplacement
    private void majEstimation() {
        double mainOeuvre = tarif * heures;
        double total = mainOeuvre + ER_FRAIS_DEPLACEMENT;
        tvDuree.setText("Durée estimée : " + heures + (heures > 1 ? " heures" : " heure"));
        tvEstimation.setText("Main d'œuvre : " + Expert.formaterMontant(mainOeuvre)
                + "\nDéplacement : " + Expert.formaterMontant(ER_FRAIS_DEPLACEMENT)
                + "\nTotal estimé : " + Expert.formaterMontant(total));
    }

    // 11 Appeler : y7el l composeur (ACTION_DIAL) b numéro l expert
    private void appeler() {
        Intent intent = new Intent(Intent.ACTION_DIAL,
                Uri.parse("tel:" + telephone.replace(" ", "")));
        lancerIntentSecurise(intent,
                "Impossible d'appeler : aucune application de téléphone n'est installée.");
    }

    // 12 Localiser : y7el l application mta3 l cartes 3al coordonnées GPS
    private void localiser() {
        String coord = String.format(Locale.US, "%f,%f", latitude, longitude);
        Uri uri = Uri.parse("geo:" + coord + "?q=" + coord + "(" + Uri.encode(nom) + ")");
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        lancerIntentSecurise(intent,
                "Impossible de localiser l'expert : aucune application de cartographie n'est installée.");
    }

    // 13 choisirCanalDevis : l utilisateur y5tar email wala SMS
    private void choisirCanalDevis() {
        new AlertDialog.Builder(this)
                .setTitle("Envoyer la demande de devis")
                .setItems(new String[]{"Par email", "Par SMS"}, (dialog, choix) -> {
                    if (choix == 0) {
                        envoyerDevisEmail();
                    } else {
                        envoyerDevisSms();
                    }
                })
                .setNegativeButton("Annuler", null)
                .show();
    }

    // 14 construireMessage : l message fih esm w spécialité l expert,
    //    l durée w l budget estimé, w youfa b l signature (esmi w la9bi, imposée)
    private String construireMessage() {
        double total = tarif * heures + ER_FRAIS_DEPLACEMENT;
        return "Bonjour " + nom + ",\n\n"
                + "Je souhaiterais obtenir un devis pour une intervention urgente "
                + "en tant que " + specialite + ".\n"
                + "Durée estimée : " + heures + " h (budget indicatif : "
                + Expert.formaterMontant(total) + ").\n"
                + "Merci de me communiquer vos disponibilités.\n\n"
                + "Cordialement,\n"
                + ER_SIGNATURE;
    }

    // 15 envoyerDevisEmail : ACTION_SENDTO b mailto (destinataire + objet + message)
    private void envoyerDevisEmail() {
        Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:" + email));
        intent.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
        intent.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + specialite);
        intent.putExtra(Intent.EXTRA_TEXT, construireMessage());
        lancerIntentSecurise(intent,
                "Impossible d'envoyer l'email : aucune application de messagerie n'est installée.");
    }

    // 16 envoyerDevisSms : ACTION_SENDTO b smsto (destinataire + objet + message)
    private void envoyerDevisSms() {
        Intent intent = new Intent(Intent.ACTION_SENDTO,
                Uri.parse("smsto:" + telephone.replace(" ", "")));
        intent.putExtra("sms_body", "Objet : Demande de devis - " + specialite + "\n\n"
                + construireMessage());
        lancerIntentSecurise(intent,
                "Impossible d'envoyer le SMS : aucune application de SMS n'est installée.");
    }

    // 17 partagerContact : yab3eth l contact mta3 l expert l ay application (bonus)
    private void partagerContact() {
        String texte = nom + " - " + specialite + "\n"
                + "Tarif : " + Expert.formaterTarif(tarif) + "\n"
                + "Tél : " + telephone + "\n"
                + "Email : " + email;
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_SUBJECT, "Contact SOS Intervention");
        intent.putExtra(Intent.EXTRA_TEXT, texte);

        // 17.1 nverifiw zeda 9bal startActivity
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(Intent.createChooser(intent, "Partager le contact via"));
        } else {
            Toast.makeText(this, "Impossible de partager : aucune application compatible.",
                    Toast.LENGTH_LONG).show();
        }
    }

    // 18 lancerIntentSecurise (imposé) : 9bal startActivity nverifiw li famma application
    //    tnajem ta3mel l action (resolveActivity). Ken ma famech -> Toast
    private void lancerIntentSecurise(Intent intent, String messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }
}