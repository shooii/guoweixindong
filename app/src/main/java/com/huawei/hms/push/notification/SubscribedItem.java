package com.huawei.hms.push.notification;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SubscribedItem {
    private String a;
    private int b;

    public String getEntityId() {
        return this.a;
    }

    public int getResultCode() {
        return this.b;
    }

    public void setEntityId(String str) {
        this.a = str;
    }

    public void setResultCode(int i) {
        this.b = i;
    }
}
