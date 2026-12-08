package com.example.sosintervention;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

// 1 MainActivity : l annuaire (el liste mta3 les experts + el filtre)
public class MainActivity extends AppCompatActivity {

    // 2 les clés mta3 putExtra : lazem yebdew b les initiales ER (Eya Riahi) en majuscules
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

    // 3 tousLesExperts : el liste el kemla (12 experts), ma tetbadalch
    private ArrayList<Expert> tousLesExperts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        tousLesExperts = chargerExperts();
    }

    // 4 chargerExperts : t7adher ArrayList fiha 12 experts (disponibles w indisponibles)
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