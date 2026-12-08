package com.example.sosintervention;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

// 1 DetailActivity : el fiche d'intervention (version fergha tawa, nkamlouha ba3d)
public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // 2 n7elou el layout mta3 el fiche
        setContentView(R.layout.activity_detail);
    }
}