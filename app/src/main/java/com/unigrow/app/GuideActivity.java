package com.unigrow.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;

public class GuideActivity extends Activity {

    private ProgressStore store;
    private PlantData.Plant plant;

    private ScrollView scroll;
    private TextView tvPlantName, tvPct, tvCaption, tvCount, tvCardTitle, tvSteps, tvTip;
    private ImageView ivPlantImage;
    private ProgressBar progress;
    private Button btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guide);

        store = new ProgressStore(this);
        plant = PlantData.find(store.getPlant());
        if (plant == null) {
            finish();
            return;
        }

        scroll = findViewById(R.id.scroll);
        tvPlantName = findViewById(R.id.tvPlantName);
        tvPct = findViewById(R.id.tvPct);
        ivPlantImage = findViewById(R.id.ivPlantImage);
        tvCaption = findViewById(R.id.tvCaption);
        tvCount = findViewById(R.id.tvCount);
        tvCardTitle = findViewById(R.id.tvCardTitle);
        tvSteps = findViewById(R.id.tvSteps);
        tvTip = findViewById(R.id.tvTip);
        progress = findViewById(R.id.progress);
        Button btnPrev = findViewById(R.id.btnPrev);
        btnNext = findViewById(R.id.btnNext);

        findViewById(R.id.btnBack).setOnClickListener(v -> goBackStep());
        btnPrev.setOnClickListener(v -> goBackStep());

        findViewById(R.id.btnHome).setOnClickListener(v -> {
            Intent i = new Intent(this, HomeActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(i);
        });

        btnNext.setOnClickListener(v -> {
            int step = currentStep();
            if (step < plant.steps.length - 1) {
                store.set(plant.id, step + 1);
                render();
                scroll.scrollTo(0, 0);
            } else {
                startActivity(new Intent(this, DoneActivity.class));
                finish();
            }
        });

        render();
    }

    private int currentStep() {
        int s = store.getStep();
        if (s < 0) s = 0;
        if (s > plant.steps.length - 1) s = plant.steps.length - 1;
        return s;
    }

    private void goBackStep() {
        int step = currentStep();
        if (step > 0) {
            store.set(plant.id, step - 1);
            render();
            scroll.scrollTo(0, 0);
        } else {
            finish();
        }
    }

    private void render() {
        final int n = plant.steps.length;
        final int i = currentStep();
        PlantData.Step s = plant.steps[i];
        int pct = Math.round(i * 100f / n);

        tvPlantName.setText("Tanaman: " + plant.name);
        tvPct.setText("Langkah " + (i + 1));
        int imgRes = s.imageResId != 0 ? s.imageResId : plant.imageResId;
        if (imgRes == 0) imgRes = R.drawable.gambarterung;
        ivPlantImage.setImageResource(imgRes);
        tvCaption.setText("Langkah " + (i + 1) + " daripada " + n);
        progress.setProgress(pct);
        tvCount.setText(i + "/" + n + " langkah selesai");
        tvCardTitle.setText((i + 1) + ". " + s.title);

        StringBuilder sb = new StringBuilder();
        for (int k = 0; k < s.items.length; k++) {
            if (k > 0) sb.append("\n");
            sb.append(k + 1).append(". ").append(s.items[k]);
        }
        tvSteps.setText(sb.toString());
        tvTip.setText(s.tip);

        btnNext.setText(i == n - 1 ? "Selesai" : "Seterusnya");
    }

    @Override
    public void onBackPressed() {
        goBackStep();
    }
}
