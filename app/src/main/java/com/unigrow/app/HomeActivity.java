package com.unigrow.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

public class HomeActivity extends Activity {

    private ProgressStore store;
    private TextView tvInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        store = new ProgressStore(this);
        tvInfo = findViewById(R.id.tvResumeInfo);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        findViewById(R.id.btnPlant).setOnClickListener(v ->
                startActivity(new Intent(this, ChooseActivity.class)));

        findViewById(R.id.btnResume).setOnClickListener(v -> {
            if (PlantData.find(store.getPlant()) != null) {
                startActivity(new Intent(this, GuideActivity.class));
            } else {
                Toast.makeText(this, "Belum ada kemajuan. Pilih tanaman dahulu.",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        PlantData.Plant p = PlantData.find(store.getPlant());
        StringBuilder sb = new StringBuilder();
        if (p != null) {
            sb.append("Terakhir: ").append(p.name).append(", langkah ")
                    .append((store.getStep() + 1)).append(" daripada ").append(p.steps.length);
        } else {
            sb.append("Tiada tanaman aktif.");
        }

        java.util.Set<String> history = store.getHistory();
        if (!history.isEmpty()) {
            sb.append("\n\nSejarah Selesai:\n• ").append(String.join("\n• ", history));
        }

        tvInfo.setText(sb.toString());
    }
}
