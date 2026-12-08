package com.example.sosintervention;

import android.content.Context;
import android.view.LayoutInflater;
import android.widget.ArrayAdapter;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;
import android.view.ViewGroup;
import android.graphics.Paint;
import androidx.core.content.ContextCompat;
import java.util.Locale;
import androidx.annotation.NonNull;

import java.util.List;

    //1 ExpertAdapter : yourth (hérite) men ArrayAdapter<Expert> kima tlab el titre
//    howa elli y7awel kol Expert l ligne fel ListView
public class ExpertAdapter extends ArrayAdapter<Expert> {

    // 2 inflater : y7awel el fichier item_expert.xml l vue reelle(elem affichable a l ecran)
    private final LayoutInflater inflater;

    // 3 el constructeur : na3tiwh el context w el liste mta3 les experts
    public ExpertAdapter(@NonNull Context context, @NonNull List<Expert> experts) {
        super(context, 0, experts);
        this.inflater = LayoutInflater.from(context);
    }
    // 4 ViewHolder : y5abbi les vues mta3 el ligne
        //    bech ma n3awdhouch findViewById kol mara (c plus vite et flexible)
        private static class ViewHolder {
            LinearLayout carte;
            ImageView ivIcone;
            TextView tvNom;
            TextView tvSpecialite;
            RatingBar rbNote;
            TextView tvNote;
            TextView tvTarif;
            View vPastille;
            TextView tvStatut;
        }
        // 5) getView : tt3awd lkol ligne bech t3abiha b les données mta3 l expert
        @NonNull
        @Override
        public View getView(int position, View convertView, @NonNull ViewGroup parent) {
            ViewHolder h;

            // 5.1) ken ma famech ligne 9dima naawdou nesta3mlouha, naamlou wa7da jdida
            if (convertView == null) {
                convertView = inflater.inflate(R.layout.item_expert, parent, false);
                h = new ViewHolder();
                h.carte = convertView.findViewById(R.id.er_carte);
                h.ivIcone = convertView.findViewById(R.id.er_iv_icone);
                h.tvNom = convertView.findViewById(R.id.er_tv_nom);
                h.tvSpecialite = convertView.findViewById(R.id.er_tv_specialite);
                h.rbNote = convertView.findViewById(R.id.er_rb_note);
                h.tvNote = convertView.findViewById(R.id.er_tv_note);
                h.tvTarif = convertView.findViewById(R.id.er_tv_tarif);
                h.vPastille = convertView.findViewById(R.id.er_v_pastille);
                h.tvStatut = convertView.findViewById(R.id.er_tv_statut);
                convertView.setTag(h);
            } else {
                // 5.2) ken famma ligne 9dima, nejbdou el ViewHolder mte3ha
                h = (ViewHolder) convertView.getTag();
            }

            // 5.3) nejbdou l expert elli fel position hedhi
            Expert e = getItem(position);
            if (e == null) {
                return convertView;
            }

            // 6) n3abiw les infos : icone, esm, spécialité, note, tarif
            h.ivIcone.setImageResource(e.getIconeResId());
            h.tvNom.setText(e.getNom());
            h.tvSpecialite.setText(e.getSpecialite());
            h.rbNote.setRating(e.getNote());
            h.tvNote.setText(String.format(Locale.FRANCE, "%.1f", e.getNote()));
            h.tvTarif.setText(Expert.formaterTarif(e.getTarifHoraire()));

            // 7) el pastille w statut : 5adhra "Dispo" wala 7amra "Occupé"
            if (e.isEstDisponible()) {
                h.vPastille.setBackgroundResource(R.drawable.pastille_verte);
                h.tvStatut.setText("Dispo");
                h.tvStatut.setTextColor(ContextCompat.getColor(getContext(), R.color.er_vert));
            } else {
                h.vPastille.setBackgroundResource(R.drawable.pastille_rouge);
                h.tvStatut.setText("Occupé");
                h.tvStatut.setTextColor(ContextCompat.getColor(getContext(), R.color.er_rouge));
            }

            // 8) el règle mta3 l'affichage conditionnel (imposée fel titre) :
            //    ken l expert indisponible W el tarif > 50 DT (strictement)
            //    -> fond gris clair w el tarif a7mar w mchatb (barré)
            if (!e.isEstDisponible() && e.getTarifHoraire() > 50) {
                h.carte.setBackgroundResource(R.drawable.er_carte_grise);
                h.tvTarif.setTextColor(ContextCompat.getColor(getContext(), R.color.er_rouge));
                h.tvTarif.setPaintFlags(h.tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
            } else {
                // 9) fi les cas lo5rin nraj3ou  style par défaut
                //    (lezem 5ater ListView t3awed testaamel nafs el ligne)
                h.carte.setBackgroundResource(R.drawable.er_carte);
                h.tvTarif.setTextColor(ContextCompat.getColor(getContext(), R.color.er_bleu));
                h.tvTarif.setPaintFlags(h.tvTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
            }

            return convertView;
        }















}