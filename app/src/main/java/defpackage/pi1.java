package defpackage;

import java.lang.reflect.Constructor;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class pi1 {
    public String a;
    public String b;
    public String c;
    public int d;
    public long e;
    public boolean f;
    public String[] g;
    public Class h;
    public Class i;
    public Class j;
    public Class k;
    public boolean l;
    public boolean m;
    public String n;
    public Locale o;
    public String p;
    public boolean q;

    public w63 a() {
        Class cls = this.k;
        if (cls != null && w63.class.isAssignableFrom(cls)) {
            try {
                Constructor declaredConstructor = this.k.getDeclaredConstructor(null);
                declaredConstructor.setAccessible(true);
                return (w63) declaredConstructor.newInstance(null);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public void b() {
        this.a = null;
        this.b = null;
        this.c = null;
        this.d = 0;
        this.e = 0L;
        this.f = false;
        this.q = false;
        this.g = null;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = false;
        this.m = false;
        this.n = null;
        this.o = null;
        this.p = null;
    }
}
