package com.amap.api.mapcore2d;

import android.graphics.PointF;
import android.os.RemoteException;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.View;
import android.view.View$OnKeyListener;
import com.alibaba.fastjson.parser.JSONToken;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
final class aq implements View$OnKeyListener {
    private az c;
    private float a = BitmapDescriptorFactory.HUE_RED;
    private float b = BitmapDescriptorFactory.HUE_RED;
    private boolean d = false;
    private aq$b e = new aq$b(this, null);
    private aq$a f = new aq$a(this, null);

    public aq(az azVar) {
        this.c = azVar;
    }

    private boolean b(w wVar) {
        az azVar;
        az$c az_c;
        w wVarF;
        if (wVar == null || (azVar = this.c) == null || (az_c = azVar.c) == null || (wVarF = az_c.f()) == null) {
            return false;
        }
        return (wVar.b() == wVarF.b() && wVar.a() == wVarF.a()) ? false : true;
    }

    private void c(w wVar) {
        az$c az_c;
        b bVar;
        az azVar = this.c;
        if (azVar != null && (bVar = azVar.g) != null) {
            bVar.r();
        }
        az azVar2 = this.c;
        if (azVar2 == null || (az_c = azVar2.c) == null) {
            return;
        }
        az_c.a(wVar);
    }

    private float e(float f) {
        az$c az_c;
        az azVar = this.c;
        if (azVar != null && (az_c = azVar.c) != null) {
            b bVarG = az_c.g();
            bVarG.r();
            f = bVarG.a(f);
            this.c.c.a(f);
            try {
                if (!this.c.g.c().isScaleControlsEnabled()) {
                    return f;
                }
                this.c.g.s();
                return f;
            } catch (RemoteException e) {
                cm.a(e, "MapController", "setZoom");
            }
        }
        return f;
    }

    private boolean f(float f) {
        az$c az_c;
        az azVar = this.c;
        return (azVar == null || (az_c = azVar.c) == null || f == az_c.e()) ? false : true;
    }

    public Pair<Float, Boolean> a(float f, float f2, int i, int i2, int i3, int i4) {
        az$c az_c;
        float f3;
        if (f <= BitmapDescriptorFactory.HUE_RED || f2 <= BitmapDescriptorFactory.HUE_RED) {
            return null;
        }
        az azVar = this.c;
        if (azVar == null || (az_c = azVar.c) == null || azVar.b == null) {
            return null;
        }
        try {
            az_c.e();
            int iB = this.c.b.b(i, i2, i3);
            int iA = this.c.b.a(i, i2, i4);
            if (iB == 0 && iA == 0) {
                this.a = f;
                this.b = f2;
                return null;
            }
            double d = iB / f2;
            double dMin = Math.min(iA / f, d);
            av avVar = this.c.h;
            double d2 = avVar.k / dMin;
            double d3 = avVar.d;
            int i5 = 0;
            while (true) {
                d3 /= 2.0d;
                if (d3 <= d2) {
                    break;
                }
                i5++;
            }
            try {
                float fD = d((float) (((double) i5) + (Math.log((this.c.h.d / ((double) (1 << i5))) / d2) / Math.log(2.0d))));
                float f4 = (int) fD;
                double d4 = fD - f4;
                double d5 = az.a;
                if (d4 > 1.0d - ((1.0d - d5) * 0.4d)) {
                    f3 = (float) d5;
                    fD = f3 + f4;
                } else if (d4 > d5) {
                    d5 -= 9.999999747378752E-5d;
                    f3 = (float) d5;
                    fD = f3 + f4;
                } else if (Math.abs(d4 - d5) <= 9.999999747378752E-5d) {
                    f3 = (float) (az.a - 9.999999747378752E-5d);
                    fD = f3 + f4;
                }
                return new Pair<>(Float.valueOf(fD), Boolean.valueOf(dMin == d));
            } catch (Exception e) {
                e = e;
                cm.a(e, "MapController", "zoomToSpan");
                return 0;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public void d(int i, int i2) {
        if (this.d) {
            this.d = false;
            return;
        }
        if ((i == 0 && i2 == 0) || this.c == null) {
            return;
        }
        try {
            if (q.s) {
                PointF pointF = new PointF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
                PointF pointF2 = new PointF(i, i2);
                az azVar = this.c;
                azVar.h.a(pointF, pointF2, azVar.c.e());
            }
            this.c.c.a(false, false);
        } catch (Throwable th) {
            cm.a(th, "MapController", "scrollBy");
        }
    }

    public void g() {
        this.f.b();
    }

    @Override // android.view.View$OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        switch (i) {
            case 19:
                d(0, -10);
                return true;
            case 20:
                d(0, 10);
                return true;
            case JSONToken.SET /* 21 */:
                d(-10, 0);
                return true;
            case JSONToken.TREE_SET /* 22 */:
                d(10, 0);
                return true;
            default:
                return false;
        }
    }

    public boolean f() {
        return this.f.a();
    }

    public float c(float f) {
        if (!f(f)) {
            return f;
        }
        e(f);
        return f;
    }

    public boolean c() {
        return a(0);
    }

    public boolean c(int i, int i2) {
        return a(i, i2, true, true);
    }

    public void b(float f) {
        this.b = f;
    }

    public float b() {
        return this.b;
    }

    public boolean b(int i, int i2) {
        az$c az_c;
        az azVar = this.c;
        if (azVar == null || (az_c = azVar.c) == null) {
            return false;
        }
        return a(az_c.c() / 2, this.c.c.d() / 2, false, false, i, i2);
    }

    public boolean b(int i) {
        return b(1, i);
    }

    public boolean b(float f, int i) {
        return a(this.c.c.c() / 2, this.c.c.d() / 2, f, i);
    }

    public void b(boolean z) {
        this.e.a();
        this.f.b();
    }

    public void e() {
        this.d = true;
    }

    public boolean d() {
        return b(0);
    }

    public float d(float f) {
        az$c az_c;
        az azVar = this.c;
        if (azVar != null && (az_c = azVar.c) != null) {
            if (f < az_c.b()) {
                f = this.c.c.b();
            }
            if (f > this.c.c.a()) {
                return this.c.c.a();
            }
        }
        return f;
    }

    public float a() {
        return this.a;
    }

    public void a(float f) {
        this.a = f;
    }

    public void a(w wVar) {
        if (b(wVar)) {
            c(wVar);
        }
    }

    public void a(w wVar, float f) {
        if (b(wVar) || f(f)) {
            c(wVar);
            e(f);
        }
    }

    public float a(float f, int i) {
        int i2 = q.c;
        if (f >= i2) {
            f = i2;
        }
        int i3 = q.d;
        if (f <= i3) {
            f = i3;
        }
        if (!f(f)) {
            return f;
        }
        b(f, i);
        return f;
    }

    public void a(float f, float f2) {
        a(f, f2, 0, 0, 0);
    }

    public static /* synthetic */ az a(aq aqVar) {
        return aqVar.c;
    }

    public void a(float f, float f2, int i, int i2, int i3) {
        az azVar;
        az$c az_c;
        float f3;
        float fD = BitmapDescriptorFactory.HUE_RED;
        if (f <= BitmapDescriptorFactory.HUE_RED || f2 <= BitmapDescriptorFactory.HUE_RED || (azVar = this.c) == null || (az_c = azVar.c) == null || azVar.b == null) {
            return;
        }
        try {
            float fE = az_c.e();
            int iB = this.c.b.b(i, i2, i3);
            int iA = this.c.b.a(i, i2, i3);
            if (iB == 0 && iA == 0) {
                this.a = f;
                this.b = f2;
                return;
            }
            try {
                double dMin = Math.min(iA / f, iB / f2);
                av avVar = this.c.h;
                double d = avVar.k / dMin;
                double d2 = avVar.d;
                int i4 = 0;
                while (true) {
                    d2 /= 2.0d;
                    if (d2 <= d) {
                        break;
                    } else {
                        i4++;
                    }
                }
                fD = d((float) (((double) i4) + (Math.log((this.c.h.d / ((double) (1 << i4))) / d) / Math.log(2.0d))));
                float f4 = (int) fD;
                double d3 = fD - f4;
                double d4 = az.a;
                if (d3 > 1.0d - ((1.0d - d4) * 0.4d)) {
                    f3 = (float) d4;
                    fD = f4 + f3;
                } else if (d3 > d4) {
                    d4 -= 9.999999747378752E-5d;
                    f3 = (float) d4;
                    fD = f4 + f3;
                } else if (Math.abs(d3 - d4) <= 9.999999747378752E-5d) {
                    f3 = (float) (az.a - 9.999999747378752E-5d);
                    fD = f4 + f3;
                }
            } catch (Exception e) {
                e = e;
                fD = fE;
                cm.a(e, "MapController", "zoomToSpan");
            }
            c(fD);
        } catch (Exception e2) {
            e = e2;
        }
    }

    public boolean a(int i) {
        return a(1, i);
    }

    public boolean a(int i, int i2) {
        az$c az_c;
        az azVar = this.c;
        if (azVar == null || (az_c = azVar.c) == null) {
            return false;
        }
        return a(az_c.c() / 2, this.c.c.d() / 2, true, false, i, i2);
    }

    public void a(boolean z) {
        this.c.c.g().r();
        az azVar = this.c;
        float fA = this.c.c.g().a(z ? azVar.c.e() + 1.0f : azVar.c.e() - 1.0f);
        if (fA != this.c.c.e()) {
            c(fA);
        }
    }

    public boolean a(float f, int i, int i2, int i3) {
        return a(i, i2, f, i3);
    }

    public void a(w wVar, int i) {
        this.f.a(wVar, null, null, i);
    }

    public void a(int i, int i2, int i3) {
        if (this.d) {
            this.d = false;
            return;
        }
        if ((i == 0 && i2 == 0) || this.c == null) {
            return;
        }
        try {
            if (q.s) {
                a(this.c.h.a(new PointF(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED), new PointF(i, i2)), i3);
            }
            this.c.c.a(false, false);
        } catch (Throwable th) {
            cm.a(th, "MapController", "scrollBy");
        }
    }

    public void a(int i, int i2, float f, boolean z, boolean z2, int i3) {
        this.e.a(i, i2, f, z, z2, i3);
    }

    private boolean a(int i, int i2, boolean z, boolean z2, int i3, int i4) {
        az$c az_c;
        az azVar = this.c;
        boolean z3 = false;
        if (azVar != null && (az_c = azVar.c) != null) {
            az_c.g().r();
            az$c az_c2 = this.c.c;
            float fA = this.c.c.g().a(z ? az_c2.e() + i3 : az_c2.e() - i3);
            if (fA != this.c.c.e()) {
                a(i, i2, fA, z, z2, i4);
                z3 = true;
            }
            try {
                if (!this.c.g.c().isScaleControlsEnabled()) {
                    return z3;
                }
                this.c.g.s();
                return z3;
            } catch (RemoteException e) {
                cm.a(e, "MapController", "zoomWithAnimation");
            }
        }
        return z3;
    }

    public boolean a(int i, int i2, float f, int i3) {
        az$c az_c;
        az azVar = this.c;
        boolean z = false;
        if (azVar != null && (az_c = azVar.c) != null) {
            az_c.g().r();
            float fE = this.c.c.e();
            if (f != fE) {
                this.e.a(i, i2, f, fE, i3);
                z = true;
            }
            try {
                if (!this.c.g.c().isScaleControlsEnabled()) {
                    return z;
                }
                this.c.g.s();
                return z;
            } catch (RemoteException e) {
                cm.a(e, "MapController", "zoomToAnimation");
            }
        }
        return z;
    }

    private boolean a(int i, int i2, boolean z, boolean z2) {
        return a(i, i2, z, z2, 1, 0);
    }
}
