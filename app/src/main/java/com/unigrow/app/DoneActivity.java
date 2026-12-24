package com.unigrow.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

public class DoneActivity extends Activity {

    private ProgressStore store;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_done);

        store = new ProgressStore(this);
        PlantData.Plant p = PlantData.find(store.getPlant());

        TextView tvEmoji = findViewById(R.id.tvEmoji);
        TextView tvCount = findViewById(R.id.tvCount);
        TextView tvMsg = findViewById(R.id.tvMsg);

        if (p != null) {
            tvEmoji.setText(p.emoji);
            tvCount.setText(p.steps.length + "/" + p.steps.length + " langkah selesai");
            tvMsg.setText("Anda berjaya menyempurnakan " + p.steps.length
                    + " langkah penanaman " + p.name + ".");
            store.addHistory(p.name);
        }

        findViewById(R.id.btnHome).setOnClickListener(v -> goHome());
    }

    private void goHome() {
        store.clear();
        Intent i = new Intent(this, HomeActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        startActivity(i);
        finish();
    }

    @Override
    public void onBackPressed() {
        goHome();
    }
}
