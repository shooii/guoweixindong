package com.umeng.analytics;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum MobclickAgent$EScenarioType {
    E_UM_NORMAL(0),
    E_UM_GAME(1);

    private int a;

    MobclickAgent$EScenarioType(int i) {
        this.a = i;
    }

    public int toValue() {
        return this.a;
    }
}
