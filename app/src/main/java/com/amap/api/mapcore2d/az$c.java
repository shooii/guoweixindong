package com.amap.api.mapcore2d;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class az$c {
    public boolean a;
    final /* synthetic */ az b;
    private b c;
    private ArrayList<cc> d;

    private az$c(az azVar, b bVar) {
        this.b = azVar;
        this.a = true;
        this.c = bVar;
        this.d = new ArrayList<>();
    }

    public void a(float f) {
        double d;
        az azVar = this.b;
        av avVar = azVar.h;
        if (f != avVar.j) {
            avVar.j = f;
            int i = (int) f;
            double d2 = avVar.d / ((double) (1 << i));
            float f2 = f - i;
            double d3 = f2;
            if (d3 < az.a) {
                int i2 = avVar.b;
                int i3 = (int) (((double) i2) * ((d3 * 0.4d) + 1.0d));
                avVar.a = i3;
                d = d2 / (((double) i3) / ((double) i2));
            } else {
                int i4 = avVar.b;
                int i5 = (int) (i4 / (2.0f / (2.0f - ((1.0f - f2) * 0.4f))));
                avVar.a = i5;
                d = (d2 / 2.0d) / (((double) i5) / ((double) i4));
            }
            avVar.k = d;
            b bVar = azVar.g;
            bVar.c[1] = f;
            bVar.f.a(f);
        }
        a(false, false);
    }

    public void b(w wVar) {
        w wVarF = this.b.c.f();
        if (wVar == null || wVar.equals(wVarF)) {
            return;
        }
        if (q.s) {
            this.b.h.l = this.b.h.a(wVar);
        }
        a(false, true);
    }

    public int c() {
        return q.n;
    }

    public int d() {
        return q.o;
    }

    public float e() {
        try {
            return this.b.h.j;
        } catch (Throwable th) {
            cm.a(th, "Mediator", "getZoomLevel");
            return BitmapDescriptorFactory.HUE_RED;
        }
    }

    public w f() {
        av avVar = this.b.h;
        w wVarB = avVar.b(avVar.l);
        az azVar = this.b;
        az$b az_b = azVar.d;
        return (az_b == null || !az_b.a) ? wVarB : azVar.h.m;
    }

    public b g() {
        return this.c;
    }

    public /* synthetic */ az$c(az azVar, b bVar, az$1 az_1) {
        this(azVar, bVar);
    }

    public int b() {
        try {
            return this.b.h.h;
        } catch (Throwable th) {
            cm.a(th, "Mediator", "getMinZoomLevel");
            return 0;
        }
    }

    public void b(int i) {
        if (i <= 0) {
            return;
        }
        try {
            this.b.h.h = i;
            q.b(i);
        } catch (Throwable th) {
            cm.a(th, "Mediator", "setMinZoomLevel");
        }
    }

    public void b(cc ccVar) {
        this.d.remove(ccVar);
    }

    public static /* synthetic */ b a(az$c az_c) {
        return az_c.c;
    }

    public void a(int i, int i2) {
        if (i == q.n && i2 == q.o) {
            return;
        }
        q.n = i;
        q.o = i2;
        a(true, false);
    }

    public void a(w wVar) {
        if (wVar == null) {
            return;
        }
        if (q.s) {
            this.b.h.l = this.b.h.a(wVar);
        }
        a(false, false);
    }

    public int a() {
        try {
            return this.b.h.i;
        } catch (Throwable th) {
            cm.a(th, "Mediator", "getMaxZoomLevel");
            return 0;
        }
    }

    public void a(int i) {
        if (i <= 0) {
            return;
        }
        try {
            this.b.h.i = i;
            q.a(i);
        } catch (Throwable th) {
            cm.a(th, "Mediator", "setMaxZoomLevel");
        }
    }

    public void a(cc ccVar) {
        this.d.add(ccVar);
    }

    public void a(boolean z, boolean z2) {
        bu buVar;
        ArrayList<cc> arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            cc ccVar = arrayList.get(i);
            i++;
            ccVar.a(z, z2);
        }
        b bVar = this.b.g;
        if (bVar == null || (buVar = bVar.i) == null) {
            return;
        }
        buVar.a(true);
        this.b.g.postInvalidate();
    }
}
