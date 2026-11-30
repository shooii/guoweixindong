package com.umeng.commonsdk.deeplink;

import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class a$2 implements Runnable {
    final /* synthetic */ OnAttributionListener a;
    final /* synthetic */ JSONObject b;
    final /* synthetic */ a c;

    public a$2(a aVar, OnAttributionListener onAttributionListener, JSONObject jSONObject) {
        this.c = aVar;
        this.a = onAttributionListener;
        this.b = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.onAttributionSuccess(this.b);
        } catch (Throwable unused) {
        }
    }
}
