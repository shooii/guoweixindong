package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xl4 extends i51 {
    public yl4 A;
    public float B;
    public boolean C;

    public xl4(Object obj, pq1 pq1Var) {
        super(obj, pq1Var);
        this.A = null;
        this.B = Float.MAX_VALUE;
        this.C = false;
    }

    @Override // defpackage.i51
    public void h() {
        m();
        this.A.g(d());
        super.h();
    }

    @Override // defpackage.i51
    public boolean j(long j) {
        float f;
        boolean z = this.C;
        float f2 = this.B;
        if (z) {
            if (f2 != Float.MAX_VALUE) {
                this.A.e(f2);
                this.B = Float.MAX_VALUE;
            }
            this.b = this.A.a();
            this.a = BitmapDescriptorFactory.HUE_RED;
            this.C = false;
            return true;
        }
        yl4 yl4Var = this.A;
        if (f2 != Float.MAX_VALUE) {
            yl4Var.a();
            long j2 = j / 2;
            i51$o i51_oH = this.A.h(this.b, this.a, j2);
            this.A.e(this.B);
            this.B = Float.MAX_VALUE;
            i51$o i51_oH2 = this.A.h(i51_oH.a, i51_oH.b, j2);
            f = i51_oH2.a;
            this.b = f;
            this.a = i51_oH2.b;
        } else {
            i51$o i51_oH3 = yl4Var.h(this.b, this.a, j);
            f = i51_oH3.a;
            this.b = f;
            this.a = i51_oH3.b;
        }
        float fMax = Math.max(f, this.h);
        this.b = fMax;
        float fMin = Math.min(fMax, this.g);
        this.b = fMin;
        if (!l(fMin, this.a)) {
            return false;
        }
        this.b = this.A.a();
        this.a = BitmapDescriptorFactory.HUE_RED;
        return true;
    }

    public void k(float f) {
        if (e()) {
            this.B = f;
            return;
        }
        yl4 yl4Var = this.A;
        if (yl4Var == null) {
            yl4Var = new yl4(f);
            this.A = yl4Var;
        }
        yl4Var.e(f);
        h();
    }

    public boolean l(float f, float f2) {
        return this.A.c(f, f2);
    }

    public final void m() {
        yl4 yl4Var = this.A;
        if (yl4Var == null) {
            zu.a("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
            return;
        }
        double dA = yl4Var.a();
        if (dA > this.g) {
            zu.a("Final position of the spring cannot be greater than the max value.");
        } else {
            if (dA >= this.h) {
                return;
            }
            zu.a("Final position of the spring cannot be less than the min value.");
        }
    }

    public xl4 n(yl4 yl4Var) {
        this.A = yl4Var;
        return this;
    }
}
