package com.huawei.hms.hatool;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class p0 {
    private long a = 1800000;
    private volatile boolean b = false;
    private p0$a c = null;

    public void a(long j) {
        p0$a p0_a = this.c;
        if (p0_a != null) {
            p0_a.a(j);
        } else {
            v.c("hmsSdk", "Session is first flush");
            this.c = new p0$a(this, j);
        }
    }

    public boolean b() {
        p0$a p0_a = this.c;
        if (p0_a != null) {
            return p0_a.b;
        }
        v.f("hmsSdk", "isFirstEvent(): session not prepared. onEvent() must be called first.");
        return false;
    }

    public static /* synthetic */ long b(p0 p0Var) {
        return p0Var.a;
    }

    public String a() {
        p0$a p0_a = this.c;
        if (p0_a != null) {
            return p0_a.a;
        }
        v.f("hmsSdk", "getSessionName(): session not prepared. onEvent() must be called first.");
        return "";
    }

    public static /* synthetic */ boolean a(p0 p0Var) {
        return p0Var.b;
    }

    public static /* synthetic */ boolean a(p0 p0Var, boolean z) {
        p0Var.b = z;
        return z;
    }
}
