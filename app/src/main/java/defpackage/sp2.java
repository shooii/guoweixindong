package defpackage;

import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class sp2 {
    public int a;
    public final tp2 b;
    public final ln2 c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;

    public sp2(int i) {
        this.a = i;
        if (i <= 0) {
            xm5.a("maxSize <= 0");
            throw null;
        }
        this.b = new tp2(0, 0.75f);
        this.c = new ln2();
    }

    public Object a(Object obj) {
        obj.getClass();
        return null;
    }

    public void b(boolean z, Object obj, Object obj2, Object obj3) {
        obj.getClass();
        obj2.getClass();
    }

    public final Object c(Object obj) {
        Object objD;
        obj.getClass();
        synchronized (this.c) {
            Object objA = this.b.a(obj);
            if (objA != null) {
                this.h++;
                return objA;
            }
            this.i++;
            Object objA2 = a(obj);
            if (objA2 == null) {
                return null;
            }
            synchronized (this.c) {
                try {
                    this.f++;
                    objD = this.b.d(obj, objA2);
                    if (objD != null) {
                        this.b.d(obj, objD);
                    } else {
                        this.d += e(obj, objA2);
                        y55 y55Var = y55.a;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (objD != null) {
                b(false, obj, objA2, objD);
                return objD;
            }
            g(this.a);
            return objA2;
        }
    }

    public final Object d(Object obj, Object obj2) {
        Object objD;
        obj.getClass();
        obj2.getClass();
        synchronized (this.c) {
            try {
                this.e++;
                this.d += e(obj, obj2);
                objD = this.b.d(obj, obj2);
                if (objD != null) {
                    this.d -= e(obj, objD);
                }
                y55 y55Var = y55.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objD != null) {
            b(false, obj, objD, obj2);
        }
        g(this.a);
        return objD;
    }

    public final int e(Object obj, Object obj2) {
        int iF = f(obj, obj2);
        if (iF >= 0) {
            return iF;
        }
        throw new IllegalStateException(("Negative size: " + obj + '=' + obj2).toString());
    }

    public int f(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        return 1;
    }

    public void g(int i) {
        Object key;
        Object value;
        while (true) {
            synchronized (this.c) {
                try {
                    if (this.d < 0 || (this.b.c() && this.d != 0)) {
                        break;
                    }
                    if (this.d > i && !this.b.c()) {
                        Map$Entry map$Entry = (Map$Entry) pf0.U(this.b.b());
                        if (map$Entry == null) {
                            return;
                        }
                        key = map$Entry.getKey();
                        value = map$Entry.getValue();
                        this.b.e(key);
                        this.d -= e(key, value);
                        this.g++;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
            b(true, key, value, null);
        }
        throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
    }

    public String toString() {
        String str;
        synchronized (this.c) {
            try {
                int i = this.h;
                int i2 = this.i + i;
                str = "LruCache[maxSize=" + this.a + ",hits=" + this.h + ",misses=" + this.i + ",hitRate=" + (i2 != 0 ? (i * 100) / i2 : 0) + "%]";
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }
}
