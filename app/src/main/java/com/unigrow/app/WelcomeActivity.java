package com.unigrow.app;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;

public class WelcomeActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        findViewById(R.id.btnStart).setOnClickListener(v ->
                startActivity(new Intent(this, HomeActivity.class)));
    }
}
