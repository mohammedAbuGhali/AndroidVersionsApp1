package com.example.androidversionsapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private AndroidVersionAdapter adapter;
    private List<AndroidVersion> versionList;
    private Button btnSort;
    private boolean isSortedAlphabetically = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Setup RecyclerView
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Populate Data
        initData();

        // Create Adapter with Item Click Handler
        adapter = new AndroidVersionAdapter(versionList, version -> {
            String message = getString(R.string.selected_toast, version.getCodeName(), version.getVersion());
            Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
        });

        recyclerView.setAdapter(adapter);

        // Sort Button Setup
        btnSort = findViewById(R.id.btnSort);
        btnSort.setOnClickListener(v -> toggleSort());
    }

    private void initData() {
        versionList = new ArrayList<>();
        versionList.add(new AndroidVersion(R.drawable.ic_donut, "Donut", "1.6"));
        versionList.add(new AndroidVersion(R.drawable.ic_eclair, "Éclair", "2.0 – 2.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_froyo, "Froyo", "2.2 – 2.2.3"));
        versionList.add(new AndroidVersion(R.drawable.ic_gingerbread, "Gingerbread", "2.3 – 2.3.7"));
        versionList.add(new AndroidVersion(R.drawable.ic_honeycomb, "Honeycomb", "3.0 – 3.2.6"));
        versionList.add(new AndroidVersion(R.drawable.ic_ice_cream_sandwich, "Ice Cream Sandwich", "4.0 – 4.0.4"));
        versionList.add(new AndroidVersion(R.drawable.ic_jelly_bean, "Jelly Bean", "4.1 – 4.3.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_kitkat, "KitKat", "4.4 – 4.4.4"));
        versionList.add(new AndroidVersion(R.drawable.ic_lollipop, "Lollipop", "5.0 – 5.1.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_marshmallow, "Marshmallow", "6.0 – 6.0.1"));
        versionList.add(new AndroidVersion(R.drawable.ic_nougat, "Nougat", "7.0 – 7.1.2"));
        versionList.add(new AndroidVersion(R.drawable.ic_oreo, "Oreo", "8.0 – 8.1"));
    }

    private void toggleSort() {
        if (!isSortedAlphabetically) {
            versionList.sort(Comparator.comparing(AndroidVersion::getCodeName, String.CASE_INSENSITIVE_ORDER));
            btnSort.setText(R.string.sort_version);
            isSortedAlphabetically = true;
            Toast.makeText(this, "Sorted Alphabetically", Toast.LENGTH_SHORT).show();
        } else {
            // Restore release order
            initData();
            btnSort.setText(R.string.sort_code_name);
            isSortedAlphabetically = false;
            Toast.makeText(this, "Sorted by Release Order", Toast.LENGTH_SHORT).show();
        }
        adapter.updateList(versionList);
    }
}
