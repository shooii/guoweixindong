package com.amap.api.mapcore2d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class da$a {
    private String a;
    private String b;
    private String c;
    private String d;
    private boolean e = true;
    private String f = "standard";
    private String[] g = null;

    public da$a(String str, String str2, String str3) {
        this.a = str2;
        this.b = str2;
        this.d = str3;
        this.c = str;
    }

    public static /* synthetic */ String b(da$a da_a) {
        return da_a.b;
    }

    public static /* synthetic */ String c(da$a da_a) {
        return da_a.c;
    }

    public static /* synthetic */ String d(da$a da_a) {
        return da_a.d;
    }

    public static /* synthetic */ boolean e(da$a da_a) {
        return da_a.e;
    }

    public static /* synthetic */ String f(da$a da_a) {
        return da_a.f;
    }

    public static /* synthetic */ String[] g(da$a da_a) {
        return da_a.g;
    }

    public da a() throws cp {
        if (this.g != null) {
            return new da(this, null);
        }
        throw new cp("sdk packages is null");
    }

    public da$a a(String[] strArr) {
        if (strArr != null) {
            this.g = (String[]) strArr.clone();
        }
        return this;
    }

    public da$a a(String str) {
        this.b = str;
        return this;
    }

    public static /* synthetic */ String a(da$a da_a) {
        return da_a.a;
    }
}
