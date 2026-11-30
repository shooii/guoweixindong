package defpackage;

import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class er5 {
    public String a;
    public String b;
    public int c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String[] l;

    public er5(er5$a er5_a) {
        this.c = 1;
        this.l = null;
        this.g = er5$a.a(er5_a);
        this.h = er5$a.e(er5_a);
        this.j = er5$a.f(er5_a);
        this.i = er5$a.g(er5_a);
        this.c = er5$a.h(er5_a) ? 1 : 0;
        this.k = er5$a.i(er5_a);
        this.l = er5$a.j(er5_a);
        this.b = fr5.o(this.h);
        this.a = fr5.o(this.j);
        this.d = fr5.o(this.i);
        this.e = fr5.o(b(this.l));
        this.f = fr5.o(this.k);
    }

    public static String b(String[] strArr) {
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

    public static String[] d(String str) {
        try {
            return str.split(";");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public final String a() {
        if (TextUtils.isEmpty(this.j) && !TextUtils.isEmpty(this.a)) {
            this.j = fr5.t(this.a);
        }
        return this.j;
    }

    public final void c(boolean z) {
        this.c = z ? 1 : 0;
    }

    public final String e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (er5.class != obj.getClass()) {
            return false;
        }
        try {
            return this.j.equals(((er5) obj).j) && this.g.equals(((er5) obj).g) && this.h.equals(((er5) obj).h);
        } catch (Throwable unused) {
        }
    }

    public final String f() {
        if (TextUtils.isEmpty(this.h) && !TextUtils.isEmpty(this.b)) {
            this.h = fr5.t(this.b);
        }
        return this.h;
    }

    public final String g() {
        if (TextUtils.isEmpty(this.k) && !TextUtils.isEmpty(this.f)) {
            this.k = fr5.t(this.f);
        }
        if (TextUtils.isEmpty(this.k)) {
            this.k = "standard";
        }
        return this.k;
    }

    public final boolean h() {
        return this.c == 1;
    }

    public final String[] i() {
        String[] strArr = this.l;
        if ((strArr == null || strArr.length == 0) && !TextUtils.isEmpty(this.e)) {
            this.l = d(fr5.t(this.e));
        }
        return (String[]) this.l.clone();
    }

    public /* synthetic */ er5(er5$a er5_a, byte b) {
        this(er5_a);
    }
}
