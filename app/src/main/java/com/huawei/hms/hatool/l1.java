package com.huawei.hms.hatool;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class l1 {
    private s0 a;
    private s0 b;
    private s0 c;
    private s0 d;

    public l1(String str) {
    }

    public s0 a(String str) {
        if (str.equals("oper")) {
            return c();
        }
        if (str.equals("maint")) {
            return b();
        }
        if (str.equals("diffprivacy")) {
            return a();
        }
        if (str.equals("preins")) {
            return d();
        }
        v.f("hmsSdk", "HiAnalyticsInstData.getConfig(type): wrong type: ".concat(str));
        return null;
    }

    public s0 b() {
        return this.a;
    }

    public s0 c() {
        return this.b;
    }

    public s0 d() {
        return this.d;
    }

    public void b(s0 s0Var) {
        this.b = s0Var;
    }

    public s0 a() {
        return this.c;
    }

    public void a(s0 s0Var) {
        this.a = s0Var;
    }
}
