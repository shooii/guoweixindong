package com.amap.api.mapcore2d;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
@du(a = "a")
public class da {

    @dv(a = "a1", b = 6)
    private String a;

    @dv(a = "a2", b = 6)
    private String b;

    @dv(a = "a6", b = 2)
    private int c;

    @dv(a = "a3", b = 6)
    private String d;

    @dv(a = "a4", b = 6)
    private String e;

    @dv(a = "a5", b = 6)
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String[] l;

    private da(da$a da_a) {
        this.c = 1;
        this.l = null;
        this.g = da$a.a(da_a);
        this.h = da$a.b(da_a);
        this.j = da$a.c(da_a);
        this.i = da$a.d(da_a);
        this.c = da$a.e(da_a) ? 1 : 0;
        this.k = da$a.f(da_a);
        this.l = da$a.g(da_a);
        this.b = db.b(this.h);
        this.a = db.b(this.j);
        this.d = db.b(this.i);
        this.e = db.b(a(this.l));
        this.f = db.b(this.k);
    }

    private String a(String[] strArr) {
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

    private String[] b(String str) {
        try {
            return str.split(";");
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static String h() {
        return "a6=1";
    }

    public String c() {
        if (TextUtils.isEmpty(this.h) && !TextUtils.isEmpty(this.b)) {
            this.h = db.c(this.b);
        }
        return this.h;
    }

    public String d() {
        if (TextUtils.isEmpty(this.i) && !TextUtils.isEmpty(this.d)) {
            this.i = db.c(this.d);
        }
        return this.i;
    }

    public String e() {
        if (TextUtils.isEmpty(this.k) && !TextUtils.isEmpty(this.f)) {
            this.k = db.c(this.f);
        }
        if (TextUtils.isEmpty(this.k)) {
            this.k = "standard";
        }
        return this.k;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        return getClass() == obj.getClass() && hashCode() == ((da) obj).hashCode();
    }

    public boolean f() {
        return this.c == 1;
    }

    public String[] g() {
        String[] strArr = this.l;
        if ((strArr == null || strArr.length == 0) && !TextUtils.isEmpty(this.e)) {
            this.l = b(db.c(this.e));
        }
        return (String[]) this.l.clone();
    }

    public int hashCode() {
        dk dkVar = new dk();
        dkVar.a(this.j).a(this.g).a(this.h).a((Object[]) this.l);
        return dkVar.a();
    }

    public String b() {
        return this.g;
    }

    public String a() {
        if (TextUtils.isEmpty(this.j) && !TextUtils.isEmpty(this.a)) {
            this.j = db.c(this.a);
        }
        return this.j;
    }

    public void a(boolean z) {
        this.c = z ? 1 : 0;
    }

    public static String a(String str) {
        HashMap map = new HashMap();
        map.put("a1", db.b(str));
        return dt.a((Map<String, String>) map);
    }

    private da() {
        this.c = 1;
        this.l = null;
    }

    public /* synthetic */ da(da$a da_a, da$1 da_1) {
        this(da_a);
    }
}
