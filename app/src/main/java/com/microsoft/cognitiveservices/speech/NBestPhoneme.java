package com.microsoft.cognitiveservices.speech;

import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class NBestPhoneme {
    private String phoneme;
    private double score;

    public NBestPhoneme(JSONObject jSONObject) {
        this.phoneme = jSONObject.optString("Phoneme");
        this.score = jSONObject.optDouble("Score");
    }

    public String getPhoneme() {
        return this.phoneme;
    }

    public double getScore() {
        return this.score;
    }
}
