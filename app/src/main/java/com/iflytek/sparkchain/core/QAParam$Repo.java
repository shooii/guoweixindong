package com.iflytek.sparkchain.core;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class QAParam$Repo {

    @SerializedName("score")
    private double score;

    @SerializedName("top_k")
    private int top_k;

    public double getScore() {
        return this.score;
    }

    public int getTop_k() {
        return this.top_k;
    }

    public void setScore(double d) {
        this.score = d;
    }

    public void setTop_k(int i) {
        this.top_k = i;
    }
}
