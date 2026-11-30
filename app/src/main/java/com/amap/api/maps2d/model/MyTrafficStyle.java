package com.amap.api.maps2d.model;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MyTrafficStyle {
    private int a = -16735735;
    private int b = -35576;
    private int c = -1441006;
    private int d = -7208950;

    public int getCongestedColor() {
        return this.c;
    }

    public int getSeriousCongestedColor() {
        return this.d;
    }

    public int getSlowColor() {
        return this.b;
    }

    public int getSmoothColor() {
        return this.a;
    }

    public void setCongestedColor(int i) {
        this.c = i;
    }

    public void setSeriousCongestedColor(int i) {
        this.d = i;
    }

    public void setSlowColor(int i) {
        this.b = i;
    }

    public void setSmoothColor(int i) {
        this.a = i;
    }
}
