package com.amap.api.col.s;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cc {
    private String a;
    private String b;
    private int c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String[] l;

    private cc(cc$a cc_a) {
        this.c = 1;
        this.l = null;
        this.g = cc$a.a(cc_a);
        this.h = cc$a.b(cc_a);
        this.j = cc$a.c(cc_a);
        this.i = cc$a.d(cc_a);
        this.c = cc$a.e(cc_a) ? 1 : 0;
        this.k = cc$a.f(cc_a);
        this.l = cc$a.g(cc_a);
        this.b = cd.b(this.h);
        this.a = cd.b(this.j);
        this.d = cd.b(this.i);
        this.e = cd.b(a(this.l));
        this.f = cd.b(this.k);
    }

    private static String a(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            for (String str : strArr) {
                sb.append(str);
                sb.append(";");
            }
            return sb.toString();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public final String b() {
        if (TextUtils.isEmpty(this.j) && !TextUtils.isEmpty(this.a)) {
            this.j = cd.c(this.a);
        }
        return this.j;
    }

    public final String c() {
        return this.g;
    }

    public final String d() {
        if (TextUtils.isEmpty(this.h) && !TextUtils.isEmpty(this.b)) {
            this.h = cd.c(this.b);
        }
        return this.h;
    }

    public final String e() {
        if (TextUtils.isEmpty(this.k) && !TextUtils.isEmpty(this.f)) {
            this.k = cd.c(this.f);
        }
        if (TextUtils.isEmpty(this.k)) {
            this.k = "standard";
        }
        return this.k;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (cc.class != obj.getClass()) {
            return false;
        }
        try {
            return this.j.equals(((cc) obj).j) && this.g.equals(((cc) obj).g) && this.h.equals(((cc) obj).h);
        } catch (Throwable unused) {
        }
    }

    public final boolean f() {
        return this.c == 1;
    }

    public final String[] g() {
        String[] strArr = this.l;
        if ((strArr == null || strArr.length == 0) && !TextUtils.isEmpty(this.e)) {
            this.l = a(cd.c(this.e));
        }
        return (String[]) this.l.clone();
    }

    private static String[] a(String str) {
        try {
            return str.split(";");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public final void a() {
        this.c = 1;
    }

    private cc() {
        this.c = 1;
        this.l = null;
    }

    public /* synthetic */ cc(cc$a cc_a, byte b) {
        this(cc_a);
    }
}
