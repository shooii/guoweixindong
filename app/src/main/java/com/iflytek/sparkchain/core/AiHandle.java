package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiHandle {
    private int code;
    private int i;
    private int id;

    public AiHandle(int i, int i2, int i3) {
        this.code = i;
        this.id = i2;
        this.i = i3;
    }

    public int getCode() {
        return this.code;
    }

    public int getI() {
        return this.i;
    }

    public int getId() {
        return this.id;
    }

    public boolean isFail() {
        return !isSuccess();
    }

    public boolean isSuccess() {
        return this.code == 0;
    }
}
