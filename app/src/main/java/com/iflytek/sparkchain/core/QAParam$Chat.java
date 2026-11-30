package com.iflytek.sparkchain.core;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class QAParam$Chat {

    @SerializedName("chat_id")
    private String chat_id;

    @SerializedName("max_tokens")
    private int max_tokens;

    @SerializedName("temperature")
    private double temperature;

    public String getChat_id() {
        return this.chat_id;
    }

    public int getMax_tokens() {
        return this.max_tokens;
    }

    public double getTemperature() {
        return this.temperature;
    }

    public void setChat_id(String str) {
        this.chat_id = str;
    }

    public void setMax_tokens(int i) {
        this.max_tokens = i;
    }

    public void setTemperature(double d) {
        this.temperature = d;
    }
}
