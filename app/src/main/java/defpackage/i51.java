package defpackage;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class i51 implements fa$b {
    public static final i51$p m = new i51$f("translationX");
    public static final i51$p n = new i51$g("translationY");
    public static final i51$p o = new i51$h("translationZ");
    public static final i51$p p = new i51$i("scaleX");
    public static final i51$p q = new i51$j("scaleY");
    public static final i51$p r = new i51$k("rotation");
    public static final i51$p s = new i51$l("rotationX");
    public static final i51$p t = new i51$m("rotationY");
    public static final i51$p u = new i51$n("x");
    public static final i51$p v = new i51$a("y");
    public static final i51$p w = new i51$b("z");
    public static final i51$p x = new i51$c("alpha");
    public static final i51$p y = new i51$d("scrollX");
    public static final i51$p z = new i51$e("scrollY");
    public final Object d;
    public final pq1 e;
    public float j;
    public float a = BitmapDescriptorFactory.HUE_RED;
    public float b = Float.MAX_VALUE;
    public boolean c = false;
    public boolean f = false;
    public float g = Float.MAX_VALUE;
    public float h = -Float.MAX_VALUE;
    public long i = 0;
    public final ArrayList k = new ArrayList();
    public final ArrayList l = new ArrayList();

    public i51(Object obj, pq1 pq1Var) {
        this.d = obj;
        this.e = pq1Var;
        if (pq1Var == r || pq1Var == s || pq1Var == t) {
            this.j = 0.1f;
            return;
        }
        if (pq1Var == x) {
            this.j = 0.00390625f;
        } else if (pq1Var == p || pq1Var == q) {
            this.j = 0.00390625f;
        } else {
            this.j = 1.0f;
        }
    }

    public static void f(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    @Override // defpackage.fa$b
    public boolean a(long j) {
        long j2 = this.i;
        if (j2 == 0) {
            this.i = j;
            g(this.b);
            return false;
        }
        this.i = j;
        boolean zJ = j(j - j2);
        float fMin = Math.min(this.b, this.g);
        this.b = fMin;
        float fMax = Math.max(fMin, this.h);
        this.b = fMax;
        g(fMax);
        if (zJ) {
            b(false);
        }
        return zJ;
    }

    public final void b(boolean z2) {
        int i = 0;
        this.f = false;
        fa.d().g(this);
        this.i = 0L;
        this.c = false;
        while (true) {
            int size = this.k.size();
            ArrayList arrayList = this.k;
            if (i >= size) {
                f(arrayList);
                return;
            } else {
                if (arrayList.get(i) != null) {
                    ch5.a(this.k.get(i));
                    throw null;
                }
                i++;
            }
        }
    }

    public final float c() {
        return this.e.a(this.d);
    }

    public float d() {
        return this.j * 0.75f;
    }

    public boolean e() {
        return this.f;
    }

    public void g(float f) {
        this.e.b(this.d, f);
        int i = 0;
        while (true) {
            int size = this.l.size();
            ArrayList arrayList = this.l;
            if (i >= size) {
                f(arrayList);
                return;
            } else {
                if (arrayList.get(i) != null) {
                    ch5.a(this.l.get(i));
                    throw null;
                }
                i++;
            }
        }
    }

    public void h() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f) {
            return;
        }
        i();
    }

    public final void i() {
        if (this.f) {
            return;
        }
        this.f = true;
        if (!this.c) {
            this.b = c();
        }
        float f = this.b;
        if (f > this.g || f < this.h) {
            xm5.a("Starting value need to be in between min value and max value");
        } else {
            fa.d().a(this, 0L);
        }
    }

    public abstract boolean j(long j);
}
