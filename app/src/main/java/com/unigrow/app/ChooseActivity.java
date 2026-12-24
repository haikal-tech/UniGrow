package com.unigrow.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class ChooseActivity extends Activity {

    private String picked = null;
    private Button btnStart;
    private LinearLayout list;
    private final View[] rows = new View[PlantData.ALL.length];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_choose);

        list = findViewById(R.id.plantList);
        btnStart = findViewById(R.id.btnStartGuide);

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        LayoutInflater inflater = LayoutInflater.from(this);
        for (int i = 0; i < PlantData.ALL.length; i++) {
            final PlantData.Plant p = PlantData.ALL[i];
            View row = inflater.inflate(R.layout.item_plant, list, false);
            ((TextView) row.findViewById(R.id.tvEmoji)).setText(p.emoji);
            ((TextView) row.findViewById(R.id.tvName)).setText(p.name);
            ((TextView) row.findViewById(R.id.tvMeta))
                    .setText(p.level + " · " + p.steps.length + " langkah");
            row.setOnClickListener(v -> select(p.id));
            list.addView(row);
            rows[i] = row;
        }

        btnStart.setOnClickListener(v -> {
            if (picked == null) return;
            ProgressStore store = new ProgressStore(this);
            if (!picked.equals(store.getPlant())) {
                store.clear();
                store.set(picked, 0);
            }
            startActivity(new Intent(this, GuideActivity.class));
        });
    }

    private void select(String id) {
        picked = id;
        for (int i = 0; i < PlantData.ALL.length; i++) {
            boolean on = PlantData.ALL[i].id.equals(id);
            rows[i].setBackgroundResource(on ? R.drawable.bg_plant_sel : R.drawable.bg_plant);
            rows[i].findViewById(R.id.tvTick).setVisibility(on ? View.VISIBLE : View.INVISIBLE);
        }
        btnStart.setEnabled(true);
    }
}
