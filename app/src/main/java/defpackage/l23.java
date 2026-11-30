package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.common.collect.p;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class l23 implements nd1 {
    public static final sd1 G = new h23();
    public long A;
    public pd1 B;
    public l23$b[] C;
    public long[][] D;
    public int E;
    public w13 F;
    public final eq4$a a;
    public final int b;
    public final boolean c;
    public final op3 d;
    public final op3 e;
    public final op3 f;
    public final op3 g;
    public final ArrayDeque h;
    public final be4 i;
    public final List j;
    public p k;
    public int l;
    public int m;
    public long n;
    public int o;
    public op3 p;
    public int q;
    public int r;
    public int s;
    public int t;
    public boolean u;
    public boolean v;
    public boolean w;
    public long x;
    public boolean y;
    public boolean z;

    public l23(eq4$a eq4_a, int i) {
        this.a = eq4_a;
        this.b = i;
        this.c = (i & 256) != 0;
        this.k = p.of();
        this.l = (i & 4) != 0 ? 3 : 0;
        this.i = new be4();
        this.j = new ArrayList();
        this.g = new op3(16);
        this.h = new ArrayDeque();
        this.d = new op3(o33.a);
        this.e = new op3(6);
        this.f = new op3();
        this.q = -1;
        this.B = pd1.b0;
        this.C = new l23$b[0];
    }

    private void A(long j) {
        while (!this.h.isEmpty() && ((f23$b) this.h.peek()).b == j) {
            f23$b f23_b = (f23$b) this.h.pop();
            if (f23_b.a == 1836019574) {
                D(f23_b);
                this.h.clear();
                this.z = true;
                if (!this.w && !this.c) {
                    this.l = 2;
                }
            } else if (!this.h.isEmpty()) {
                ((f23$b) this.h.peek()).b(f23_b);
            }
        }
        if (this.l != 2) {
            r();
        }
    }

    public static int C(op3 op3Var) {
        op3Var.f0(8);
        int iN = n(op3Var.z());
        if (iN != 0) {
            return iN;
        }
        op3Var.g0(4);
        while (op3Var.a() > 0) {
            int iN2 = n(op3Var.z());
            if (iN2 != 0) {
                return iN2;
            }
        }
        return 0;
    }

    private boolean F(od1 od1Var) throws rp3 {
        f23$b f23_b;
        if (this.o == 0) {
            if (!od1Var.h(this.g.f(), 0, 8, true)) {
                B();
                return false;
            }
            this.o = 8;
            this.g.f0(0);
            this.n = this.g.S();
            this.m = this.g.z();
        }
        long j = this.n;
        if (j == 1) {
            od1Var.readFully(this.g.f(), 8, 8);
            this.o += 8;
            this.n = this.g.X();
        } else if (j == 0) {
            long jC = od1Var.c();
            if (jC == -1 && (f23_b = (f23$b) this.h.peek()) != null) {
                jC = f23_b.b;
            }
            if (jC != -1) {
                this.n = (jC - od1Var.getPosition()) + ((long) this.o);
            }
        }
        long j2 = this.n;
        int i = this.o;
        if (j2 < i) {
            if (this.m != 1718773093 || i != 8) {
                throw rp3.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
            }
            this.n = i;
        }
        if (J(this.m)) {
            long position = od1Var.getPosition();
            long j3 = this.n;
            int i2 = this.o;
            long j4 = (position + j3) - ((long) i2);
            if (j3 != i2 && this.m == 1835365473) {
                z(od1Var);
            }
            this.h.push(new f23$b(this.m, j4));
            if (this.n == this.o) {
                A(j4);
            } else {
                r();
            }
        } else if (K(this.m)) {
            fw3.s(this.o == 8);
            fw3.s(this.n <= 2147483647L);
            op3 op3Var = new op3((int) this.n);
            System.arraycopy(this.g.f(), 0, op3Var.f(), 0, 8);
            this.p = op3Var;
            this.l = 1;
        } else {
            E(od1Var.getPosition() - ((long) this.o));
            this.p = null;
            this.l = 1;
        }
        return true;
    }

    private static boolean J(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1701082227 || i == 1835365473 || i == 1635284069;
    }

    private static boolean K(int i) {
        return i == 1835296868 || i == 1836476516 || i == 1751411826 || i == 1937011556 || i == 1937011827 || i == 1937011571 || i == 1668576371 || i == 1701606260 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1953196132 || i == 1718909296 || i == 1969517665 || i == 1801812339 || i == 1768715124;
    }

    public static /* synthetic */ boolean h(ft2 ft2Var) {
        return ft2Var.a.equals("auxiliary.tracks.offset");
    }

    public static /* synthetic */ nd1[] i() {
        return new nd1[]{new l23(eq4$a.a, 16)};
    }

    public static /* synthetic */ boolean j(ft2 ft2Var) {
        return ft2Var.a.equals("auxiliary.tracks.map");
    }

    public static /* synthetic */ boolean k(ft2 ft2Var) {
        return ft2Var.a.equals("auxiliary.tracks.interleaved");
    }

    public static /* synthetic */ int l(h25 h25Var, long j) {
        return v(h25Var, j);
    }

    public static /* synthetic */ long m(h25 h25Var, long j, long j2) {
        return x(h25Var, j, j2);
    }

    public static int n(int i) {
        if (i != 1751476579) {
            return i != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    public static long[][] o(l23$b[] l23_bArr) {
        long[][] jArr = new long[l23_bArr.length][];
        int[] iArr = new int[l23_bArr.length];
        long[] jArr2 = new long[l23_bArr.length];
        boolean[] zArr = new boolean[l23_bArr.length];
        for (int i = 0; i < l23_bArr.length; i++) {
            jArr[i] = new long[l23_bArr[i].b.b];
            jArr2[i] = l23_bArr[i].b.f[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < l23_bArr.length) {
            long j2 = Long.MAX_VALUE;
            int i3 = -1;
            for (int i4 = 0; i4 < l23_bArr.length; i4++) {
                if (!zArr[i4]) {
                    long j3 = jArr2[i4];
                    if (j3 <= j2) {
                        i3 = i4;
                        j2 = j3;
                    }
                }
            }
            int i5 = iArr[i3];
            long[] jArr3 = jArr[i3];
            jArr3[i5] = j;
            h25 h25Var = l23_bArr[i3].b;
            j += (long) h25Var.d[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr3.length) {
                jArr2[i3] = h25Var.f[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    private boolean p(zr1 zr1Var) {
        if (Objects.equals(zr1Var.o, "video/avc")) {
            return (this.b & 32) != 0;
        }
        return Objects.equals(zr1Var.o, "video/hevc") && (this.b & 128) != 0;
    }

    public static int q(int i) {
        int i2 = (i & 1) != 0 ? 32 : 0;
        return (i & 2) != 0 ? i2 | 128 : i2;
    }

    private void r() {
        this.l = 0;
        this.o = 0;
    }

    public static long s(h25 h25Var, long j) {
        int i;
        if (!vz2.o(h25Var.a.g.o)) {
            return -9223372036854775807L;
        }
        int iMin = Math.min(h25Var.j ? h25Var.b : h25Var.h.length, 20);
        fw3.s(j != -9223372036854775807L);
        long jMin = Math.min(j, 10000000L);
        int i2 = -1;
        int i3 = 0;
        for (int i4 = 0; i4 < iMin; i4++) {
            int i5 = h25Var.j ? i4 : h25Var.h[i4];
            long j2 = h25Var.f[i5];
            if (j2 > jMin) {
                break;
            }
            if (j2 >= 0 && (i = h25Var.d[i5]) > i3) {
                i2 = i5;
                i3 = i;
            }
        }
        if (i2 == -1) {
            return -9223372036854775807L;
        }
        return h25Var.f[i2];
    }

    public static int v(h25 h25Var, long j) {
        int iA = h25Var.a(j);
        return iA == -1 ? h25Var.b(j) : iA;
    }

    public static long x(h25 h25Var, long j, long j2) {
        int iV = v(h25Var, j);
        return iV == -1 ? j2 : Math.min(h25Var.c[iV], j2);
    }

    private void z(od1 od1Var) {
        this.f.b0(8);
        od1Var.o(this.f.f(), 0, 8);
        st.g(this.f);
        od1Var.m(this.f.g());
        od1Var.g();
    }

    public final void B() {
        if (this.E != 2 || (this.b & 2) == 0) {
            return;
        }
        g25 g25VarQ = this.B.q(0, 4);
        w13 w13Var = this.F;
        g25VarQ.g(new zr1$b().r0(w13Var == null ? null : new wx2(w13Var)).P());
        this.B.m();
        this.B.j(new xd4$b(-9223372036854775807L));
    }

    public final void D(f23$b f23_b) {
        List list;
        wx2 wx2Var;
        wx2 wx2VarI;
        int i;
        wx2 wx2Var2;
        wx2 wx2Var3;
        String str;
        ArrayList arrayList;
        f23$b f23_bD = f23_b.d(1835365473);
        List arrayList2 = new ArrayList();
        if (f23_bD != null) {
            wx2 wx2VarU = st.u(f23_bD);
            if (this.y) {
                fw3.n(wx2VarU);
                y(wx2VarU);
                arrayList2 = t(wx2VarU);
            } else if (L(wx2VarU)) {
                this.w = true;
                return;
            }
            wx2Var = wx2VarU;
            list = arrayList2;
        } else {
            list = arrayList2;
            wx2Var = null;
        }
        ArrayList arrayList3 = new ArrayList();
        boolean z = this.E == 1;
        ax1 ax1Var = new ax1();
        f23$c f23_cE = f23_b.e(1969517665);
        if (f23_cE != null) {
            wx2VarI = st.I(f23_cE);
            ax1Var.e(wx2VarI);
        } else {
            wx2VarI = null;
        }
        wx2 wx2Var4 = new wx2(st.w(((f23$c) fw3.n(f23_b.e(1836476516))).b));
        wx2 wx2Var5 = wx2VarI;
        List listH = st.H(f23_b, ax1Var, -9223372036854775807L, null, (this.b & 1) != 0, z, new g23(), this.c);
        if (this.y) {
            fw3.t(list.size() == listH.size(), String.format(Locale.US, "The number of auxiliary track types from metadata (%d) is not same as the number of auxiliary tracks (%d)", Integer.valueOf(list.size()), Integer.valueOf(listH.size())));
        }
        String strB = uz2.b(listH);
        int i2 = 0;
        int i3 = 0;
        long j = -9223372036854775807L;
        int size = -1;
        while (i2 < listH.size()) {
            h25 h25Var = (h25) listH.get(i2);
            if (h25Var.b == 0) {
                i = i3;
                wx2Var2 = wx2Var5;
                wx2Var3 = wx2Var;
                str = strB;
                arrayList = arrayList3;
            } else {
                a25 a25Var = h25Var.a;
                ArrayList arrayList4 = arrayList3;
                i = i3 + 1;
                String str2 = strB;
                l23$b l23_b = new l23$b(a25Var, h25Var, this.B.q(i3, a25Var.b));
                wx2Var2 = wx2Var5;
                wx2 wx2Var6 = wx2Var;
                long j2 = a25Var.e;
                if (j2 == -9223372036854775807L) {
                    j2 = h25Var.i;
                }
                l23_b.c.e(j2);
                long jMax = Math.max(j, j2);
                boolean zEquals = "audio/true-hd".equals(a25Var.g.o);
                int i4 = h25Var.e;
                int i5 = zEquals ? i4 * 16 : i4 + 30;
                zr1$b zr1_bB = a25Var.g.b();
                zr1_bB.o0(i5);
                if (a25Var.b == 2) {
                    int i6 = a25Var.g.f;
                    if ((this.b & 8) != 0) {
                        i6 |= size == -1 ? 1 : 2;
                    }
                    if (this.y) {
                        i6 |= 32768;
                        zr1_bB.R(((Integer) list.get(i2)).intValue());
                    }
                    zr1_bB.w0(i6);
                }
                long jS = s(h25Var, j2);
                wx2 wx2Var7 = jS != -9223372036854775807L ? new wx2(new yy4(jS)) : null;
                ky2.k(a25Var.b, ax1Var, zr1_bB);
                wx2Var3 = wx2Var6;
                ky2.l(a25Var.b, wx2Var3, zr1_bB, a25Var.g.l, this.j.isEmpty() ? null : new wx2(this.j), wx2Var2, wx2Var4, wx2Var7);
                str = str2;
                zr1_bB.W(str);
                if (Objects.equals(a25Var.g.o, "audio/mpeg")) {
                    l23_b.f = zr1_bB.P();
                } else {
                    l23_b.c.g(zr1_bB.P());
                }
                if (a25Var.b == 2 && size == -1) {
                    size = arrayList4.size();
                }
                arrayList = arrayList4;
                arrayList.add(l23_b);
                j = jMax;
            }
            i2++;
            arrayList3 = arrayList;
            wx2Var = wx2Var3;
            strB = str;
            listH = listH;
            wx2Var5 = wx2Var2;
            i3 = i;
        }
        l23$b[] l23_bArr = (l23$b[]) arrayList3.toArray(new l23$b[0]);
        this.C = l23_bArr;
        this.D = !this.c ? o(l23_bArr) : null;
        this.B.m();
        this.B.j(new l23$a(j, this.C, size));
    }

    public final void E(long j) {
        if (this.m == 1836086884) {
            int i = this.o;
            this.F = new w13(0L, j, -9223372036854775807L, j + ((long) i), this.n - ((long) i));
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    public final boolean G(od1 od1Var, xv3 xv3Var) {
        boolean z;
        long j = this.n - ((long) this.o);
        long position = od1Var.getPosition() + j;
        op3 op3Var = this.p;
        if (op3Var == null) {
            if (!this.v && this.m == 1835295092) {
                this.E = 1;
            }
            if (j < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                od1Var.m((int) j);
            } else {
                xv3Var.a = od1Var.getPosition() + j;
                z = true;
            }
            A(position);
            if (this.w) {
                this.y = true;
                xv3Var.a = this.x;
                this.w = false;
                z = true;
            }
            return (z || this.l == 2) ? false : true;
        }
        od1Var.readFully(op3Var.f(), this.o, (int) j);
        if (this.m == 1718909296) {
            this.v = true;
            this.E = C(op3Var);
        } else if (!this.h.isEmpty()) {
            ((f23$b) this.h.peek()).c(new f23$c(this.m, op3Var));
        }
        z = false;
        A(position);
        if (this.w) {
            this.y = true;
            xv3Var.a = this.x;
            this.w = false;
            z = true;
        }
        if (z) {
        }
    }

    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    public final int H(od1 od1Var, xv3 xv3Var) throws rp3 {
        g25$a g25_a;
        ?? r2;
        int iP;
        long position = od1Var.getPosition();
        int iW = this.q;
        if (iW == -1) {
            iW = w(position);
            this.q = iW;
            if (iW == -1) {
                return -1;
            }
        }
        l23$b l23_b = this.C[iW];
        g25 g25Var = l23_b.c;
        int i = l23_b.e;
        h25 h25Var = l23_b.b;
        long j = h25Var.c[i] + this.A;
        int i2 = h25Var.d[i];
        d45 d45Var = l23_b.d;
        long j2 = (j - position) + ((long) this.r);
        if (j2 < 0 || j2 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            xv3Var.a = j;
            return 1;
        }
        if (l23_b.a.h == 1) {
            j2 += 8;
            i2 -= 8;
        }
        od1Var.m((int) j2);
        if (!p(l23_b.a.g)) {
            this.u = true;
        }
        a25 a25Var = l23_b.a;
        if (a25Var.k == 0) {
            if ("audio/ac4".equals(a25Var.g.o)) {
                if (this.s == 0) {
                    v1.b(i2, this.f);
                    g25Var.a(this.f, 7);
                    this.s += 7;
                }
                i2 += 7;
                g25_a = null;
            } else if (l23_b.f == null || !Objects.equals(l23_b.a.g.o, "audio/mpeg")) {
                g25_a = null;
                if (d45Var != null) {
                    d45Var.d(od1Var);
                }
            } else {
                zr1 zr1VarP = l23_b.f;
                this.f.b0(4);
                od1Var.o(this.f.f(), 0, 4);
                od1Var.g();
                q23$a q23_a = new q23$a();
                g25 g25Var2 = l23_b.c;
                if (q23_a.a(this.f.z()) && !Objects.equals(zr1VarP.o, q23_a.b)) {
                    zr1VarP = zr1VarP.b().y0((String) fw3.n(q23_a.b)).P();
                }
                g25Var2.g(zr1VarP);
                g25_a = null;
                l23_b.f = null;
            }
            while (true) {
                int i3 = this.s;
                if (i3 >= i2) {
                    break;
                }
                int iD = g25Var.d(od1Var, i2 - i3, false);
                this.r += iD;
                this.s += iD;
                this.t -= iD;
            }
        } else {
            byte[] bArrF = this.e.f();
            bArrF[0] = 0;
            bArrF[1] = 0;
            bArrF[2] = 0;
            int i4 = 4 - l23_b.a.k;
            i2 += i4;
            while (this.s < i2) {
                int i5 = this.t;
                if (i5 == 0) {
                    a25 a25Var2 = l23_b.a;
                    int i6 = a25Var2.k;
                    if (this.u || o33.p(a25Var2.g) + i6 > l23_b.b.d[i] - this.r) {
                        iP = 0;
                    } else {
                        iP = o33.p(l23_b.a.g);
                        i6 = l23_b.a.k + iP;
                    }
                    od1Var.readFully(bArrF, i4, i6);
                    this.r += i6;
                    this.e.f0(0);
                    int iZ = this.e.z();
                    if (iZ < 0) {
                        throw rp3.createForMalformedContainer("Invalid NAL length", null);
                    }
                    this.t = iZ - iP;
                    this.d.f0(0);
                    g25Var.a(this.d, 4);
                    this.s += 4;
                    if (iP > 0) {
                        g25Var.a(this.e, iP);
                        this.s += iP;
                        if (o33.l(bArrF, 4, iP, l23_b.a.g)) {
                            this.u = true;
                        }
                    }
                } else {
                    int iD2 = g25Var.d(od1Var, i5, false);
                    this.r += iD2;
                    this.s += iD2;
                    this.t -= iD2;
                }
            }
            g25_a = null;
        }
        h25 h25Var2 = l23_b.b;
        long j3 = h25Var2.f[i];
        int i7 = h25Var2.g[i];
        if (!this.u) {
            i7 |= 67108864;
        }
        if (d45Var != null) {
            int i8 = i7;
            g25$a g25_a2 = g25_a;
            boolean z = false;
            d45Var.c(g25Var, j3, i8, i2, 0, null);
            r2 = z;
            if (i + 1 == l23_b.b.b) {
                d45Var.a(g25Var, g25_a2);
                r2 = z;
            }
        } else {
            r2 = 0;
            g25Var.b(j3, i7, i2, 0, null);
        }
        l23_b.e++;
        this.q = -1;
        this.r = r2;
        this.s = r2;
        this.t = r2;
        this.u = r2;
        return r2;
    }

    public final int I(od1 od1Var, xv3 xv3Var) throws rp3 {
        int iC = this.i.c(od1Var, xv3Var, this.j);
        if (iC == 1 && xv3Var.a == 0) {
            r();
        }
        return iC;
    }

    public final boolean L(wx2 wx2Var) {
        ft2 ft2Var;
        if (wx2Var == null || (this.b & 64) == 0 || (ft2Var = (ft2) wx2Var.h(ft2.class, new j23())) == null) {
            return false;
        }
        long jX = new op3(ft2Var.b).X();
        if (jX <= 0) {
            return false;
        }
        this.x = jX;
        return true;
    }

    public final void M(l23$b l23_b, long j) {
        h25 h25Var = l23_b.b;
        int iA = h25Var.a(j);
        if (iA == -1) {
            iA = h25Var.b(j);
        }
        l23_b.e = iA;
    }

    @Override // defpackage.nd1
    public void a(long j, long j2) {
        this.h.clear();
        this.o = 0;
        this.q = -1;
        this.r = 0;
        this.s = 0;
        this.t = 0;
        this.u = false;
        this.z = false;
        if (j == 0) {
            if (this.l != 3) {
                r();
                return;
            } else {
                this.i.g();
                this.j.clear();
                return;
            }
        }
        for (l23$b l23_b : this.C) {
            M(l23_b, j2);
            d45 d45Var = l23_b.d;
            if (d45Var != null) {
                d45Var.b();
            }
        }
    }

    @Override // defpackage.nd1
    public int b(od1 od1Var, xv3 xv3Var) {
        if (this.c && this.z) {
            return -1;
        }
        while (true) {
            int i = this.l;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return H(od1Var, xv3Var);
                    }
                    if (i == 3) {
                        return I(od1Var, xv3Var);
                    }
                    mq5.a();
                    return 0;
                }
                if (G(od1Var, xv3Var)) {
                    return 1;
                }
            } else if (!F(od1Var)) {
                return -1;
            }
        }
    }

    @Override // defpackage.nd1
    public boolean c(od1 od1Var) {
        qj4 qj4VarD = rj4.d(od1Var, (this.b & 2) != 0);
        this.k = qj4VarD != null ? p.of(qj4VarD) : p.of();
        return qj4VarD == null;
    }

    @Override // defpackage.nd1
    public /* bridge */ /* synthetic */ List e() {
        return u();
    }

    @Override // defpackage.nd1
    public void f(pd1 pd1Var) {
        if ((this.b & 16) == 0) {
            pd1Var = new fq4(pd1Var, this.a);
        }
        this.B = pd1Var;
    }

    public final List t(wx2 wx2Var) {
        List listD = ((ft2) fw3.n((ft2) wx2Var.h(ft2.class, new k23()))).d();
        ArrayList arrayList = new ArrayList(listD.size());
        for (int i = 0; i < listD.size(); i++) {
            int iIntValue = ((Integer) listD.get(i)).intValue();
            int i2 = 1;
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    i2 = 3;
                    if (iIntValue != 2) {
                        i2 = iIntValue != 3 ? 0 : 4;
                    }
                } else {
                    i2 = 2;
                }
            }
            arrayList.add(Integer.valueOf(i2));
        }
        return arrayList;
    }

    public p u() {
        return this.k;
    }

    public final int w(long j) {
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        long j2 = Long.MAX_VALUE;
        boolean z = true;
        long j3 = Long.MAX_VALUE;
        boolean z2 = true;
        long j4 = Long.MAX_VALUE;
        while (true) {
            l23$b[] l23_bArr = this.C;
            if (i3 >= l23_bArr.length) {
                break;
            }
            l23$b l23_b = l23_bArr[i3];
            int i4 = l23_b.e;
            h25 h25Var = l23_b.b;
            if (i4 != h25Var.b) {
                long j5 = h25Var.c[i4];
                long j6 = ((long[][]) fw3.n(this.D))[i3][i4];
                long j7 = j5 - j;
                boolean z3 = j7 < 0 || j7 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                if ((!z3 && z2) || (z3 == z2 && j7 < j4)) {
                    j3 = j6;
                    z2 = z3;
                    i2 = i3;
                    j4 = j7;
                }
                if (j6 < j2) {
                    j2 = j6;
                    z = z3;
                    i = i3;
                }
            }
            i3++;
        }
        return (j2 == Long.MAX_VALUE || !z || j3 < j2 + 10485760) ? i2 : i;
    }

    public final void y(wx2 wx2Var) {
        ft2 ft2Var = (ft2) wx2Var.h(ft2.class, new i23());
        if (ft2Var == null || ft2Var.b[0] != 0) {
            return;
        }
        this.A = this.x + 16;
    }

    @Override // defpackage.nd1
    public void release() {
    }

    public static /* synthetic */ a25 g(a25 a25Var) {
        return a25Var;
    }
}
