package com.amap.api.mapcore2d;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ea {
    protected String a;
    String b;
    String c;
    String d;
    String e;
    int f;
    int g;
    private String h;
    private boolean i;
    private boolean j;
    private boolean k;

    public ea(String str, String str2, String str3, boolean z, boolean z2) {
        this.j = false;
        this.a = str;
        this.h = str2;
        this.i = z;
        this.k = z2;
        try {
            String[] strArrSplit = str.split("/");
            int length = strArrSplit.length;
            if (length <= 1) {
                return;
            }
            String str4 = strArrSplit[length - 1];
            this.b = str4;
            String[] strArrSplit2 = str4.split("_");
            this.c = strArrSplit2[0];
            this.d = strArrSplit2[2];
            this.e = strArrSplit2[1];
            this.f = Integer.parseInt(strArrSplit2[3]);
            this.g = Integer.parseInt(strArrSplit2[4].split("\\.")[0]);
        } catch (Throwable th) {
            eh.a(th, "DexDownloadItem", "DexDownloadItem");
        }
    }

    public String a() {
        return this.a;
    }

    public String b() {
        return this.h;
    }

    public String c() {
        return this.d;
    }

    public boolean d() {
        return this.i;
    }

    public boolean e() {
        return this.j;
    }

    public boolean f() {
        return this.k;
    }

    public void a(boolean z) {
        this.j = z;
    }

    public ea(String str, String str2, String str3, boolean z) {
        this(str, str2, str3, false, z);
    }
}
