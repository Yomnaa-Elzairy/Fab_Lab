package com.example.lab3;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    ImageButton fabMain, btnEdit, btnDelete;
    boolean isOpen = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        fabMain = findViewById(R.id.fab_main);
        btnEdit = findViewById(R.id.btn_edit);
        btnDelete = findViewById(R.id.btn_delete);

        fabMain.setOnClickListener(v -> {
            if (isOpen) {
                closeMenu();
            } else {
                openMenu();
            }
        });
    }

    private void openMenu() {
        btnEdit.setVisibility(View.VISIBLE);
        btnDelete.setVisibility(View.VISIBLE);

        btnEdit.setTranslationY(50);
        btnDelete.setTranslationY(50);

        btnEdit.animate().translationY(0).setDuration(200).start();
        btnDelete.animate().translationY(0).setDuration(300).start();

        isOpen = true;
    }

    private void closeMenu() {
        btnEdit.animate().translationY(50).setDuration(200).withEndAction(() ->
                btnEdit.setVisibility(View.GONE)).start();

        btnDelete.animate().translationY(50).setDuration(100).withEndAction(() ->
                btnDelete.setVisibility(View.GONE)).start();

        isOpen = false;
    }
}
