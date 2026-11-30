package com.amap.api.col.s;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class cc$a {
    private String a;
    private String b;
    private String c;
    private String d;
    private boolean e = true;
    private String f = "standard";
    private String[] g = null;

    public cc$a(String str, String str2, String str3) {
        this.a = str2;
        this.b = str2;
        this.d = str3;
        this.c = str;
    }

    public static /* synthetic */ String b(cc$a cc_a) {
        return cc_a.b;
    }

    public static /* synthetic */ String c(cc$a cc_a) {
        return cc_a.c;
    }

    public static /* synthetic */ String d(cc$a cc_a) {
        return cc_a.d;
    }

    public static /* synthetic */ boolean e(cc$a cc_a) {
        return cc_a.e;
    }

    public static /* synthetic */ String f(cc$a cc_a) {
        return cc_a.f;
    }

    public static /* synthetic */ String[] g(cc$a cc_a) {
        return cc_a.g;
    }

    public final cc a() throws bq {
        if (this.g != null) {
            return new cc(this, (byte) 0);
        }
        throw new bq("sdk packages is null");
    }

    public final cc$a a(boolean z) {
        this.e = z;
        return this;
    }

    public final cc$a a(String[] strArr) {
        if (strArr != null) {
            this.g = (String[]) strArr.clone();
        }
        return this;
    }

    public final cc$a a(String str) {
        this.b = str;
        return this;
    }

    public static /* synthetic */ String a(cc$a cc_a) {
        return cc_a.a;
    }
}
