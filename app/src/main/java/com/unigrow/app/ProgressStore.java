package com.unigrow.app;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashSet;
import java.util.Set;

/** Simpan kemajuan dalam peranti menggunakan SharedPreferences (tiada internet). */
public class ProgressStore {

    private static final String FILE = "unigrow_progress";
    private static final String K_PLANT = "plant";
    private static final String K_STEP = "step";
    private static final String K_HISTORY = "history";

    private final SharedPreferences sp;

    public ProgressStore(Context c) {
        sp = c.getApplicationContext().getSharedPreferences(FILE, Context.MODE_PRIVATE);
    }

    public String getPlant() {
        return sp.getString(K_PLANT, null);
    }

    public int getStep() {
        return sp.getInt(K_STEP, 0);
    }

    public void set(String plantId, int step) {
        sp.edit().putString(K_PLANT, plantId).putInt(K_STEP, step).apply();
    }

    public boolean isChecked(String key) {
        return sp.getBoolean("chk_" + key, false);
    }

    public void setChecked(String key, boolean value) {
        sp.edit().putBoolean("chk_" + key, value).apply();
    }

    public void addHistory(String plantName) {
        Set<String> history = new HashSet<>(sp.getStringSet(K_HISTORY, new HashSet<>()));
        String dateStr = android.text.format.DateFormat.format("dd/MM/yyyy", new java.util.Date()).toString();
        history.add(plantName + " (Selesai pada " + dateStr + ")");
        sp.edit().putStringSet(K_HISTORY, history).apply();
    }

    public Set<String> getHistory() {
        return sp.getStringSet(K_HISTORY, new HashSet<>());
    }

    public void clear() {
        sp.edit().remove(K_PLANT).remove(K_STEP).apply();
    }

    public void clearAll() {
        sp.edit().clear().apply();
    }
}
