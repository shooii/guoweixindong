package defpackage;

import android.text.TextUtils;
import com.google.common.collect.p;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zr1 {
    public final int A;
    public final float B;
    public final byte[] C;
    public final int D;
    public final rf0 E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public final int P;
    public int Q;
    public final String a;
    public final String b;
    public final List c;
    public final String d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final String k;
    public final wx2 l;
    public final Object m;
    public final String n;
    public final String o;
    public final int p;
    public final int q;
    public final List r;
    public final w31 s;
    public final long t;
    public final boolean u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;
    public final float z;
    public static final zr1 R = new zr1$b().P();
    public static final String S = f85.A0(0);
    public static final String T = f85.A0(1);
    public static final String U = f85.A0(2);
    public static final String V = f85.A0(3);
    public static final String W = f85.A0(4);
    public static final String X = f85.A0(5);
    public static final String Y = f85.A0(6);
    public static final String Z = f85.A0(7);
    public static final String a0 = f85.A0(8);
    public static final String b0 = f85.A0(9);
    public static final String c0 = f85.A0(10);
    public static final String d0 = f85.A0(11);
    public static final String e0 = f85.A0(12);
    public static final String f0 = f85.A0(13);
    public static final String g0 = f85.A0(14);
    public static final String h0 = f85.A0(15);
    public static final String i0 = f85.A0(16);
    public static final String j0 = f85.A0(17);
    public static final String k0 = f85.A0(18);
    public static final String l0 = f85.A0(19);
    public static final String m0 = f85.A0(20);
    public static final String n0 = f85.A0(21);
    public static final String o0 = f85.A0(22);
    public static final String p0 = f85.A0(23);
    public static final String q0 = f85.A0(24);
    public static final String r0 = f85.A0(25);
    public static final String s0 = f85.A0(26);
    public static final String t0 = f85.A0(27);
    public static final String u0 = f85.A0(28);
    public static final String v0 = f85.A0(29);
    public static final String w0 = f85.A0(30);
    public static final String x0 = f85.A0(31);
    public static final String y0 = f85.A0(32);
    public static final String z0 = f85.A0(33);
    public static final String A0 = f85.A0(34);
    public static final String B0 = f85.A0(35);
    public static final String C0 = f85.A0(36);

    public zr1(zr1$b zr1_b) {
        this.a = zr1$b.w(zr1_b);
        String strR0 = f85.R0(zr1$b.H(zr1_b));
        this.d = strR0;
        if (zr1$b.a(zr1_b).isEmpty() && zr1$b.l(zr1_b) != null) {
            this.c = p.of(new ni2(strR0, zr1$b.l(zr1_b)));
            this.b = zr1$b.l(zr1_b);
        } else if (zr1$b.a(zr1_b).isEmpty() || zr1$b.l(zr1_b) != null) {
            fw3.s(g(zr1_b));
            this.c = zr1$b.a(zr1_b);
            this.b = zr1$b.l(zr1_b);
        } else {
            this.c = zr1$b.a(zr1_b);
            this.b = d(zr1$b.a(zr1_b), strR0);
        }
        this.e = zr1$b.K(zr1_b);
        fw3.t(zr1$b.L(zr1_b) == 0 || (zr1$b.M(zr1_b) & 32768) != 0, "Auxiliary track type must only be set to a value other than AUXILIARY_TRACK_TYPE_UNDEFINED only when ROLE_FLAG_AUXILIARY is set");
        this.f = zr1$b.M(zr1_b);
        this.g = zr1$b.L(zr1_b);
        int iN = zr1$b.N(zr1_b);
        this.h = iN;
        int iO = zr1$b.O(zr1_b);
        this.i = iO;
        this.j = iO != -1 ? iO : iN;
        this.k = zr1$b.b(zr1_b);
        this.l = zr1$b.c(zr1_b);
        this.m = zr1$b.d(zr1_b);
        this.n = zr1$b.e(zr1_b);
        this.o = zr1$b.f(zr1_b);
        this.p = zr1$b.g(zr1_b);
        this.q = zr1$b.h(zr1_b);
        this.r = zr1$b.i(zr1_b) == null ? Collections.EMPTY_LIST : zr1$b.i(zr1_b);
        w31 w31VarJ = zr1$b.j(zr1_b);
        this.s = w31VarJ;
        this.t = zr1$b.k(zr1_b);
        this.u = zr1$b.m(zr1_b);
        this.v = zr1$b.n(zr1_b);
        this.w = zr1$b.o(zr1_b);
        this.x = zr1$b.p(zr1_b);
        this.y = zr1$b.q(zr1_b);
        this.z = zr1$b.r(zr1_b);
        this.A = zr1$b.s(zr1_b) == -1 ? 0 : zr1$b.s(zr1_b);
        this.B = zr1$b.t(zr1_b) == -1.0f ? 1.0f : zr1$b.t(zr1_b);
        this.C = zr1$b.u(zr1_b);
        this.D = zr1$b.v(zr1_b);
        this.E = zr1$b.x(zr1_b);
        this.F = zr1$b.y(zr1_b);
        this.G = zr1$b.z(zr1_b);
        this.H = zr1$b.A(zr1_b);
        this.I = zr1$b.B(zr1_b);
        this.J = zr1$b.C(zr1_b) == -1 ? 0 : zr1$b.C(zr1_b);
        this.K = zr1$b.D(zr1_b) != -1 ? zr1$b.D(zr1_b) : 0;
        this.L = zr1$b.E(zr1_b);
        this.M = zr1$b.F(zr1_b);
        this.N = zr1$b.G(zr1_b);
        this.O = zr1$b.I(zr1_b);
        if (zr1$b.J(zr1_b) != 0 || w31VarJ == null) {
            this.P = zr1$b.J(zr1_b);
        } else {
            this.P = 1;
        }
    }

    public static /* synthetic */ String a(ni2 ni2Var) {
        return ni2Var.a + ": " + ni2Var.b;
    }

    public static String d(List list, String str) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ni2 ni2Var = (ni2) it.next();
            if (TextUtils.equals(ni2Var.a, str)) {
                return ni2Var.b;
            }
        }
        return ((ni2) list.get(0)).b;
    }

    public static boolean g(zr1$b zr1_b) {
        if (zr1$b.a(zr1_b).isEmpty() && zr1$b.l(zr1_b) == null) {
            return true;
        }
        for (int i = 0; i < zr1$b.a(zr1_b).size(); i++) {
            if (((ni2) zr1$b.a(zr1_b).get(i)).b.equals(zr1$b.l(zr1_b))) {
                return true;
            }
        }
        return false;
    }

    public static String h(zr1 zr1Var) {
        if (zr1Var == null) {
            return "null";
        }
        ah2 ah2VarG = ah2.g(',');
        StringBuilder sb = new StringBuilder();
        sb.append("id=");
        sb.append(zr1Var.a);
        sb.append(", mimeType=");
        sb.append(zr1Var.o);
        if (zr1Var.n != null) {
            sb.append(", container=");
            sb.append(zr1Var.n);
        }
        if (zr1Var.j != -1) {
            sb.append(", bitrate=");
            sb.append(zr1Var.j);
        }
        if (zr1Var.k != null) {
            sb.append(", codecs=");
            sb.append(zr1Var.k);
        }
        if (zr1Var.s != null) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i = 0;
            while (true) {
                w31 w31Var = zr1Var.s;
                if (i >= w31Var.d) {
                    break;
                }
                UUID uuid = w31Var.c(i).b;
                if (uuid.equals(ev.b)) {
                    linkedHashSet.add("cenc");
                } else if (uuid.equals(ev.c)) {
                    linkedHashSet.add("clearkey");
                } else if (uuid.equals(ev.e)) {
                    linkedHashSet.add("playready");
                } else if (uuid.equals(ev.d)) {
                    linkedHashSet.add("widevine");
                } else if (uuid.equals(ev.a)) {
                    linkedHashSet.add("universal");
                } else {
                    linkedHashSet.add("unknown (" + uuid + ")");
                }
                i++;
            }
            sb.append(", drm=[");
            ah2VarG.c(sb, linkedHashSet);
            sb.append(']');
        }
        if (zr1Var.v != -1 && zr1Var.w != -1) {
            sb.append(", res=");
            sb.append(zr1Var.v);
            sb.append("x");
            sb.append(zr1Var.w);
        }
        if (zr1Var.x != -1 && zr1Var.y != -1) {
            sb.append(", decRes=");
            sb.append(zr1Var.x);
            sb.append("x");
            sb.append(zr1Var.y);
        }
        if (!b31.a(zr1Var.B, 1.0d, 0.001d)) {
            sb.append(", par=");
            sb.append(f85.F("%.3f", Float.valueOf(zr1Var.B)));
        }
        rf0 rf0Var = zr1Var.E;
        if (rf0Var != null && rf0Var.i()) {
            sb.append(", color=");
            sb.append(zr1Var.E.m());
        }
        if (zr1Var.z != -1.0f) {
            sb.append(", fps=");
            sb.append(zr1Var.z);
        }
        if (zr1Var.F != -1) {
            sb.append(", maxSubLayers=");
            sb.append(zr1Var.F);
        }
        if (zr1Var.G != -1) {
            sb.append(", channels=");
            sb.append(zr1Var.G);
        }
        if (zr1Var.H != -1) {
            sb.append(", sample_rate=");
            sb.append(zr1Var.H);
        }
        if (zr1Var.d != null) {
            sb.append(", language=");
            sb.append(zr1Var.d);
        }
        if (!zr1Var.c.isEmpty()) {
            sb.append(", labels=[");
            ah2VarG.c(sb, dm2.j(zr1Var.c, new yr1()));
            sb.append("]");
        }
        if (zr1Var.e != 0) {
            sb.append(", selectionFlags=[");
            ah2VarG.c(sb, f85.l0(zr1Var.e));
            sb.append("]");
        }
        if (zr1Var.f != 0) {
            sb.append(", roleFlags=[");
            ah2VarG.c(sb, f85.k0(zr1Var.f));
            sb.append("]");
        }
        if (zr1Var.m != null) {
            sb.append(", customData=");
            sb.append(zr1Var.m);
        }
        if ((zr1Var.f & 32768) != 0) {
            sb.append(", auxiliaryTrackType=");
            sb.append(f85.M(zr1Var.g));
        }
        return sb.toString();
    }

    public zr1$b b() {
        return new zr1$b(this, null);
    }

    public zr1 c(int i) {
        return b().X(i).P();
    }

    public int e() {
        int i;
        int i2 = this.v;
        if (i2 == -1 || (i = this.w) == -1) {
            return -1;
        }
        return i2 * i;
    }

    public boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj != null && zr1.class == obj.getClass()) {
            zr1 zr1Var = (zr1) obj;
            int i2 = this.Q;
            if ((i2 == 0 || (i = zr1Var.Q) == 0 || i2 == i) && this.e == zr1Var.e && this.f == zr1Var.f && this.g == zr1Var.g && this.h == zr1Var.h && this.i == zr1Var.i && this.p == zr1Var.p && this.t == zr1Var.t && this.v == zr1Var.v && this.w == zr1Var.w && this.x == zr1Var.x && this.y == zr1Var.y && this.A == zr1Var.A && this.D == zr1Var.D && this.F == zr1Var.F && this.G == zr1Var.G && this.H == zr1Var.H && this.I == zr1Var.I && this.J == zr1Var.J && this.K == zr1Var.K && this.L == zr1Var.L && this.N == zr1Var.N && this.O == zr1Var.O && this.P == zr1Var.P && Float.compare(this.z, zr1Var.z) == 0 && Float.compare(this.B, zr1Var.B) == 0 && Objects.equals(this.a, zr1Var.a) && Objects.equals(this.b, zr1Var.b) && this.c.equals(zr1Var.c) && Objects.equals(this.k, zr1Var.k) && Objects.equals(this.n, zr1Var.n) && Objects.equals(this.o, zr1Var.o) && Objects.equals(this.d, zr1Var.d) && Arrays.equals(this.C, zr1Var.C) && Objects.equals(this.l, zr1Var.l) && Objects.equals(this.E, zr1Var.E) && Objects.equals(this.s, zr1Var.s) && f(zr1Var) && Objects.equals(this.m, zr1Var.m)) {
                return true;
            }
        }
        return false;
    }

    public boolean f(zr1 zr1Var) {
        if (this.r.size() != zr1Var.r.size()) {
            return false;
        }
        for (int i = 0; i < this.r.size(); i++) {
            if (!Arrays.equals((byte[]) this.r.get(i), (byte[]) zr1Var.r.get(i))) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i = this.Q;
        if (i != 0) {
            return i;
        }
        String str = this.a;
        int iHashCode = (527 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.b;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.c.hashCode()) * 31;
        String str3 = this.d;
        int iHashCode3 = (((((((((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31) + this.h) * 31) + this.i) * 31;
        String str4 = this.k;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        wx2 wx2Var = this.l;
        int iHashCode5 = (iHashCode4 + (wx2Var == null ? 0 : wx2Var.hashCode())) * 31;
        Object obj = this.m;
        int iHashCode6 = (iHashCode5 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str5 = this.n;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.o;
        int iHashCode8 = ((((((((((((((((((((((((((((((((((((((((iHashCode7 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.p) * 31) + ((int) this.t)) * 31) + this.v) * 31) + this.w) * 31) + this.x) * 31) + this.y) * 31) + Float.floatToIntBits(this.z)) * 31) + this.A) * 31) + Float.floatToIntBits(this.B)) * 31) + this.D) * 31) + this.F) * 31) + this.G) * 31) + this.H) * 31) + this.I) * 31) + this.J) * 31) + this.K) * 31) + this.L) * 31) + this.N) * 31) + this.O) * 31) + this.P;
        this.Q = iHashCode8;
        return iHashCode8;
    }

    public String toString() {
        return "Format(" + this.a + ", " + this.b + ", " + this.n + ", " + this.o + ", " + this.k + ", " + this.j + ", " + this.d + ", [" + this.v + ", " + this.w + ", " + this.z + ", " + this.E + "], [" + this.G + ", " + this.H + "])";
    }

    public /* synthetic */ zr1(zr1$b zr1_b, zr1$a zr1_a) {
        this(zr1_b);
    }
}
