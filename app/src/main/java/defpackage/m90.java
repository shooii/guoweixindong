package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class m90 {
    public vi0 a;
    public vi0 b;
    public vi0 c;
    public vi0 d;
    public vi0 e;
    public vi0 f;
    public vi0 g;
    public ArrayList h;
    public int i;
    public int j;
    public float k = BitmapDescriptorFactory.HUE_RED;
    public int l;
    public int m;
    public int n;
    public boolean o;
    public int p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;

    public m90(vi0 vi0Var, int i, boolean z) {
        this.a = vi0Var;
        this.p = i;
        this.q = z;
    }

    public static boolean c(vi0 vi0Var, int i) {
        if (vi0Var.T() == 8 || vi0Var.Z[i] != vi0$b.MATCH_CONSTRAINT) {
            return false;
        }
        int i2 = vi0Var.y[i];
        return i2 == 0 || i2 == 3;
    }

    public void a() {
        if (!this.v) {
            b();
        }
        this.v = true;
    }

    public final void b() {
        int i = this.p * 2;
        vi0 vi0Var = this.a;
        this.o = true;
        vi0 vi0Var2 = vi0Var;
        boolean z = false;
        while (!z) {
            this.i++;
            vi0[] vi0VarArr = vi0Var.F0;
            int i2 = this.p;
            vi0 vi0Var3 = null;
            vi0VarArr[i2] = null;
            vi0Var.E0[i2] = null;
            if (vi0Var.T() != 8) {
                this.l++;
                vi0$b vi0_bS = vi0Var.s(this.p);
                vi0$b vi0_b = vi0$b.MATCH_CONSTRAINT;
                if (vi0_bS != vi0_b) {
                    this.m += vi0Var.C(this.p);
                }
                int iE = this.m + vi0Var.W[i].e();
                this.m = iE;
                int i3 = i + 1;
                this.m = iE + vi0Var.W[i3].e();
                int iE2 = this.n + vi0Var.W[i].e();
                this.n = iE2;
                this.n = iE2 + vi0Var.W[i3].e();
                if (this.b == null) {
                    this.b = vi0Var;
                }
                this.d = vi0Var;
                vi0$b[] vi0_bArr = vi0Var.Z;
                int i4 = this.p;
                if (vi0_bArr[i4] == vi0_b) {
                    int i5 = vi0Var.y[i4];
                    if (i5 == 0 || i5 == 3 || i5 == 2) {
                        this.j++;
                        float f = vi0Var.D0[i4];
                        if (f > BitmapDescriptorFactory.HUE_RED) {
                            this.k += f;
                        }
                        if (c(vi0Var, i4)) {
                            if (f < BitmapDescriptorFactory.HUE_RED) {
                                this.r = true;
                            } else {
                                this.s = true;
                            }
                            ArrayList arrayList = this.h;
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                this.h = arrayList;
                            }
                            arrayList.add(vi0Var);
                        }
                        if (this.f == null) {
                            this.f = vi0Var;
                        }
                        vi0 vi0Var4 = this.g;
                        if (vi0Var4 != null) {
                            vi0Var4.E0[this.p] = vi0Var;
                        }
                        this.g = vi0Var;
                    }
                    if (this.p == 0) {
                        if (vi0Var.w != 0 || vi0Var.z != 0 || vi0Var.A != 0) {
                            this.o = false;
                        }
                    } else if (vi0Var.x != 0 || vi0Var.C != 0 || vi0Var.D != 0) {
                        this.o = false;
                    }
                    if (vi0Var.d0 != BitmapDescriptorFactory.HUE_RED) {
                        this.o = false;
                        this.u = true;
                    }
                }
            }
            if (vi0Var2 != vi0Var) {
                vi0Var2.F0[this.p] = vi0Var;
            }
            ti0 ti0Var = vi0Var.W[i + 1].f;
            if (ti0Var != null) {
                vi0 vi0Var5 = ti0Var.d;
                ti0 ti0Var2 = vi0Var5.W[i].f;
                if (ti0Var2 != null && ti0Var2.d == vi0Var) {
                    vi0Var3 = vi0Var5;
                }
            }
            if (vi0Var3 == null) {
                vi0Var3 = vi0Var;
                z = true;
            }
            vi0Var2 = vi0Var;
            vi0Var = vi0Var3;
        }
        vi0 vi0Var6 = this.b;
        if (vi0Var6 != null) {
            this.m -= vi0Var6.W[i].e();
        }
        vi0 vi0Var7 = this.d;
        if (vi0Var7 != null) {
            this.m -= vi0Var7.W[i + 1].e();
        }
        this.c = vi0Var;
        if (this.p == 0 && this.q) {
            this.e = vi0Var;
        } else {
            this.e = this.a;
        }
        this.t = this.s && this.r;
    }
}
