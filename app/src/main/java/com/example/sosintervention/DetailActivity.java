package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.SeekBar;
import android.widget.TextView;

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

    // 2.2 l estimateur : 9adeh men se3a (par défaut 2 h)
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
    }

    // 9 majEstimation : t7seb l coût : tarif x heures + déplacement
    private void majEstimation() {
        double mainOeuvre = tarif * heures;
        double total = mainOeuvre + ER_FRAIS_DEPLACEMENT;
        tvDuree.setText("Durée estimée : " + heures + (heures > 1 ? " heures" : " heure"));
        tvEstimation.setText("Main d'œuvre : " + Expert.formaterMontant(mainOeuvre)
                + "\nDéplacement : " + Expert.formaterMontant(ER_FRAIS_DEPLACEMENT)
                + "\nTotal estimé : " + Expert.formaterMontant(total));
    }
}