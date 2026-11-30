package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vi0 {
    public static float K0 = 0.5f;
    public int A0;
    public boolean B0;
    public boolean C0;
    public float[] D0;
    public vi0[] E0;
    public vi0[] F0;
    public vi0 G0;
    public vi0 H0;
    public int I0;
    public int J0;
    public boolean K;
    public ti0 V;
    public ti0[] W;
    public ArrayList X;
    public boolean[] Y;
    public vi0$b[] Z;
    public vi0 a0;
    public int b0;
    public n90 c;
    public int c0;
    public n90 d;
    public float d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public int j0;
    public int k0;
    public int l0;
    public int m0;
    public int n0;
    public String o;
    public float o0;
    public float p0;
    public Object q0;
    public int r0;
    public int s0;
    public boolean t0;
    public String u0;
    public String v0;
    public boolean w0;
    public boolean x0;
    public boolean y0;
    public int z0;
    public boolean a = false;
    public ug5[] b = new ug5[2];
    public x32 e = null;
    public f95 f = null;
    public boolean[] g = {true, true};
    public boolean h = false;
    public boolean i = true;
    public boolean j = false;
    public boolean k = true;
    public int l = -1;
    public int m = -1;
    public sg5 n = new sg5(this);
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;
    public int t = -1;
    public int u = -1;
    public int v = 0;
    public int w = 0;
    public int x = 0;
    public int[] y = new int[2];
    public int z = 0;
    public int A = 0;
    public float B = 1.0f;
    public int C = 0;
    public int D = 0;
    public float E = 1.0f;
    public int F = -1;
    public float G = 1.0f;
    public int[] H = {Integer.MAX_VALUE, Integer.MAX_VALUE};
    public float I = BitmapDescriptorFactory.HUE_RED;
    public boolean J = false;
    public boolean L = false;
    public int M = 0;
    public int N = 0;
    public ti0 O = new ti0(this, ti0$b.LEFT);
    public ti0 P = new ti0(this, ti0$b.TOP);
    public ti0 Q = new ti0(this, ti0$b.RIGHT);
    public ti0 R = new ti0(this, ti0$b.BOTTOM);
    public ti0 S = new ti0(this, ti0$b.BASELINE);
    public ti0 T = new ti0(this, ti0$b.CENTER_X);
    public ti0 U = new ti0(this, ti0$b.CENTER_Y);

    public vi0() {
        ti0 ti0Var = new ti0(this, ti0$b.CENTER);
        this.V = ti0Var;
        this.W = new ti0[]{this.O, this.Q, this.P, this.R, this.S, ti0Var};
        this.X = new ArrayList();
        this.Y = new boolean[2];
        vi0$b vi0_b = vi0$b.FIXED;
        this.Z = new vi0$b[]{vi0_b, vi0_b};
        this.a0 = null;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = BitmapDescriptorFactory.HUE_RED;
        this.e0 = -1;
        this.f0 = 0;
        this.g0 = 0;
        this.h0 = 0;
        this.i0 = 0;
        this.j0 = 0;
        this.k0 = 0;
        this.l0 = 0;
        float f = K0;
        this.o0 = f;
        this.p0 = f;
        this.r0 = 0;
        this.s0 = 0;
        this.t0 = false;
        this.u0 = null;
        this.v0 = null;
        this.y0 = false;
        this.z0 = 0;
        this.A0 = 0;
        this.D0 = new float[]{-1.0f, -1.0f};
        this.E0 = new vi0[]{null, null};
        this.F0 = new vi0[]{null, null};
        this.G0 = null;
        this.H0 = null;
        this.I0 = -1;
        this.J0 = -1;
        d();
    }

    public int A() {
        return this.M;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[PHI: r0
  0x0086: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:46:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
    public void A0(String str) {
        float fAbs;
        int i = 0;
        if (str == null || str.length() == 0) {
            this.d0 = BitmapDescriptorFactory.HUE_RED;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i2 = 0;
        int i3 = -1;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (!strSubstring.equalsIgnoreCase("W")) {
                i2 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
            }
            i3 = i2;
            i2 = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        try {
            if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                String strSubstring2 = str.substring(i2);
                if (strSubstring2.length() > 0) {
                    fAbs = Float.parseFloat(strSubstring2);
                } else {
                    fAbs = i;
                }
            } else {
                String strSubstring3 = str.substring(i2, iIndexOf2);
                String strSubstring4 = str.substring(iIndexOf2 + 1);
                if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                    fAbs = i;
                } else {
                    float f = Float.parseFloat(strSubstring3);
                    float f2 = Float.parseFloat(strSubstring4);
                    if (f <= BitmapDescriptorFactory.HUE_RED || f2 <= BitmapDescriptorFactory.HUE_RED) {
                        fAbs = i;
                    } else {
                        fAbs = i3 == 1 ? Math.abs(f2 / f) : Math.abs(f / f2);
                    }
                }
            }
        } catch (NumberFormatException unused) {
        }
        i = (fAbs > i ? 1 : (fAbs == i ? 0 : -1));
        if (i > 0) {
            this.d0 = fAbs;
            this.e0 = i3;
        }
    }

    public int B() {
        return this.N;
    }

    public void B0(int i) {
        if (this.J) {
            int i2 = i - this.l0;
            int i3 = this.c0 + i2;
            this.g0 = i2;
            this.P.s(i2);
            this.R.s(i3);
            this.S.s(i);
            this.q = true;
        }
    }

    public int C(int i) {
        if (i == 0) {
            return U();
        }
        if (i == 1) {
            return v();
        }
        return 0;
    }

    public void C0(int i, int i2) {
        if (this.p) {
            return;
        }
        this.O.s(i);
        this.Q.s(i2);
        this.f0 = i;
        this.b0 = i2 - i;
        this.p = true;
    }

    public int D() {
        return this.H[1];
    }

    public void D0(int i) {
        this.O.s(i);
        this.f0 = i;
    }

    public int E() {
        return this.H[0];
    }

    public void E0(int i) {
        this.P.s(i);
        this.g0 = i;
    }

    public int F() {
        return this.n0;
    }

    public void F0(int i, int i2) {
        if (this.q) {
            return;
        }
        this.P.s(i);
        this.R.s(i2);
        this.g0 = i;
        this.c0 = i2 - i;
        if (this.J) {
            this.S.s(i + this.l0);
        }
        this.q = true;
    }

    public int G() {
        return this.m0;
    }

    public void G0(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        this.f0 = i;
        this.g0 = i2;
        if (this.s0 == 8) {
            this.b0 = 0;
            this.c0 = 0;
            return;
        }
        vi0$b[] vi0_bArr = this.Z;
        vi0$b vi0_b = vi0_bArr[0];
        vi0$b vi0_b2 = vi0$b.FIXED;
        if (vi0_b == vi0_b2 && i7 < (i6 = this.b0)) {
            i7 = i6;
        }
        if (vi0_bArr[1] == vi0_b2 && i8 < (i5 = this.c0)) {
            i8 = i5;
        }
        this.b0 = i7;
        this.c0 = i8;
        int i9 = this.n0;
        if (i8 < i9) {
            this.c0 = i9;
        }
        int i10 = this.m0;
        if (i7 < i10) {
            this.b0 = i10;
        } else {
            i10 = i7;
        }
        int i11 = this.A;
        if (i11 > 0 && vi0_b == vi0$b.MATCH_CONSTRAINT) {
            this.b0 = Math.min(i10, i11);
        }
        int i12 = this.D;
        if (i12 > 0 && this.Z[1] == vi0$b.MATCH_CONSTRAINT) {
            this.c0 = Math.min(this.c0, i12);
        }
        int i13 = this.b0;
        if (i7 != i13) {
            this.l = i13;
        }
        int i14 = this.c0;
        if (i8 != i14) {
            this.m = i14;
        }
    }

    public vi0 H(int i) {
        ti0 ti0Var;
        ti0 ti0Var2;
        if (i != 0) {
            if (i == 1 && (ti0Var2 = (ti0Var = this.R).f) != null && ti0Var2.f == ti0Var) {
                return ti0Var2.d;
            }
            return null;
        }
        ti0 ti0Var3 = this.Q;
        ti0 ti0Var4 = ti0Var3.f;
        if (ti0Var4 == null || ti0Var4.f != ti0Var3) {
            return null;
        }
        return ti0Var4.d;
    }

    public void H0(boolean z) {
        this.J = z;
    }

    public vi0 I() {
        return this.a0;
    }

    public void I0(int i) {
        this.c0 = i;
        int i2 = this.n0;
        if (i < i2) {
            this.c0 = i2;
        }
    }

    public vi0 J(int i) {
        ti0 ti0Var;
        ti0 ti0Var2;
        if (i != 0) {
            if (i == 1 && (ti0Var2 = (ti0Var = this.P).f) != null && ti0Var2.f == ti0Var) {
                return ti0Var2.d;
            }
            return null;
        }
        ti0 ti0Var3 = this.O;
        ti0 ti0Var4 = ti0Var3.f;
        if (ti0Var4 == null || ti0Var4.f != ti0Var3) {
            return null;
        }
        return ti0Var4.d;
    }

    public void J0(float f) {
        this.o0 = f;
    }

    public int K() {
        return V() + this.b0;
    }

    public void K0(int i) {
        this.z0 = i;
    }

    public ug5 L(int i) {
        if (i == 0) {
            return this.e;
        }
        if (i == 1) {
            return this.f;
        }
        return null;
    }

    public void L0(int i, int i2) {
        this.f0 = i;
        int i3 = i2 - i;
        this.b0 = i3;
        int i4 = this.m0;
        if (i3 < i4) {
            this.b0 = i4;
        }
    }

    public void M(StringBuilder sb) {
        sb.append("  " + this.o + ":{\n");
        StringBuilder sb2 = new StringBuilder("    actualWidth:");
        sb2.append(this.b0);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("    actualHeight:" + this.c0);
        sb.append("\n");
        sb.append("    actualLeft:" + this.f0);
        sb.append("\n");
        sb.append("    actualTop:" + this.g0);
        sb.append("\n");
        O(sb, "left", this.O);
        O(sb, "top", this.P);
        O(sb, "right", this.Q);
        O(sb, "bottom", this.R);
        O(sb, "baseline", this.S);
        O(sb, "centerX", this.T);
        O(sb, "centerY", this.U);
        N(sb, "    width", this.b0, this.m0, this.H[0], this.l, this.z, this.w, this.B, this.D0[0]);
        N(sb, "    height", this.c0, this.n0, this.H[1], this.m, this.C, this.x, this.E, this.D0[1]);
        w0(sb, "    dimensionRatio", this.d0, this.e0);
        u0(sb, "    horizontalBias", this.o0, K0);
        u0(sb, "    verticalBias", this.p0, K0);
        v0(sb, "    horizontalChainStyle", this.z0, 0);
        v0(sb, "    verticalChainStyle", this.A0, 0);
        sb.append("  }");
    }

    public void M0(vi0$b vi0_b) {
        this.Z[0] = vi0_b;
    }

    public final void N(StringBuilder sb, String str, int i, int i2, int i3, int i4, int i5, int i6, float f, float f2) {
        sb.append(str);
        sb.append(" :  {\n");
        v0(sb, "      size", i, 0);
        v0(sb, "      min", i2, 0);
        v0(sb, "      max", i3, Integer.MAX_VALUE);
        v0(sb, "      matchMin", i5, 0);
        v0(sb, "      matchDef", i6, 0);
        u0(sb, "      matchPercent", f, 1.0f);
        sb.append("    },\n");
    }

    public void N0(int i, int i2, int i3, float f) {
        this.w = i;
        this.z = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.A = i3;
        this.B = f;
        if (f <= BitmapDescriptorFactory.HUE_RED || f >= 1.0f || i != 0) {
            return;
        }
        this.w = 2;
    }

    public final void O(StringBuilder sb, String str, ti0 ti0Var) {
        if (ti0Var.f == null) {
            return;
        }
        sb.append("    ");
        sb.append(str);
        sb.append(" : [ '");
        sb.append(ti0Var.f);
        sb.append("'");
        if (ti0Var.h != Integer.MIN_VALUE || ti0Var.g != 0) {
            sb.append(",");
            sb.append(ti0Var.g);
            if (ti0Var.h != Integer.MIN_VALUE) {
                sb.append(",");
                sb.append(ti0Var.h);
                sb.append(",");
            }
        }
        sb.append(" ] ,\n");
    }

    public void O0(float f) {
        this.D0[0] = f;
    }

    public float P() {
        return this.p0;
    }

    public void P0(int i, boolean z) {
        this.Y[i] = z;
    }

    public int Q() {
        return this.A0;
    }

    public void Q0(boolean z) {
        this.K = z;
    }

    public vi0$b R() {
        return this.Z[1];
    }

    public void R0(int i, int i2) {
        this.M = i;
        this.N = i2;
        U0(false);
    }

    public int S() {
        int i = this.O != null ? this.P.g : 0;
        return this.Q != null ? i + this.R.g : i;
    }

    public void S0(int i) {
        this.H[1] = i;
    }

    public int T() {
        return this.s0;
    }

    public void T0(int i) {
        this.H[0] = i;
    }

    public int U() {
        if (this.s0 == 8) {
            return 0;
        }
        return this.b0;
    }

    public void U0(boolean z) {
        this.i = z;
    }

    public int V() {
        vi0 vi0Var = this.a0;
        return (vi0Var == null || !(vi0Var instanceof wi0)) ? this.f0 : ((wi0) vi0Var).S0 + this.f0;
    }

    public void V0(int i) {
        if (i < 0) {
            this.n0 = 0;
        } else {
            this.n0 = i;
        }
    }

    public int W() {
        vi0 vi0Var = this.a0;
        return (vi0Var == null || !(vi0Var instanceof wi0)) ? this.g0 : ((wi0) vi0Var).T0 + this.g0;
    }

    public void W0(int i) {
        if (i < 0) {
            this.m0 = 0;
        } else {
            this.m0 = i;
        }
    }

    public boolean X() {
        return this.J;
    }

    public void X0(int i, int i2) {
        this.f0 = i;
        this.g0 = i2;
    }

    public boolean Y(int i) {
        if (i == 0) {
            return (this.O.f != null ? 1 : 0) + (this.Q.f != null ? 1 : 0) < 2;
        }
        return ((this.P.f != null ? 1 : 0) + (this.R.f != null ? 1 : 0)) + (this.S.f != null ? 1 : 0) < 2;
    }

    public void Y0(vi0 vi0Var) {
        this.a0 = vi0Var;
    }

    public boolean Z() {
        int size = this.X.size();
        for (int i = 0; i < size; i++) {
            if (((ti0) this.X.get(i)).l()) {
                return true;
            }
        }
        return false;
    }

    public void Z0(float f) {
        this.p0 = f;
    }

    public boolean a0() {
        return (this.l == -1 && this.m == -1) ? false : true;
    }

    public void a1(int i) {
        this.A0 = i;
    }

    public boolean b0(int i, int i2) {
        ti0 ti0Var;
        ti0 ti0Var2;
        if (i == 0) {
            ti0 ti0Var3 = this.O.f;
            return ti0Var3 != null && ti0Var3.m() && (ti0Var2 = this.Q.f) != null && ti0Var2.m() && (this.Q.f.d() - this.Q.e()) - (this.O.f.d() + this.O.e()) >= i2;
        }
        ti0 ti0Var4 = this.P.f;
        if (ti0Var4 != null && ti0Var4.m() && (ti0Var = this.R.f) != null && ti0Var.m() && (this.R.f.d() - this.R.e()) - (this.P.f.d() + this.P.e()) >= i2) {
            return true;
        }
        return false;
    }

    public void b1(int i, int i2) {
        this.g0 = i;
        int i3 = i2 - i;
        this.c0 = i3;
        int i4 = this.n0;
        if (i3 < i4) {
            this.c0 = i4;
        }
    }

    public void c0(ti0$b ti0_b, vi0 vi0Var, ti0$b ti0_b2, int i, int i2) {
        m(ti0_b).a(vi0Var.m(ti0_b2), i, i2, true);
    }

    public void c1(vi0$b vi0_b) {
        this.Z[1] = vi0_b;
    }

    public final void d() {
        this.X.add(this.O);
        this.X.add(this.P);
        this.X.add(this.Q);
        this.X.add(this.R);
        this.X.add(this.T);
        this.X.add(this.U);
        this.X.add(this.V);
        this.X.add(this.S);
    }

    public final boolean d0(int i) {
        ti0 ti0Var;
        ti0 ti0Var2;
        int i2 = i * 2;
        ti0[] ti0VarArr = this.W;
        ti0 ti0Var3 = ti0VarArr[i2];
        ti0 ti0Var4 = ti0Var3.f;
        return (ti0Var4 == null || ti0Var4.f == ti0Var3 || (ti0Var2 = (ti0Var = ti0VarArr[i2 + 1]).f) == null || ti0Var2.f != ti0Var) ? false : true;
    }

    public void d1(int i, int i2, int i3, float f) {
        this.x = i;
        this.C = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.D = i3;
        this.E = f;
        if (f <= BitmapDescriptorFactory.HUE_RED || f >= 1.0f || i != 0) {
            return;
        }
        this.x = 2;
    }

    public void e(wi0 wi0Var, al2 al2Var, HashSet hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            bn3.a(wi0Var, al2Var, this);
            hashSet.remove(this);
            g(al2Var, wi0Var.O1(64));
        }
        if (i == 0) {
            HashSet hashSetC = this.O.c();
            if (hashSetC != null) {
                Iterator it = hashSetC.iterator();
                while (it.hasNext()) {
                    ((ti0) it.next()).d.e(wi0Var, al2Var, hashSet, i, true);
                }
            }
            HashSet hashSetC2 = this.Q.c();
            if (hashSetC2 != null) {
                Iterator it2 = hashSetC2.iterator();
                while (it2.hasNext()) {
                    ((ti0) it2.next()).d.e(wi0Var, al2Var, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet hashSetC3 = this.P.c();
        if (hashSetC3 != null) {
            Iterator it3 = hashSetC3.iterator();
            while (it3.hasNext()) {
                ((ti0) it3.next()).d.e(wi0Var, al2Var, hashSet, i, true);
            }
        }
        HashSet hashSetC4 = this.R.c();
        if (hashSetC4 != null) {
            Iterator it4 = hashSetC4.iterator();
            while (it4.hasNext()) {
                ((ti0) it4.next()).d.e(wi0Var, al2Var, hashSet, i, true);
            }
        }
        HashSet hashSetC5 = this.S.c();
        if (hashSetC5 != null) {
            Iterator it5 = hashSetC5.iterator();
            while (it5.hasNext()) {
                ((ti0) it5.next()).d.e(wi0Var, al2Var, hashSet, i, true);
            }
        }
    }

    public boolean e0() {
        return this.r;
    }

    public void e1(float f) {
        this.D0[1] = f;
    }

    public boolean f() {
        return this instanceof cz1;
    }

    public boolean f0(int i) {
        return this.Y[i];
    }

    public void f1(int i) {
        this.s0 = i;
    }

    /* JADX WARN: Code duplicated, block: B:186:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:188:0x02c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:191:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:194:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:198:0x02da  */
    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:201:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:204:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:206:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:207:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:210:0x030c  */
    /* JADX WARN: Code duplicated, block: B:231:0x036b  */
    /* JADX WARN: Code duplicated, block: B:246:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:262:0x044a  */
    /* JADX WARN: Code duplicated, block: B:265:0x045c  */
    /* JADX WARN: Code duplicated, block: B:266:0x045e  */
    /* JADX WARN: Code duplicated, block: B:268:0x0461  */
    /* JADX WARN: Code duplicated, block: B:290:0x049a  */
    /* JADX WARN: Code duplicated, block: B:292:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:294:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:296:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:298:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:299:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:305:0x0538  */
    /* JADX WARN: Code duplicated, block: B:307:0x053f  */
    /* JADX WARN: Code duplicated, block: B:309:0x0548  */
    /* JADX WARN: Code duplicated, block: B:310:0x0555  */
    /* JADX WARN: Code duplicated, block: B:311:0x0558  */
    /* JADX WARN: Code duplicated, block: B:314:0x056e  */
    /* JADX WARN: Multi-variable type inference failed */
    public void g(al2 al2Var, boolean z) {
        boolean z2;
        boolean z3;
        vi0 vi0Var;
        vi0 vi0Var2;
        boolean z4;
        boolean z5;
        int i;
        wj4 wj4Var;
        int i2;
        int i3;
        boolean z6;
        int i4;
        boolean z7;
        vi0$b vi0_b;
        vi0$b vi0_b2;
        boolean z8;
        int i5;
        int i6;
        boolean z9;
        wj4 wj4Var2;
        wj4 wj4Var3;
        wj4 wj4Var4;
        int i7;
        int i8;
        char c;
        int i9;
        int i10;
        al2 al2Var2;
        int i11;
        float f;
        ti0 ti0Var;
        boolean z10;
        f95 f95Var;
        x32 x32Var;
        int i12;
        int i13;
        float f2;
        boolean zG0;
        boolean zI0;
        x32 x32Var2;
        f95 f95Var2;
        al2 al2Var3 = al2Var;
        wj4 wj4VarQ = al2Var3.q(this.O);
        wj4 wj4VarQ2 = al2Var3.q(this.Q);
        wj4 wj4VarQ3 = al2Var3.q(this.P);
        wj4 wj4VarQ4 = al2Var3.q(this.R);
        wj4 wj4VarQ5 = al2Var3.q(this.S);
        vi0 vi0Var3 = this.a0;
        if (vi0Var3 == null) {
            z2 = false;
            z3 = false;
        } else {
            z3 = vi0Var3 != null && vi0Var3.Z[0] == vi0$b.WRAP_CONTENT;
            z2 = vi0Var3 != null && vi0Var3.Z[1] == vi0$b.WRAP_CONTENT;
            int i14 = this.v;
            if (i14 == 1) {
                z2 = false;
            } else if (i14 == 2) {
                z3 = false;
            } else if (i14 == 3) {
                z2 = false;
                z3 = false;
            }
        }
        if (this.s0 == 8 && !this.t0 && !Z()) {
            boolean[] zArr = this.Y;
            if (!zArr[0] && !zArr[1]) {
                return;
            }
        }
        boolean z11 = this.p;
        if (z11 || this.q) {
            if (z11) {
                al2Var3.f(wj4VarQ, this.f0);
                al2Var3.f(wj4VarQ2, this.f0 + this.b0);
                if (z3 && (vi0Var2 = this.a0) != null) {
                    if (this.k) {
                        wi0 wi0Var = (wi0) vi0Var2;
                        wi0Var.v1(this.O);
                        wi0Var.u1(this.Q);
                    } else {
                        al2Var3.h(al2Var3.q(vi0Var2.Q), wj4VarQ2, 0, 5);
                    }
                }
            }
            if (this.q) {
                al2Var3.f(wj4VarQ3, this.g0);
                al2Var3.f(wj4VarQ4, this.g0 + this.c0);
                if (this.S.l()) {
                    al2Var3.f(wj4VarQ5, this.g0 + this.l0);
                }
                if (z2 && (vi0Var = this.a0) != null) {
                    if (this.k) {
                        wi0 wi0Var2 = (wi0) vi0Var;
                        wi0Var2.A1(this.P);
                        wi0Var2.z1(this.R);
                    } else {
                        al2Var3.h(al2Var3.q(vi0Var.R), wj4VarQ4, 0, 5);
                    }
                }
            }
            if (this.p && this.q) {
                this.p = false;
                this.q = false;
                return;
            }
        }
        boolean z12 = al2.r;
        if (z && (x32Var2 = this.e) != null && (f95Var2 = this.f) != null) {
            qx0 qx0Var = x32Var2.h;
            if (qx0Var.j && x32Var2.i.j && f95Var2.h.j && f95Var2.i.j) {
                al2Var3.f(wj4VarQ, qx0Var.g);
                al2Var3.f(wj4VarQ2, this.e.i.g);
                al2Var3.f(wj4VarQ3, this.f.h.g);
                al2Var3.f(wj4VarQ4, this.f.i.g);
                al2Var3.f(wj4VarQ5, this.f.k.g);
                if (this.a0 != null) {
                    if (z3 && this.g[0] && !g0()) {
                        al2Var3.h(al2Var3.q(this.a0.Q), wj4VarQ2, 0, 8);
                    }
                    if (z2 && this.g[1] && !i0()) {
                        al2Var3.h(al2Var3.q(this.a0.R), wj4VarQ4, 0, 8);
                    }
                }
                this.p = false;
                this.q = false;
                return;
            }
        }
        if (this.a0 != null) {
            if (d0(0)) {
                ((wi0) this.a0).r1(this, 0);
                zG0 = true;
            } else {
                zG0 = g0();
            }
            if (d0(1)) {
                ((wi0) this.a0).r1(this, 1);
                zI0 = true;
            } else {
                zI0 = i0();
            }
            if (!zG0 && z3 && this.s0 != 8 && this.O.f == null && this.Q.f == null) {
                al2Var3.h(al2Var3.q(this.a0.Q), wj4VarQ2, 0, 1);
            }
            if (!zI0 && z2 && this.s0 != 8 && this.P.f == null && this.R.f == null && this.S == null) {
                al2Var3.h(al2Var3.q(this.a0.R), wj4VarQ4, 0, 1);
            }
            z4 = zG0;
            z5 = zI0;
        } else {
            z4 = false;
            z5 = false;
        }
        int i15 = this.b0;
        int i16 = this.m0;
        if (i15 >= i16) {
            i16 = i15;
        }
        int i17 = this.c0;
        int i18 = this.n0;
        if (i17 >= i18) {
            i18 = i17;
        }
        vi0$b[] vi0_bArr = this.Z;
        vi0$b vi0_b3 = vi0_bArr[0];
        vi0$b vi0_b4 = vi0$b.MATCH_CONSTRAINT;
        boolean z13 = vi0_b3 != vi0_b4;
        vi0$b vi0_b5 = vi0_bArr[1];
        boolean z14 = vi0_b5 != vi0_b4;
        int i19 = this.e0;
        this.F = i19;
        int i20 = i16;
        float f3 = this.d0;
        this.G = f3;
        int i21 = this.w;
        int i22 = this.x;
        if (f3 > BitmapDescriptorFactory.HUE_RED) {
            i = i18;
            if (this.s0 != 8) {
                i2 = (vi0_b3 == vi0_b4 && i21 == 0) ? 3 : i21;
                int i23 = (vi0_b5 == vi0_b4 && i22 == 0) ? 3 : i22;
                if (vi0_b3 == vi0_b4 && vi0_b5 == vi0_b4) {
                    wj4Var = wj4VarQ2;
                    i13 = 3;
                    if (i2 == 3 && i23 == 3) {
                        k1(z3, z2, z13, z14);
                    }
                    i3 = i23;
                    z6 = true;
                    int[] iArr = this.y;
                    iArr[0] = i2;
                    iArr[1] = i3;
                    this.h = z6;
                    if (z6) {
                        int i24 = this.F;
                        i4 = -1;
                        boolean z15 = i24 != 0 || i24 == -1;
                        if (z6 || !((i12 = this.F) == 1 || i12 == i4)) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        vi0_b = this.Z[0];
                        vi0_b2 = vi0$b.WRAP_CONTENT;
                        if (vi0_b == vi0_b2 || !(this instanceof wi0)) {
                            z8 = false;
                        } else {
                            z8 = true;
                        }
                        if (z8) {
                            i5 = 0;
                        } else {
                            i5 = i20;
                        }
                        boolean z16 = !this.V.n();
                        boolean[] zArr2 = this.Y;
                        boolean z17 = zArr2[0];
                        boolean z18 = zArr2[1];
                        if (this.t != 2 || this.p) {
                            i6 = i2;
                            z9 = z3;
                        } else {
                            if (z && (x32Var = this.e) != null) {
                                qx0 qx0Var2 = x32Var.h;
                                if (qx0Var2.j && x32Var.i.j) {
                                    if (z) {
                                        al2Var3.f(wj4VarQ, qx0Var2.g);
                                        wj4 wj4Var5 = wj4Var;
                                        al2Var3.f(wj4Var5, this.e.i.g);
                                        if (this.a0 != null && z3 && this.g[0] && !g0()) {
                                            al2Var3.h(al2Var3.q(this.a0.Q), wj4Var5, 0, 8);
                                        }
                                        wj4Var = wj4Var5;
                                    }
                                    i6 = i2;
                                    z9 = z3;
                                }
                            }
                            wj4 wj4Var6 = wj4Var;
                            vi0 vi0Var4 = this.a0;
                            wj4 wj4VarQ6 = vi0Var4 != null ? al2Var3.q(vi0Var4.Q) : null;
                            vi0 vi0Var5 = this.a0;
                            wj4 wj4VarQ7 = vi0Var5 != null ? al2Var3.q(vi0Var5.O) : null;
                            boolean z19 = this.g[0];
                            vi0$b[] vi0_bArr2 = this.Z;
                            wj4Var = wj4Var6;
                            vi0$b vi0_b6 = vi0_bArr2[0];
                            ti0 ti0Var2 = this.O;
                            wj4 wj4Var7 = wj4VarQ7;
                            ti0 ti0Var3 = this.Q;
                            z6 = z6;
                            z9 = z3;
                            int i25 = this.f0;
                            int i26 = this.m0;
                            int i27 = this.H[0];
                            float f4 = this.o0;
                            boolean z20 = vi0_bArr2[1] == vi0_b4;
                            wj4VarQ = wj4VarQ;
                            boolean z21 = z2;
                            wj4 wj4Var8 = wj4VarQ6;
                            z2 = z21;
                            i6 = i2;
                            vi0_b2 = vi0_b2;
                            al2Var3 = al2Var;
                            i(al2Var3, true, z9, z2, z19, wj4Var7, wj4Var8, vi0_b6, z8, ti0Var2, ti0Var3, i25, i5, i26, i27, f4, z15, z20, z4, z5, z17, i6, i3, this.z, this.A, this.B, z16);
                        }
                        if (z || (f95Var = this.f) == null) {
                            wj4Var2 = r24;
                            wj4Var3 = r25;
                            wj4Var4 = r26;
                            i7 = 0;
                            i8 = 8;
                            c = 1;
                            i9 = 1;
                        } else {
                            qx0 qx0Var3 = f95Var.h;
                            if (qx0Var3.j && f95Var.i.j) {
                                int i28 = qx0Var3.g;
                                wj4Var2 = wj4VarQ3;
                                al2Var3.f(wj4Var2, i28);
                                wj4Var3 = wj4VarQ4;
                                al2Var3.f(wj4Var3, this.f.i.g);
                                wj4Var4 = wj4VarQ5;
                                al2Var3.f(wj4Var4, this.f.k.g);
                                vi0 vi0Var6 = this.a0;
                                if (vi0Var6 == null || z5 || !z2) {
                                    i7 = 0;
                                    i8 = 8;
                                    c = 1;
                                } else {
                                    c = 1;
                                    if (this.g[1]) {
                                        i7 = 0;
                                        i8 = 8;
                                        al2Var3.h(al2Var3.q(vi0Var6.R), wj4Var3, 0, 8);
                                    } else {
                                        i7 = 0;
                                        i8 = 8;
                                    }
                                }
                                i9 = i7;
                            } else {
                                wj4Var2 = r24;
                                wj4Var3 = r25;
                                wj4Var4 = r26;
                                i7 = 0;
                                i8 = 8;
                                c = 1;
                                i9 = 1;
                            }
                        }
                        if (this.u == 2) {
                            i10 = i7;
                        } else {
                            i10 = i9;
                        }
                        if (i10 == 0 && !this.q) {
                            boolean z22 = (this.Z[c] == vi0_b2 && (this instanceof wi0)) ? c : i7;
                            int i29 = z22 != 0 ? i7 : i;
                            vi0 vi0Var7 = this.a0;
                            wj4 wj4VarQ8 = vi0Var7 != null ? al2Var3.q(vi0Var7.R) : null;
                            vi0 vi0Var8 = this.a0;
                            wj4 wj4VarQ9 = vi0Var8 != null ? al2Var3.q(vi0Var8.P) : null;
                            if (this.l0 <= 0) {
                                z10 = z16;
                                if (this.s0 == i8) {
                                    ti0Var = this.S;
                                    if (ti0Var.f != null) {
                                        al2Var3.e(wj4Var4, wj4Var2, n(), i8);
                                        al2Var3.e(wj4Var4, al2Var3.q(this.S.f), this.S.e(), i8);
                                        if (z2) {
                                            al2Var3.h(wj4VarQ8, al2Var3.q(this.R), i7, 5);
                                        }
                                        z10 = i7;
                                    } else if (this.s0 == i8) {
                                        al2Var3.e(wj4Var4, wj4Var2, ti0Var.e(), i8);
                                        z10 = z16;
                                    } else {
                                        al2Var3.e(wj4Var4, wj4Var2, n(), i8);
                                        z10 = z16;
                                    }
                                }
                            } else {
                                ti0Var = this.S;
                                if (ti0Var.f != null) {
                                    al2Var3.e(wj4Var4, wj4Var2, n(), i8);
                                    al2Var3.e(wj4Var4, al2Var3.q(this.S.f), this.S.e(), i8);
                                    if (z2) {
                                        al2Var3.h(wj4VarQ8, al2Var3.q(this.R), i7, 5);
                                    }
                                    z10 = i7;
                                } else if (this.s0 == i8) {
                                    al2Var3.e(wj4Var4, wj4Var2, ti0Var.e(), i8);
                                    z10 = z16;
                                } else {
                                    al2Var3.e(wj4Var4, wj4Var2, n(), i8);
                                    z10 = z16;
                                }
                            }
                            boolean z23 = this.g[c];
                            vi0$b[] vi0_bArr3 = this.Z;
                            int i30 = i7;
                            i(al2Var, false, z2, z9, z23, wj4VarQ9, wj4VarQ8, vi0_bArr3[c], z22, this.P, this.R, this.g0, i29, this.n0, this.H[c], this.p0, z7, vi0_bArr3[i30] == vi0_b4 ? c : i30, z5, z4, z18, i3, i6, this.C, this.D, this.E, z10);
                        }
                        if (z6) {
                            i11 = this.F;
                            f = this.G;
                            if (i11 == 1) {
                                al2Var.k(wj4Var3, wj4Var2, wj4Var, wj4VarQ, f, 8);
                                al2Var2 = al2Var;
                            } else {
                                al2Var.k(wj4Var, wj4VarQ, wj4Var3, wj4Var2, f, 8);
                                al2Var2 = al2Var;
                            }
                        } else {
                            al2Var2 = al2Var;
                        }
                        if (this.V.n()) {
                            al2Var2.b(this, this.V.i().g(), (float) Math.toRadians(this.I + 90.0f), this.V.e());
                        }
                        this.p = false;
                        this.q = false;
                    }
                    i4 = -1;
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    vi0_b = this.Z[0];
                    vi0_b2 = vi0$b.WRAP_CONTENT;
                    if (vi0_b == vi0_b2) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        i5 = 0;
                    } else {
                        i5 = i20;
                    }
                    boolean z110 = !this.V.n();
                    boolean[] zArr3 = this.Y;
                    boolean z111 = zArr3[0];
                    boolean z112 = zArr3[1];
                    if (this.t != 2) {
                        i6 = i2;
                        z9 = z3;
                    } else {
                        i6 = i2;
                        z9 = z3;
                    }
                    if (z) {
                        wj4Var2 = r24;
                        wj4Var3 = r25;
                        wj4Var4 = r26;
                        i7 = 0;
                        i8 = 8;
                        c = 1;
                        i9 = 1;
                    } else {
                        wj4Var2 = r24;
                        wj4Var3 = r25;
                        wj4Var4 = r26;
                        i7 = 0;
                        i8 = 8;
                        c = 1;
                        i9 = 1;
                    }
                    if (this.u == 2) {
                        i10 = i7;
                    } else {
                        i10 = i9;
                    }
                    if (i10 == 0) {
                    }
                    if (z6) {
                        i11 = this.F;
                        f = this.G;
                        if (i11 == 1) {
                            al2Var.k(wj4Var3, wj4Var2, wj4Var, wj4VarQ, f, 8);
                            al2Var2 = al2Var;
                        } else {
                            al2Var.k(wj4Var, wj4VarQ, wj4Var3, wj4Var2, f, 8);
                            al2Var2 = al2Var;
                        }
                    } else {
                        al2Var2 = al2Var;
                    }
                    if (this.V.n()) {
                        al2Var2.b(this, this.V.i().g(), (float) Math.toRadians(this.I + 90.0f), this.V.e());
                    }
                    this.p = false;
                    this.q = false;
                }
                wj4Var = wj4VarQ2;
                i13 = 3;
                if (vi0_b3 == vi0_b4 && i2 == i13) {
                    this.F = 0;
                    i20 = (int) (i17 * f3);
                    if (vi0_b5 != vi0_b4) {
                        i2 = 4;
                        i3 = i23;
                    } else {
                        i3 = i23;
                        z6 = true;
                    }
                    int[] iArr2 = this.y;
                    iArr2[0] = i2;
                    iArr2[1] = i3;
                    this.h = z6;
                    if (z6) {
                        int i210 = this.F;
                        i4 = -1;
                        if (i210 != 0) {
                        }
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        vi0_b = this.Z[0];
                        vi0_b2 = vi0$b.WRAP_CONTENT;
                        if (vi0_b == vi0_b2) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            i5 = 0;
                        } else {
                            i5 = i20;
                        }
                        boolean z113 = !this.V.n();
                        boolean[] zArr4 = this.Y;
                        boolean z114 = zArr4[0];
                        boolean z115 = zArr4[1];
                        if (this.t != 2) {
                            i6 = i2;
                            z9 = z3;
                        } else {
                            i6 = i2;
                            z9 = z3;
                        }
                        if (z) {
                            wj4Var2 = r24;
                            wj4Var3 = r25;
                            wj4Var4 = r26;
                            i7 = 0;
                            i8 = 8;
                            c = 1;
                            i9 = 1;
                        } else {
                            wj4Var2 = r24;
                            wj4Var3 = r25;
                            wj4Var4 = r26;
                            i7 = 0;
                            i8 = 8;
                            c = 1;
                            i9 = 1;
                        }
                        if (this.u == 2) {
                            i10 = i7;
                        } else {
                            i10 = i9;
                        }
                        if (i10 == 0) {
                        }
                        if (z6) {
                            i11 = this.F;
                            f = this.G;
                            if (i11 == 1) {
                                al2Var.k(wj4Var3, wj4Var2, wj4Var, wj4VarQ, f, 8);
                                al2Var2 = al2Var;
                            } else {
                                al2Var.k(wj4Var, wj4VarQ, wj4Var3, wj4Var2, f, 8);
                                al2Var2 = al2Var;
                            }
                        } else {
                            al2Var2 = al2Var;
                        }
                        if (this.V.n()) {
                            al2Var2.b(this, this.V.i().g(), (float) Math.toRadians(this.I + 90.0f), this.V.e());
                        }
                        this.p = false;
                        this.q = false;
                    }
                    i4 = -1;
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    vi0_b = this.Z[0];
                    vi0_b2 = vi0$b.WRAP_CONTENT;
                    if (vi0_b == vi0_b2) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        i5 = 0;
                    } else {
                        i5 = i20;
                    }
                    boolean z116 = !this.V.n();
                    boolean[] zArr5 = this.Y;
                    boolean z117 = zArr5[0];
                    boolean z118 = zArr5[1];
                    if (this.t != 2) {
                        i6 = i2;
                        z9 = z3;
                    } else {
                        i6 = i2;
                        z9 = z3;
                    }
                    if (z) {
                        wj4Var2 = r24;
                        wj4Var3 = r25;
                        wj4Var4 = r26;
                        i7 = 0;
                        i8 = 8;
                        c = 1;
                        i9 = 1;
                    } else {
                        wj4Var2 = r24;
                        wj4Var3 = r25;
                        wj4Var4 = r26;
                        i7 = 0;
                        i8 = 8;
                        c = 1;
                        i9 = 1;
                    }
                    if (this.u == 2) {
                        i10 = i7;
                    } else {
                        i10 = i9;
                    }
                    if (i10 == 0) {
                    }
                    if (z6) {
                        i11 = this.F;
                        f = this.G;
                        if (i11 == 1) {
                            al2Var.k(wj4Var3, wj4Var2, wj4Var, wj4VarQ, f, 8);
                            al2Var2 = al2Var;
                        } else {
                            al2Var.k(wj4Var, wj4VarQ, wj4Var3, wj4Var2, f, 8);
                            al2Var2 = al2Var;
                        }
                    } else {
                        al2Var2 = al2Var;
                    }
                    if (this.V.n()) {
                        al2Var2.b(this, this.V.i().g(), (float) Math.toRadians(this.I + 90.0f), this.V.e());
                    }
                    this.p = false;
                    this.q = false;
                }
                if (vi0_b5 == vi0_b4 && i23 == i13) {
                    this.F = 1;
                    if (i19 == -1) {
                        f2 = 1.0f / f3;
                        this.G = f2;
                    } else {
                        f2 = f3;
                    }
                    i = (int) (f2 * i15);
                    if (vi0_b3 != vi0_b4) {
                        i3 = 4;
                    }
                    int[] iArr3 = this.y;
                    iArr3[0] = i2;
                    iArr3[1] = i3;
                    this.h = z6;
                    if (z6) {
                        int i211 = this.F;
                        i4 = -1;
                        if (i211 != 0) {
                        }
                        if (z6) {
                            z7 = false;
                        } else {
                            z7 = false;
                        }
                        vi0_b = this.Z[0];
                        vi0_b2 = vi0$b.WRAP_CONTENT;
                        if (vi0_b == vi0_b2) {
                            z8 = false;
                        } else {
                            z8 = false;
                        }
                        if (z8) {
                            i5 = 0;
                        } else {
                            i5 = i20;
                        }
                        boolean z119 = !this.V.n();
                        boolean[] zArr6 = this.Y;
                        boolean z1110 = zArr6[0];
                        boolean z1111 = zArr6[1];
                        if (this.t != 2) {
                            i6 = i2;
                            z9 = z3;
                        } else {
                            i6 = i2;
                            z9 = z3;
                        }
                        if (z) {
                            wj4Var2 = r24;
                            wj4Var3 = r25;
                            wj4Var4 = r26;
                            i7 = 0;
                            i8 = 8;
                            c = 1;
                            i9 = 1;
                        } else {
                            wj4Var2 = r24;
                            wj4Var3 = r25;
                            wj4Var4 = r26;
                            i7 = 0;
                            i8 = 8;
                            c = 1;
                            i9 = 1;
                        }
                        if (this.u == 2) {
                            i10 = i7;
                        } else {
                            i10 = i9;
                        }
                        if (i10 == 0) {
                        }
                        if (z6) {
                            i11 = this.F;
                            f = this.G;
                            if (i11 == 1) {
                                al2Var.k(wj4Var3, wj4Var2, wj4Var, wj4VarQ, f, 8);
                                al2Var2 = al2Var;
                            } else {
                                al2Var.k(wj4Var, wj4VarQ, wj4Var3, wj4Var2, f, 8);
                                al2Var2 = al2Var;
                            }
                        } else {
                            al2Var2 = al2Var;
                        }
                        if (this.V.n()) {
                            al2Var2.b(this, this.V.i().g(), (float) Math.toRadians(this.I + 90.0f), this.V.e());
                        }
                        this.p = false;
                        this.q = false;
                    }
                    i4 = -1;
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    vi0_b = this.Z[0];
                    vi0_b2 = vi0$b.WRAP_CONTENT;
                    if (vi0_b == vi0_b2) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        i5 = 0;
                    } else {
                        i5 = i20;
                    }
                    boolean z1112 = !this.V.n();
                    boolean[] zArr7 = this.Y;
                    boolean z1113 = zArr7[0];
                    boolean z1114 = zArr7[1];
                    if (this.t != 2) {
                        i6 = i2;
                        z9 = z3;
                    } else {
                        i6 = i2;
                        z9 = z3;
                    }
                    if (z) {
                        wj4Var2 = r24;
                        wj4Var3 = r25;
                        wj4Var4 = r26;
                        i7 = 0;
                        i8 = 8;
                        c = 1;
                        i9 = 1;
                    } else {
                        wj4Var2 = r24;
                        wj4Var3 = r25;
                        wj4Var4 = r26;
                        i7 = 0;
                        i8 = 8;
                        c = 1;
                        i9 = 1;
                    }
                    if (this.u == 2) {
                        i10 = i7;
                    } else {
                        i10 = i9;
                    }
                    if (i10 == 0) {
                    }
                    if (z6) {
                        i11 = this.F;
                        f = this.G;
                        if (i11 == 1) {
                            al2Var.k(wj4Var3, wj4Var2, wj4Var, wj4VarQ, f, 8);
                            al2Var2 = al2Var;
                        } else {
                            al2Var.k(wj4Var, wj4VarQ, wj4Var3, wj4Var2, f, 8);
                            al2Var2 = al2Var;
                        }
                    } else {
                        al2Var2 = al2Var;
                    }
                    if (this.V.n()) {
                        al2Var2.b(this, this.V.i().g(), (float) Math.toRadians(this.I + 90.0f), this.V.e());
                    }
                    this.p = false;
                    this.q = false;
                }
                i3 = i23;
                z6 = true;
                int[] iArr4 = this.y;
                iArr4[0] = i2;
                iArr4[1] = i3;
                this.h = z6;
                if (z6) {
                    int i212 = this.F;
                    i4 = -1;
                    if (i212 != 0) {
                    }
                    if (z6) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    vi0_b = this.Z[0];
                    vi0_b2 = vi0$b.WRAP_CONTENT;
                    if (vi0_b == vi0_b2) {
                        z8 = false;
                    } else {
                        z8 = false;
                    }
                    if (z8) {
                        i5 = 0;
                    } else {
                        i5 = i20;
                    }
                    boolean z1115 = !this.V.n();
                    boolean[] zArr8 = this.Y;
                    boolean z1116 = zArr8[0];
                    boolean z1117 = zArr8[1];
                    if (this.t != 2) {
                        i6 = i2;
                        z9 = z3;
                    } else {
                        i6 = i2;
                        z9 = z3;
                    }
                    if (z) {
                        wj4Var2 = r24;
                        wj4Var3 = r25;
                        wj4Var4 = r26;
                        i7 = 0;
                        i8 = 8;
                        c = 1;
                        i9 = 1;
                    } else {
                        wj4Var2 = r24;
                        wj4Var3 = r25;
                        wj4Var4 = r26;
                        i7 = 0;
                        i8 = 8;
                        c = 1;
                        i9 = 1;
                    }
                    if (this.u == 2) {
                        i10 = i7;
                    } else {
                        i10 = i9;
                    }
                    if (i10 == 0) {
                    }
                    if (z6) {
                        i11 = this.F;
                        f = this.G;
                        if (i11 == 1) {
                            al2Var.k(wj4Var3, wj4Var2, wj4Var, wj4VarQ, f, 8);
                            al2Var2 = al2Var;
                        } else {
                            al2Var.k(wj4Var, wj4VarQ, wj4Var3, wj4Var2, f, 8);
                            al2Var2 = al2Var;
                        }
                    } else {
                        al2Var2 = al2Var;
                    }
                    if (this.V.n()) {
                        al2Var2.b(this, this.V.i().g(), (float) Math.toRadians(this.I + 90.0f), this.V.e());
                    }
                    this.p = false;
                    this.q = false;
                }
                i4 = -1;
                if (z6) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                vi0_b = this.Z[0];
                vi0_b2 = vi0$b.WRAP_CONTENT;
                if (vi0_b == vi0_b2) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (z8) {
                    i5 = 0;
                } else {
                    i5 = i20;
                }
                boolean z1118 = !this.V.n();
                boolean[] zArr9 = this.Y;
                boolean z1119 = zArr9[0];
                boolean z11110 = zArr9[1];
                if (this.t != 2) {
                    i6 = i2;
                    z9 = z3;
                } else {
                    i6 = i2;
                    z9 = z3;
                }
                if (z) {
                    wj4Var2 = r24;
                    wj4Var3 = r25;
                    wj4Var4 = r26;
                    i7 = 0;
                    i8 = 8;
                    c = 1;
                    i9 = 1;
                } else {
                    wj4Var2 = r24;
                    wj4Var3 = r25;
                    wj4Var4 = r26;
                    i7 = 0;
                    i8 = 8;
                    c = 1;
                    i9 = 1;
                }
                if (this.u == 2) {
                    i10 = i7;
                } else {
                    i10 = i9;
                }
                if (i10 == 0) {
                }
                if (z6) {
                    i11 = this.F;
                    f = this.G;
                    if (i11 == 1) {
                        al2Var.k(wj4Var3, wj4Var2, wj4Var, wj4VarQ, f, 8);
                        al2Var2 = al2Var;
                    } else {
                        al2Var.k(wj4Var, wj4VarQ, wj4Var3, wj4Var2, f, 8);
                        al2Var2 = al2Var;
                    }
                } else {
                    al2Var2 = al2Var;
                }
                if (this.V.n()) {
                    al2Var2.b(this, this.V.i().g(), (float) Math.toRadians(this.I + 90.0f), this.V.e());
                }
                this.p = false;
                this.q = false;
            }
            z6 = false;
            int[] iArr5 = this.y;
            iArr5[0] = i2;
            iArr5[1] = i3;
            this.h = z6;
            if (z6) {
                int i213 = this.F;
                i4 = -1;
                if (i213 != 0) {
                }
                if (z6) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                vi0_b = this.Z[0];
                vi0_b2 = vi0$b.WRAP_CONTENT;
                if (vi0_b == vi0_b2) {
                    z8 = false;
                } else {
                    z8 = false;
                }
                if (z8) {
                    i5 = 0;
                } else {
                    i5 = i20;
                }
                boolean z11111 = !this.V.n();
                boolean[] zArr10 = this.Y;
                boolean z11112 = zArr10[0];
                boolean z11113 = zArr10[1];
                if (this.t != 2) {
                    i6 = i2;
                    z9 = z3;
                } else {
                    i6 = i2;
                    z9 = z3;
                }
                if (z) {
                    wj4Var2 = r24;
                    wj4Var3 = r25;
                    wj4Var4 = r26;
                    i7 = 0;
                    i8 = 8;
                    c = 1;
                    i9 = 1;
                } else {
                    wj4Var2 = r24;
                    wj4Var3 = r25;
                    wj4Var4 = r26;
                    i7 = 0;
                    i8 = 8;
                    c = 1;
                    i9 = 1;
                }
                if (this.u == 2) {
                    i10 = i7;
                } else {
                    i10 = i9;
                }
                if (i10 == 0) {
                }
                if (z6) {
                    i11 = this.F;
                    f = this.G;
                    if (i11 == 1) {
                        al2Var.k(wj4Var3, wj4Var2, wj4Var, wj4VarQ, f, 8);
                        al2Var2 = al2Var;
                    } else {
                        al2Var.k(wj4Var, wj4VarQ, wj4Var3, wj4Var2, f, 8);
                        al2Var2 = al2Var;
                    }
                } else {
                    al2Var2 = al2Var;
                }
                if (this.V.n()) {
                    al2Var2.b(this, this.V.i().g(), (float) Math.toRadians(this.I + 90.0f), this.V.e());
                }
                this.p = false;
                this.q = false;
            }
            i4 = -1;
            if (z6) {
                z7 = false;
            } else {
                z7 = false;
            }
            vi0_b = this.Z[0];
            vi0_b2 = vi0$b.WRAP_CONTENT;
            if (vi0_b == vi0_b2) {
                z8 = false;
            } else {
                z8 = false;
            }
            if (z8) {
                i5 = 0;
            } else {
                i5 = i20;
            }
            boolean z11114 = !this.V.n();
            boolean[] zArr11 = this.Y;
            boolean z11115 = zArr11[0];
            boolean z11116 = zArr11[1];
            if (this.t != 2) {
                i6 = i2;
                z9 = z3;
            } else {
                i6 = i2;
                z9 = z3;
            }
            if (z) {
                wj4Var2 = r24;
                wj4Var3 = r25;
                wj4Var4 = r26;
                i7 = 0;
                i8 = 8;
                c = 1;
                i9 = 1;
            } else {
                wj4Var2 = r24;
                wj4Var3 = r25;
                wj4Var4 = r26;
                i7 = 0;
                i8 = 8;
                c = 1;
                i9 = 1;
            }
            if (this.u == 2) {
                i10 = i7;
            } else {
                i10 = i9;
            }
            if (i10 == 0) {
            }
            if (z6) {
                i11 = this.F;
                f = this.G;
                if (i11 == 1) {
                    al2Var.k(wj4Var3, wj4Var2, wj4Var, wj4VarQ, f, 8);
                    al2Var2 = al2Var;
                } else {
                    al2Var.k(wj4Var, wj4VarQ, wj4Var3, wj4Var2, f, 8);
                    al2Var2 = al2Var;
                }
            } else {
                al2Var2 = al2Var;
            }
            if (this.V.n()) {
                al2Var2.b(this, this.V.i().g(), (float) Math.toRadians(this.I + 90.0f), this.V.e());
            }
            this.p = false;
            this.q = false;
        }
        i = i18;
        wj4Var = wj4VarQ2;
        i2 = i21;
        i3 = i22;
        z6 = false;
        int[] iArr6 = this.y;
        iArr6[0] = i2;
        iArr6[1] = i3;
        this.h = z6;
        if (z6) {
            int i214 = this.F;
            i4 = -1;
            if (i214 != 0) {
            }
            if (z6) {
                z7 = false;
            } else {
                z7 = false;
            }
            vi0_b = this.Z[0];
            vi0_b2 = vi0$b.WRAP_CONTENT;
            if (vi0_b == vi0_b2) {
                z8 = false;
            } else {
                z8 = false;
            }
            if (z8) {
                i5 = 0;
            } else {
                i5 = i20;
            }
            boolean z11117 = !this.V.n();
            boolean[] zArr12 = this.Y;
            boolean z11118 = zArr12[0];
            boolean z11119 = zArr12[1];
            if (this.t != 2) {
                i6 = i2;
                z9 = z3;
            } else {
                i6 = i2;
                z9 = z3;
            }
            if (z) {
                wj4Var2 = r24;
                wj4Var3 = r25;
                wj4Var4 = r26;
                i7 = 0;
                i8 = 8;
                c = 1;
                i9 = 1;
            } else {
                wj4Var2 = r24;
                wj4Var3 = r25;
                wj4Var4 = r26;
                i7 = 0;
                i8 = 8;
                c = 1;
                i9 = 1;
            }
            if (this.u == 2) {
                i10 = i7;
            } else {
                i10 = i9;
            }
            if (i10 == 0) {
            }
            if (z6) {
                i11 = this.F;
                f = this.G;
                if (i11 == 1) {
                    al2Var.k(wj4Var3, wj4Var2, wj4Var, wj4VarQ, f, 8);
                    al2Var2 = al2Var;
                } else {
                    al2Var.k(wj4Var, wj4VarQ, wj4Var3, wj4Var2, f, 8);
                    al2Var2 = al2Var;
                }
            } else {
                al2Var2 = al2Var;
            }
            if (this.V.n()) {
                al2Var2.b(this, this.V.i().g(), (float) Math.toRadians(this.I + 90.0f), this.V.e());
            }
            this.p = false;
            this.q = false;
        }
        i4 = -1;
        if (z6) {
            z7 = false;
        } else {
            z7 = false;
        }
        vi0_b = this.Z[0];
        vi0_b2 = vi0$b.WRAP_CONTENT;
        if (vi0_b == vi0_b2) {
            z8 = false;
        } else {
            z8 = false;
        }
        if (z8) {
            i5 = 0;
        } else {
            i5 = i20;
        }
        boolean z111110 = !this.V.n();
        boolean[] zArr13 = this.Y;
        boolean z111111 = zArr13[0];
        boolean z111112 = zArr13[1];
        if (this.t != 2) {
            i6 = i2;
            z9 = z3;
        } else {
            i6 = i2;
            z9 = z3;
        }
        if (z) {
            wj4Var2 = r24;
            wj4Var3 = r25;
            wj4Var4 = r26;
            i7 = 0;
            i8 = 8;
            c = 1;
            i9 = 1;
        } else {
            wj4Var2 = r24;
            wj4Var3 = r25;
            wj4Var4 = r26;
            i7 = 0;
            i8 = 8;
            c = 1;
            i9 = 1;
        }
        if (this.u == 2) {
            i10 = i7;
        } else {
            i10 = i9;
        }
        if (i10 == 0) {
        }
        if (z6) {
            i11 = this.F;
            f = this.G;
            if (i11 == 1) {
                al2Var.k(wj4Var3, wj4Var2, wj4Var, wj4VarQ, f, 8);
                al2Var2 = al2Var;
            } else {
                al2Var.k(wj4Var, wj4VarQ, wj4Var3, wj4Var2, f, 8);
                al2Var2 = al2Var;
            }
        } else {
            al2Var2 = al2Var;
        }
        if (this.V.n()) {
            al2Var2.b(this, this.V.i().g(), (float) Math.toRadians(this.I + 90.0f), this.V.e());
        }
        this.p = false;
        this.q = false;
    }

    public boolean g0() {
        ti0 ti0Var = this.O;
        ti0 ti0Var2 = ti0Var.f;
        if (ti0Var2 != null && ti0Var2.f == ti0Var) {
            return true;
        }
        ti0 ti0Var3 = this.Q;
        ti0 ti0Var4 = ti0Var3.f;
        return ti0Var4 != null && ti0Var4.f == ti0Var3;
    }

    public void g1(int i) {
        this.b0 = i;
        int i2 = this.m0;
        if (i < i2) {
            this.b0 = i2;
        }
    }

    public boolean h() {
        return this.s0 != 8;
    }

    public boolean h0() {
        return this.K;
    }

    public void h1(int i) {
        if (i < 0 || i > 3) {
            return;
        }
        this.v = i;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0184  */
    /* JADX WARN: Code duplicated, block: B:108:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:111:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ce A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:116:0x01db A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x01e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x01e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:129:0x01fc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:143:0x022a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:144:0x022c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:324:0x051f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:32:0x0084  */
    /* JADX WARN: Code duplicated, block: B:345:0x054e  */
    /* JADX WARN: Code duplicated, block: B:347:0x0557 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:35:0x008e  */
    /* JADX WARN: Code duplicated, block: B:366:0x058e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0092  */
    /* JADX WARN: Code duplicated, block: B:373:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0096  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00a8 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:70:0x0108  */
    /* JADX WARN: Code duplicated, block: B:71:0x010a  */
    /* JADX WARN: Code duplicated, block: B:73:0x010d  */
    /* JADX WARN: Code duplicated, block: B:74:0x010f  */
    /* JADX WARN: Code duplicated, block: B:81:0x011a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0124  */
    /* JADX WARN: Code duplicated, block: B:87:0x0129  */
    /* JADX WARN: Code duplicated, block: B:90:0x0132 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0134  */
    /* JADX WARN: Code duplicated, block: B:92:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x013a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0142  */
    /* JADX WARN: Code duplicated, block: B:96:0x0156  */
    /* JADX WARN: Code duplicated, block: B:98:0x0159  */
    public final void i(al2 al2Var, boolean z, boolean z2, boolean z3, boolean z4, wj4 wj4Var, wj4 wj4Var2, vi0$b vi0_b, boolean z5, ti0 ti0Var, ti0 ti0Var2, int i, int i2, int i3, int i4, float f, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i5, int i6, int i7, int i8, float f2, boolean z11) {
        int i9;
        boolean z12;
        int i10;
        int i11;
        int i12;
        int iMin;
        int i13;
        int i14;
        int i15;
        boolean z13;
        ti0$b ti0_bJ;
        ti0$b ti0_b;
        wj4 wj4VarQ;
        wj4 wj4VarQ2;
        int i16;
        char c;
        char c2;
        ti0 ti0Var3;
        boolean z14;
        wj4 wj4Var3;
        boolean z15;
        boolean z16;
        int i17;
        int i18;
        boolean z17;
        boolean z18;
        wj4 wj4Var4;
        vi0 vi0Var;
        int i19;
        boolean z19;
        int iMin2;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        vi0 vi0Var2;
        int i27;
        vi0 vi0Var3;
        al2Var = al2Var;
        int i28 = i8;
        wj4 wj4VarQ3 = al2Var.q(ti0Var);
        wj4 wj4VarQ4 = al2Var.q(ti0Var2);
        wj4 wj4VarQ5 = al2Var.q(ti0Var.i());
        wj4 wj4VarQ6 = al2Var.q(ti0Var2.i());
        al2.w();
        boolean zN = ti0Var.n();
        boolean zN2 = ti0Var2.n();
        boolean zN3 = this.V.n();
        int i29 = zN2 ? (zN ? 1 : 0) + 1 : zN ? 1 : 0;
        if (zN3) {
            i29++;
        }
        int i30 = z6 ? 3 : i5;
        int i31 = vi0$a.b[vi0_b.ordinal()];
        if (i31 != 1 && i31 != 2 && i31 != 3 && i31 == 4) {
            i9 = i30;
            z12 = i9 != 4;
            i10 = this.l;
            if (i10 != -1 && z) {
                this.l = -1;
                i2 = i10;
                z12 = false;
            }
            i11 = this.m;
            if (i11 != -1 || z) {
                i11 = i2;
            } else {
                this.m = -1;
                z12 = false;
            }
            i12 = i11;
            if (this.s0 == 8) {
                iMin = 0;
                z12 = false;
            } else {
                iMin = i12;
            }
            if (!z11) {
                if (zN && !zN2 && !zN3) {
                    al2Var.f(wj4VarQ3, i);
                } else if (zN && !zN2) {
                    i13 = 8;
                    al2Var.e(wj4VarQ3, wj4VarQ5, ti0Var.e(), 8);
                }
                i13 = 8;
            } else {
                i13 = 8;
            }
            if (!z12) {
                if (i29 == 2 && !z6 && (i9 == 1 || i9 == 0)) {
                    int iMax = Math.max(i7, iMin);
                    if (i28 > 0) {
                        iMax = Math.min(i28, iMax);
                    }
                    al2Var.e(wj4VarQ4, wj4VarQ3, iMax, 8);
                    z13 = false;
                } else {
                    if (i7 == -2) {
                        i14 = iMin;
                    } else {
                        i14 = i7;
                    }
                    if (i28 == -2) {
                        i15 = iMin;
                    } else {
                        i15 = i28;
                    }
                    if (iMin > 0 && i9 != 1) {
                        iMin = 0;
                    }
                    if (i14 > 0) {
                        al2Var.h(wj4VarQ4, wj4VarQ3, i14, 8);
                        iMin = Math.max(iMin, i14);
                    }
                    if (i15 > 0) {
                        if (z2 || i9 != 1) {
                            al2Var.j(wj4VarQ4, wj4VarQ3, i15, 8);
                        }
                        iMin = Math.min(iMin, i15);
                    }
                    if (i9 == 1) {
                        if (z2) {
                            al2Var.e(wj4VarQ4, wj4VarQ3, iMin, 8);
                        } else if (z8) {
                            al2Var.e(wj4VarQ4, wj4VarQ3, iMin, 5);
                            al2Var.j(wj4VarQ4, wj4VarQ3, iMin, 8);
                        } else {
                            al2Var.e(wj4VarQ4, wj4VarQ3, iMin, 5);
                            al2Var.j(wj4VarQ4, wj4VarQ3, iMin, 8);
                        }
                        wj4VarQ4 = wj4VarQ4;
                        z13 = z12;
                        wj4VarQ6 = wj4VarQ6;
                        z4 = z4;
                        i14 = i14;
                        i28 = i15;
                        i29 = i29 == true ? 1 : 0;
                    } else {
                        if (i9 == 2) {
                            ti0_bJ = ti0Var.j();
                            ti0_b = ti0$b.TOP;
                            if (ti0_bJ != ti0_b || ti0Var.j() == ti0$b.BOTTOM) {
                                wj4VarQ = al2Var.q(this.a0.m(ti0_b));
                                wj4VarQ2 = al2Var.q(this.a0.m(ti0$b.BOTTOM));
                            } else {
                                wj4VarQ = al2Var.q(this.a0.m(ti0$b.LEFT));
                                wj4VarQ2 = al2Var.q(this.a0.m(ti0$b.RIGHT));
                            }
                            wj4 wj4Var5 = wj4VarQ2;
                            wj4VarQ4 = wj4VarQ4;
                            al2Var.d(al2Var.r().k(wj4VarQ4, wj4VarQ3, wj4Var5, wj4VarQ, f2));
                            if (z2) {
                                z12 = false;
                            }
                            z13 = z12;
                            z4 = z4;
                        } else {
                            wj4VarQ4 = wj4VarQ4;
                            z13 = z12;
                            z4 = true;
                        }
                        i28 = i15;
                    }
                }
                if (z11) {
                    i16 = 8;
                    c = 1;
                    c2 = 2;
                } else {
                    if (z8) {
                        if (zN && !zN2 && !zN3) {
                            i21 = 5;
                            z19 = z2;
                            i27 = i21;
                        } else if (zN || zN2) {
                            if (zN && zN2) {
                                al2Var.e(wj4VarQ4, wj4VarQ6, -ti0Var2.e(), 8);
                                if (z2) {
                                    if (this.j && wj4VarQ3.g && (vi0Var2 = this.a0) != null) {
                                        wi0 wi0Var = (wi0) vi0Var2;
                                        if (z) {
                                            wi0Var.v1(ti0Var);
                                        } else {
                                            wi0Var.A1(ti0Var);
                                        }
                                    } else {
                                        i21 = 5;
                                        al2Var.h(wj4VarQ3, wj4Var, 0, 5);
                                    }
                                }
                                z19 = z2;
                                i27 = i21;
                            } else {
                                if (!zN && zN2) {
                                    vi0 vi0Var4 = ti0Var.f.d;
                                    vi0 vi0Var5 = ti0Var2.f.d;
                                    vi0 vi0VarI = I();
                                    int i32 = 6;
                                    if (!z13) {
                                        z14 = true;
                                        if (wj4VarQ5.g && wj4VarQ6.g) {
                                            wj4 wj4Var6 = wj4VarQ6;
                                            al2Var.c(wj4VarQ3, wj4VarQ5, ti0Var.e(), f, wj4Var6, wj4VarQ4, ti0Var2.e(), 8);
                                            if (z2 && z4) {
                                                int iE = ti0Var2.f != null ? ti0Var2.e() : 0;
                                                if (wj4Var6 != wj4Var2) {
                                                    al2Var.h(wj4Var2, wj4VarQ4, iE, 5);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        wj4 wj4Var7 = wj4VarQ6;
                                        wj4VarQ3 = wj4VarQ3;
                                        wj4Var3 = wj4Var7;
                                        al2Var = al2Var;
                                        wj4VarQ5 = wj4VarQ5;
                                        z15 = true;
                                        z16 = true;
                                        i32 = 6;
                                        i17 = 5;
                                        i18 = 4;
                                        z17 = false;
                                    } else if (i9 == 0) {
                                        if (i28 != 0 || i14 != 0) {
                                            i25 = 5;
                                            i26 = 5;
                                            z16 = true;
                                            z17 = false;
                                            z15 = true;
                                        } else if (wj4VarQ5.g && wj4VarQ6.g) {
                                            al2Var.e(wj4VarQ3, wj4VarQ5, ti0Var.e(), 8);
                                            al2Var.e(wj4VarQ4, wj4VarQ6, -ti0Var2.e(), 8);
                                            return;
                                        } else {
                                            i25 = 8;
                                            i26 = 8;
                                            z16 = false;
                                            z17 = true;
                                            z15 = false;
                                        }
                                        if ((vi0Var4 instanceof kn) || (vi0Var5 instanceof kn)) {
                                            wj4Var3 = wj4VarQ6;
                                            z14 = true;
                                            i18 = 4;
                                        } else {
                                            wj4Var3 = wj4VarQ6;
                                            i18 = i26;
                                            z14 = true;
                                        }
                                        i17 = i25;
                                        wj4VarQ5 = wj4VarQ5;
                                        i32 = 6;
                                    } else {
                                        if (i9 == 2) {
                                            if ((vi0Var4 instanceof kn) || (vi0Var5 instanceof kn)) {
                                                wj4Var3 = wj4VarQ6;
                                                z14 = true;
                                                i18 = 4;
                                            } else {
                                                wj4Var3 = wj4VarQ6;
                                                z14 = true;
                                                i18 = 5;
                                            }
                                            i17 = 5;
                                        } else if (i9 == 1) {
                                            wj4 wj4Var8 = wj4VarQ6;
                                            wj4VarQ3 = wj4VarQ3;
                                            wj4Var3 = wj4Var8;
                                            wj4VarQ5 = wj4VarQ5;
                                            i32 = 6;
                                            z14 = true;
                                            i18 = 4;
                                            i17 = 8;
                                        } else if (i9 != 3) {
                                            z14 = true;
                                            wj4 wj4Var9 = wj4VarQ6;
                                            wj4VarQ3 = wj4VarQ3;
                                            wj4Var3 = wj4Var9;
                                            al2Var = al2Var;
                                            wj4VarQ5 = wj4VarQ5;
                                            i32 = 6;
                                            i18 = 4;
                                            i17 = 5;
                                            z15 = false;
                                            z16 = false;
                                            z17 = false;
                                        } else if (this.F == -1) {
                                            if (z9) {
                                                wj4 wj4Var10 = wj4VarQ6;
                                                wj4VarQ3 = wj4VarQ3;
                                                wj4Var3 = wj4Var10;
                                                al2Var = al2Var;
                                                wj4VarQ5 = wj4VarQ5;
                                                z14 = true;
                                                i32 = z2 ? 5 : 4;
                                            } else {
                                                wj4 wj4Var11 = wj4VarQ6;
                                                wj4VarQ3 = wj4VarQ3;
                                                wj4Var3 = wj4Var11;
                                                al2Var = al2Var;
                                                wj4VarQ5 = wj4VarQ5;
                                                z14 = true;
                                                i32 = 8;
                                            }
                                            i18 = 5;
                                            i17 = 8;
                                            z15 = true;
                                            z16 = true;
                                            z17 = true;
                                        } else {
                                            if (z6) {
                                                if (i6 != 2) {
                                                    z14 = true;
                                                    if (i6 != 1) {
                                                        i23 = 8;
                                                        i24 = 5;
                                                    }
                                                    wj4Var3 = wj4VarQ6;
                                                    i17 = i23;
                                                    i18 = i24;
                                                    z15 = z14;
                                                    z16 = z15;
                                                    z17 = z16;
                                                } else {
                                                    z14 = true;
                                                }
                                                i23 = 5;
                                                i24 = 4;
                                                wj4Var3 = wj4VarQ6;
                                                i17 = i23;
                                                i18 = i24;
                                                z15 = z14;
                                                z16 = z15;
                                                z17 = z16;
                                            } else {
                                                z14 = true;
                                                if (i28 > 0) {
                                                    wj4Var3 = wj4VarQ6;
                                                    z15 = true;
                                                    z16 = true;
                                                    z17 = true;
                                                    i18 = 5;
                                                } else if (i28 != 0 || i14 != 0) {
                                                    wj4Var3 = wj4VarQ6;
                                                    z15 = true;
                                                    z16 = true;
                                                    z17 = true;
                                                    i18 = 4;
                                                } else if (z9) {
                                                    wj4Var3 = wj4VarQ6;
                                                    i17 = (vi0Var4 == vi0VarI || vi0Var5 == vi0VarI) ? 5 : 4;
                                                    z15 = true;
                                                    z16 = true;
                                                    z17 = true;
                                                    i18 = 4;
                                                } else {
                                                    wj4Var3 = wj4VarQ6;
                                                    z15 = true;
                                                    z16 = true;
                                                    z17 = true;
                                                    i18 = 8;
                                                }
                                                i17 = 5;
                                            }
                                            al2Var = al2Var;
                                        }
                                        z15 = true;
                                        z16 = true;
                                        z17 = false;
                                    }
                                    if (z15 && wj4VarQ5 == wj4Var3 && vi0Var4 != vi0VarI) {
                                        z15 = false;
                                        z18 = false;
                                    } else {
                                        z18 = z14;
                                    }
                                    if (z16) {
                                        if (z13 || z7 || z9 || wj4VarQ5 != wj4Var || wj4Var3 != wj4Var2) {
                                            i22 = i32;
                                            z19 = z2;
                                        } else {
                                            i22 = 8;
                                            z19 = false;
                                            i17 = 8;
                                            z18 = false;
                                        }
                                        wj4 wj4Var12 = wj4VarQ3;
                                        vi0Var = vi0VarI;
                                        i19 = 8;
                                        wj4 wj4Var13 = wj4VarQ4;
                                        al2Var.c(wj4Var12, wj4VarQ5, ti0Var.e(), f, wj4Var3, wj4Var13, ti0Var2.e(), i22);
                                        wj4 wj4Var14 = wj4Var3;
                                        wj4Var4 = wj4Var12;
                                        wj4VarQ6 = wj4Var14;
                                        wj4VarQ4 = wj4Var13;
                                    } else {
                                        wj4VarQ6 = wj4Var3;
                                        wj4Var4 = wj4VarQ3;
                                        vi0Var = vi0VarI;
                                        z14 = z14;
                                        i19 = 8;
                                        z19 = z2;
                                    }
                                    if (this.s0 == i19 && !ti0Var2.l()) {
                                        return;
                                    }
                                    if (z15) {
                                        int i33 = (!z19 || wj4VarQ5 == wj4VarQ6 || z13 || !((vi0Var4 instanceof kn) || (vi0Var5 instanceof kn))) ? i17 : 6;
                                        al2Var.h(wj4Var4, wj4VarQ5, ti0Var.e(), i33);
                                        al2Var.j(wj4VarQ4, wj4VarQ6, -ti0Var2.e(), i33);
                                        i17 = i33;
                                    }
                                    if (!z19 || !z10 || (vi0Var4 instanceof kn) || (vi0Var5 instanceof kn) || vi0Var5 == vi0Var) {
                                        iMin2 = i18;
                                        i20 = i17;
                                        z14 = z18;
                                    } else {
                                        iMin2 = 6;
                                        i20 = 6;
                                    }
                                    if (z14) {
                                        if (z17 && (!z9 || z3)) {
                                            if (vi0Var4 != vi0Var && vi0Var5 != vi0Var) {
                                                i32 = iMin2;
                                            }
                                            if ((vi0Var4 instanceof cz1) || (vi0Var5 instanceof cz1)) {
                                                i32 = 5;
                                            }
                                            if ((vi0Var4 instanceof kn) || (vi0Var5 instanceof kn)) {
                                                i32 = 5;
                                            }
                                            iMin2 = Math.max(z9 ? 5 : i32, iMin2);
                                        }
                                        if (z19) {
                                            iMin2 = Math.min(i20, iMin2);
                                            if (z6 && !z9 && (vi0Var4 == vi0Var || vi0Var5 == vi0Var)) {
                                                iMin2 = 4;
                                            }
                                        }
                                        al2Var.e(wj4Var4, wj4VarQ5, ti0Var.e(), iMin2);
                                        al2Var.e(wj4VarQ4, wj4VarQ6, -ti0Var2.e(), iMin2);
                                    }
                                    if (z19) {
                                        int iE2 = wj4Var == wj4VarQ5 ? ti0Var.e() : 0;
                                        if (wj4VarQ5 != wj4Var) {
                                            al2Var.h(wj4Var4, wj4Var, iE2, 5);
                                        }
                                    }
                                    if (!z19 || !z13 || i3 != 0 || i14 != 0) {
                                        i21 = 5;
                                    } else if (z13 && i9 == 3) {
                                        al2Var.h(wj4VarQ4, wj4Var4, 0, i19);
                                        i21 = 5;
                                    } else {
                                        i21 = 5;
                                        al2Var.h(wj4VarQ4, wj4Var4, 0, 5);
                                    }
                                }
                                i27 = i21;
                            }
                            i21 = 5;
                            z19 = z2;
                            i27 = i21;
                        } else {
                            i27 = (z2 && (ti0Var.f.d instanceof kn)) ? 8 : 5;
                            z19 = z2;
                            wj4VarQ6 = wj4VarQ6;
                        }
                        if (z19 || !z4) {
                            return;
                        }
                        int iE3 = ti0Var2.f != null ? ti0Var2.e() : 0;
                        if (wj4VarQ6 != wj4Var2) {
                            if (!this.j || !wj4VarQ4.g || (vi0Var3 = this.a0) == null) {
                                al2Var.h(wj4Var2, wj4VarQ4, iE3, i27);
                                return;
                            }
                            wi0 wi0Var2 = (wi0) vi0Var3;
                            if (z) {
                                wi0Var2.u1(ti0Var2);
                                return;
                            } else {
                                wi0Var2.z1(ti0Var2);
                                return;
                            }
                        }
                        return;
                    }
                    c2 = 2;
                    i16 = 8;
                    c = 1;
                }
                if (i29 >= c2 && z2 && z4) {
                    al2Var.h(wj4VarQ3, wj4Var, 0, i16);
                    char c3 = (z || this.S.f == null) ? c : (char) 0;
                    if (!z && (ti0Var3 = this.S.f) != null) {
                        vi0 vi0Var6 = ti0Var3.d;
                        if (vi0Var6.d0 != BitmapDescriptorFactory.HUE_RED) {
                            vi0$b[] vi0_bArr = vi0Var6.Z;
                            vi0$b vi0_b2 = vi0_bArr[0];
                            vi0$b vi0_b3 = vi0$b.MATCH_CONSTRAINT;
                            if (vi0_b2 == vi0_b3 && vi0_bArr[c] == vi0_b3) {
                                c3 = c;
                            } else {
                                c3 = 0;
                            }
                        } else {
                            c3 = 0;
                        }
                    }
                    if (c3 != 0) {
                        al2Var.h(wj4Var2, wj4VarQ4, 0, i16);
                        return;
                    }
                    return;
                }
                return;
            }
            if (z5) {
                al2Var.e(wj4VarQ4, wj4VarQ3, 0, 3);
                if (i3 > 0) {
                    al2Var.h(wj4VarQ4, wj4VarQ3, i3, 8);
                }
                if (i4 < Integer.MAX_VALUE) {
                    al2Var.j(wj4VarQ4, wj4VarQ3, i4, 8);
                }
            } else {
                al2Var.e(wj4VarQ4, wj4VarQ3, iMin, i13);
            }
            z13 = z12;
            i14 = i7;
            if (z11) {
                i16 = 8;
                c = 1;
                c2 = 2;
            } else {
                if (z8) {
                    if (zN) {
                        if (zN) {
                        }
                        if (zN) {
                            if (!zN) {
                            }
                            i21 = 5;
                            z19 = z2;
                        } else {
                            if (!zN) {
                            }
                            i21 = 5;
                            z19 = z2;
                        }
                        i27 = i21;
                    } else {
                        if (zN) {
                        }
                        if (zN) {
                            if (!zN) {
                            }
                            i21 = 5;
                            z19 = z2;
                        } else {
                            if (!zN) {
                            }
                            i21 = 5;
                            z19 = z2;
                        }
                        i27 = i21;
                    }
                    if (z19) {
                        return;
                    } else {
                        return;
                    }
                }
                c2 = 2;
                i16 = 8;
                c = 1;
            }
            if (i29 >= c2) {
            }
        }
        i9 = i30;
        i10 = this.l;
        if (i10 != -1) {
            this.l = -1;
            i2 = i10;
            z12 = false;
        }
        i11 = this.m;
        if (i11 != -1) {
            i11 = i2;
        } else {
            i11 = i2;
        }
        i12 = i11;
        if (this.s0 == 8) {
            iMin = 0;
            z12 = false;
        } else {
            iMin = i12;
        }
        if (!z11) {
            i13 = 8;
        } else if (zN) {
            if (zN) {
                i13 = 8;
            } else {
                i13 = 8;
            }
        } else if (zN) {
            i13 = 8;
        } else {
            i13 = 8;
        }
        if (!z12) {
            if (i29 == 2) {
            }
            if (i7 == -2) {
                i14 = iMin;
            } else {
                i14 = i7;
            }
            if (i28 == -2) {
                i15 = iMin;
            } else {
                i15 = i28;
            }
            if (iMin > 0) {
                iMin = 0;
            }
            if (i14 > 0) {
                al2Var.h(wj4VarQ4, wj4VarQ3, i14, 8);
                iMin = Math.max(iMin, i14);
            }
            if (i15 > 0) {
                if (z2) {
                    al2Var.j(wj4VarQ4, wj4VarQ3, i15, 8);
                } else {
                    al2Var.j(wj4VarQ4, wj4VarQ3, i15, 8);
                }
                iMin = Math.min(iMin, i15);
            }
            if (i9 == 1) {
                if (z2) {
                    al2Var.e(wj4VarQ4, wj4VarQ3, iMin, 8);
                } else if (z8) {
                    al2Var.e(wj4VarQ4, wj4VarQ3, iMin, 5);
                    al2Var.j(wj4VarQ4, wj4VarQ3, iMin, 8);
                } else {
                    al2Var.e(wj4VarQ4, wj4VarQ3, iMin, 5);
                    al2Var.j(wj4VarQ4, wj4VarQ3, iMin, 8);
                }
                wj4VarQ4 = wj4VarQ4;
                z13 = z12;
                wj4VarQ6 = wj4VarQ6;
                z4 = z4;
                i14 = i14;
                i28 = i15;
                i29 = i29 == true ? 1 : 0;
            } else {
                if (i9 == 2) {
                    ti0_bJ = ti0Var.j();
                    ti0_b = ti0$b.TOP;
                    if (ti0_bJ != ti0_b) {
                        wj4VarQ = al2Var.q(this.a0.m(ti0_b));
                        wj4VarQ2 = al2Var.q(this.a0.m(ti0$b.BOTTOM));
                    } else {
                        wj4VarQ = al2Var.q(this.a0.m(ti0_b));
                        wj4VarQ2 = al2Var.q(this.a0.m(ti0$b.BOTTOM));
                    }
                    wj4 wj4Var15 = wj4VarQ2;
                    wj4VarQ4 = wj4VarQ4;
                    al2Var.d(al2Var.r().k(wj4VarQ4, wj4VarQ3, wj4Var15, wj4VarQ, f2));
                    if (z2) {
                        z12 = false;
                    }
                    z13 = z12;
                    z4 = z4;
                } else {
                    wj4VarQ4 = wj4VarQ4;
                    z13 = z12;
                    z4 = true;
                }
                i28 = i15;
            }
            if (z11) {
                i16 = 8;
                c = 1;
                c2 = 2;
            } else {
                if (z8) {
                    if (zN) {
                        if (zN) {
                        }
                        if (zN) {
                            if (!zN) {
                            }
                            i21 = 5;
                            z19 = z2;
                        } else {
                            if (!zN) {
                            }
                            i21 = 5;
                            z19 = z2;
                        }
                        i27 = i21;
                    } else {
                        if (zN) {
                        }
                        if (zN) {
                            if (!zN) {
                            }
                            i21 = 5;
                            z19 = z2;
                        } else {
                            if (!zN) {
                            }
                            i21 = 5;
                            z19 = z2;
                        }
                        i27 = i21;
                    }
                    if (z19) {
                        return;
                    } else {
                        return;
                    }
                }
                c2 = 2;
                i16 = 8;
                c = 1;
            }
            if (i29 >= c2) {
            }
        }
        if (z5) {
            al2Var.e(wj4VarQ4, wj4VarQ3, 0, 3);
            if (i3 > 0) {
                al2Var.h(wj4VarQ4, wj4VarQ3, i3, 8);
            }
            if (i4 < Integer.MAX_VALUE) {
                al2Var.j(wj4VarQ4, wj4VarQ3, i4, 8);
            }
        } else {
            al2Var.e(wj4VarQ4, wj4VarQ3, iMin, i13);
        }
        z13 = z12;
        i14 = i7;
        if (z11) {
            i16 = 8;
            c = 1;
            c2 = 2;
        } else {
            if (z8) {
                if (zN) {
                    if (zN) {
                    }
                    if (zN) {
                        if (!zN) {
                        }
                        i21 = 5;
                        z19 = z2;
                    } else {
                        if (!zN) {
                        }
                        i21 = 5;
                        z19 = z2;
                    }
                    i27 = i21;
                } else {
                    if (zN) {
                    }
                    if (zN) {
                        if (!zN) {
                        }
                        i21 = 5;
                        z19 = z2;
                    } else {
                        if (!zN) {
                        }
                        i21 = 5;
                        z19 = z2;
                    }
                    i27 = i21;
                }
                if (z19) {
                    return;
                } else {
                    return;
                }
            }
            c2 = 2;
            i16 = 8;
            c = 1;
        }
        if (i29 >= c2) {
        }
    }

    public boolean i0() {
        ti0 ti0Var = this.P;
        ti0 ti0Var2 = ti0Var.f;
        if (ti0Var2 != null && ti0Var2.f == ti0Var) {
            return true;
        }
        ti0 ti0Var3 = this.R;
        ti0 ti0Var4 = ti0Var3.f;
        return ti0Var4 != null && ti0Var4.f == ti0Var3;
    }

    public void i1(int i) {
        this.f0 = i;
    }

    public void j(vi0 vi0Var, float f, int i) {
        ti0$b ti0_b = ti0$b.CENTER;
        c0(ti0_b, vi0Var, ti0_b, i, 0);
        this.I = f;
    }

    public boolean j0() {
        return this.L;
    }

    public void j1(int i) {
        this.g0 = i;
    }

    public void k(al2 al2Var) {
        al2Var.q(this.O);
        al2Var.q(this.P);
        al2Var.q(this.Q);
        al2Var.q(this.R);
        if (this.l0 > 0) {
            al2Var.q(this.S);
        }
    }

    public boolean k0() {
        return this.i && this.s0 != 8;
    }

    public void k1(boolean z, boolean z2, boolean z3, boolean z4) {
        int i = this.F;
        if (i == -1) {
            if (z3 && !z4) {
                this.F = 0;
                i = 0;
            } else if (!z3 && z4) {
                this.F = 1;
                if (this.e0 == -1) {
                    this.G = 1.0f / this.G;
                }
                i = 1;
            }
        }
        if (i == 0 && (!this.P.n() || !this.R.n())) {
            this.F = 1;
        } else if (this.F == 1 && (!this.O.n() || !this.Q.n())) {
            this.F = 0;
        }
        if (this.F == -1 && (!this.P.n() || !this.R.n() || !this.O.n() || !this.Q.n())) {
            if (this.P.n() && this.R.n()) {
                this.F = 0;
            } else if (this.O.n() && this.Q.n()) {
                this.G = 1.0f / this.G;
                this.F = 1;
            }
        }
        if (this.F == -1) {
            int i2 = this.z;
            if (i2 > 0 && this.C == 0) {
                this.F = 0;
            } else {
                if (i2 != 0 || this.C <= 0) {
                    return;
                }
                this.G = 1.0f / this.G;
                this.F = 1;
            }
        }
    }

    public void l() {
        if (this.e == null) {
            this.e = new x32(this);
        }
        if (this.f == null) {
            this.f = new f95(this);
        }
    }

    public boolean l0() {
        if (this.p) {
            return true;
        }
        return this.O.m() && this.Q.m();
    }

    public void l1(boolean z, boolean z2) {
        int i;
        int i2;
        boolean zK = z & this.e.k();
        boolean zK2 = z2 & this.f.k();
        x32 x32Var = this.e;
        int i3 = x32Var.h.g;
        f95 f95Var = this.f;
        int i4 = f95Var.h.g;
        int i5 = x32Var.i.g;
        int i6 = f95Var.i.g;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i3 = 0;
            i6 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (zK) {
            this.f0 = i3;
        }
        if (zK2) {
            this.g0 = i4;
        }
        if (this.s0 == 8) {
            this.b0 = 0;
            this.c0 = 0;
            return;
        }
        if (zK) {
            if (this.Z[0] == vi0$b.FIXED && i8 < (i2 = this.b0)) {
                i8 = i2;
            }
            this.b0 = i8;
            int i10 = this.m0;
            if (i8 < i10) {
                this.b0 = i10;
            }
        }
        if (zK2) {
            if (this.Z[1] == vi0$b.FIXED && i9 < (i = this.c0)) {
                i9 = i;
            }
            this.c0 = i9;
            int i11 = this.n0;
            if (i9 < i11) {
                this.c0 = i11;
            }
        }
    }

    public ti0 m(ti0$b ti0_b) {
        switch (vi0$a.a[ti0_b.ordinal()]) {
            case 1:
                return this.O;
            case 2:
                return this.P;
            case 3:
                return this.Q;
            case 4:
                return this.R;
            case 5:
                return this.S;
            case 6:
                return this.V;
            case 7:
                return this.T;
            case 8:
                return this.U;
            default:
                nj5.a(ti0_b.name());
            case 9:
                return null;
        }
    }

    public boolean m0() {
        if (this.q) {
            return true;
        }
        return this.P.m() && this.R.m();
    }

    public void m1(al2 al2Var, boolean z) {
        f95 f95Var;
        x32 x32Var;
        int iX = al2Var.x(this.O);
        int iX2 = al2Var.x(this.P);
        int iX3 = al2Var.x(this.Q);
        int iX4 = al2Var.x(this.R);
        if (z && (x32Var = this.e) != null) {
            qx0 qx0Var = x32Var.h;
            if (qx0Var.j) {
                qx0 qx0Var2 = x32Var.i;
                if (qx0Var2.j) {
                    iX = qx0Var.g;
                    iX3 = qx0Var2.g;
                }
            }
        }
        if (z && (f95Var = this.f) != null) {
            qx0 qx0Var3 = f95Var.h;
            if (qx0Var3.j) {
                qx0 qx0Var4 = f95Var.i;
                if (qx0Var4.j) {
                    iX2 = qx0Var3.g;
                    iX4 = qx0Var4.g;
                }
            }
        }
        int i = iX4 - iX2;
        if (iX3 - iX < 0 || i < 0 || iX == Integer.MIN_VALUE || iX == Integer.MAX_VALUE || iX2 == Integer.MIN_VALUE || iX2 == Integer.MAX_VALUE || iX3 == Integer.MIN_VALUE || iX3 == Integer.MAX_VALUE || iX4 == Integer.MIN_VALUE || iX4 == Integer.MAX_VALUE) {
            iX = 0;
            iX4 = 0;
            iX2 = 0;
            iX3 = 0;
        }
        G0(iX, iX2, iX3, iX4);
    }

    public int n() {
        return this.l0;
    }

    public boolean n0() {
        return this.s;
    }

    public float o(int i) {
        if (i == 0) {
            return this.o0;
        }
        if (i == 1) {
            return this.p0;
        }
        return -1.0f;
    }

    public void o0() {
        this.r = true;
    }

    public int p() {
        return W() + this.c0;
    }

    public void p0() {
        this.s = true;
    }

    public Object q() {
        return this.q0;
    }

    public boolean q0() {
        vi0$b[] vi0_bArr = this.Z;
        vi0$b vi0_b = vi0_bArr[0];
        vi0$b vi0_b2 = vi0$b.MATCH_CONSTRAINT;
        return vi0_b == vi0_b2 && vi0_bArr[1] == vi0_b2;
    }

    public String r() {
        return this.u0;
    }

    public void r0() {
        this.O.p();
        this.P.p();
        this.Q.p();
        this.R.p();
        this.S.p();
        this.T.p();
        this.U.p();
        this.V.p();
        this.a0 = null;
        this.I = BitmapDescriptorFactory.HUE_RED;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = BitmapDescriptorFactory.HUE_RED;
        this.e0 = -1;
        this.f0 = 0;
        this.g0 = 0;
        this.j0 = 0;
        this.k0 = 0;
        this.l0 = 0;
        this.m0 = 0;
        this.n0 = 0;
        float f = K0;
        this.o0 = f;
        this.p0 = f;
        vi0$b[] vi0_bArr = this.Z;
        vi0$b vi0_b = vi0$b.FIXED;
        vi0_bArr[0] = vi0_b;
        vi0_bArr[1] = vi0_b;
        this.q0 = null;
        this.r0 = 0;
        this.s0 = 0;
        this.v0 = null;
        this.w0 = false;
        this.x0 = false;
        this.z0 = 0;
        this.A0 = 0;
        this.B0 = false;
        this.C0 = false;
        float[] fArr = this.D0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.t = -1;
        this.u = -1;
        int[] iArr = this.H;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.w = 0;
        this.x = 0;
        this.B = 1.0f;
        this.E = 1.0f;
        this.A = Integer.MAX_VALUE;
        this.D = Integer.MAX_VALUE;
        this.z = 0;
        this.C = 0;
        this.h = false;
        this.F = -1;
        this.G = 1.0f;
        this.y0 = false;
        boolean[] zArr = this.g;
        zArr[0] = true;
        zArr[1] = true;
        this.L = false;
        boolean[] zArr2 = this.Y;
        zArr2[0] = false;
        zArr2[1] = false;
        this.i = true;
        int[] iArr2 = this.y;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.l = -1;
        this.m = -1;
    }

    public vi0$b s(int i) {
        if (i == 0) {
            return y();
        }
        if (i == 1) {
            return R();
        }
        return null;
    }

    public void s0() {
        this.p = false;
        this.q = false;
        this.r = false;
        this.s = false;
        int size = this.X.size();
        for (int i = 0; i < size; i++) {
            ((ti0) this.X.get(i)).q();
        }
    }

    public float t() {
        return this.d0;
    }

    public void t0(iv ivVar) {
        this.O.r(ivVar);
        this.P.r(ivVar);
        this.Q.r(ivVar);
        this.R.r(ivVar);
        this.S.r(ivVar);
        this.V.r(ivVar);
        this.T.r(ivVar);
        this.U.r(ivVar);
    }

    public String toString() {
        String str;
        String str2 = "";
        if (this.v0 != null) {
            str = "type: " + this.v0 + " ";
        } else {
            str = "";
        }
        StringBuilder sb = new StringBuilder(str);
        if (this.u0 != null) {
            str2 = "id: " + this.u0 + " ";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.f0);
        sb.append(", ");
        sb.append(this.g0);
        sb.append(") - (");
        sb.append(this.b0);
        sb.append(" x ");
        sb.append(this.c0);
        sb.append(")");
        return sb.toString();
    }

    public int u() {
        return this.e0;
    }

    public final void u0(StringBuilder sb, String str, float f, float f2) {
        if (f == f2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f);
        sb.append(",\n");
    }

    public int v() {
        if (this.s0 == 8) {
            return 0;
        }
        return this.c0;
    }

    public final void v0(StringBuilder sb, String str, int i, int i2) {
        if (i == i2) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(i);
        sb.append(",\n");
    }

    public float w() {
        return this.o0;
    }

    public final void w0(StringBuilder sb, String str, float f, int i) {
        if (f == BitmapDescriptorFactory.HUE_RED) {
            return;
        }
        sb.append(str);
        sb.append(" :  [");
        sb.append(f);
        sb.append(",");
        sb.append(i);
        sb.append("");
        sb.append("],\n");
    }

    public int x() {
        return this.z0;
    }

    public void x0(int i) {
        this.l0 = i;
        this.J = i > 0;
    }

    public vi0$b y() {
        return this.Z[0];
    }

    public void y0(Object obj) {
        this.q0 = obj;
    }

    public int z() {
        ti0 ti0Var = this.O;
        int i = ti0Var != null ? ti0Var.g : 0;
        ti0 ti0Var2 = this.Q;
        return ti0Var2 != null ? i + ti0Var2.g : i;
    }

    public void z0(String str) {
        this.u0 = str;
    }
}
