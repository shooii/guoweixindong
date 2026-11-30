package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import com.bluetrum.devicemanager.cmd.Command;
import com.google.common.collect.p;
import com.iflytek.sparkchain.utils.DataUtil;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class nu1 implements nd1 {
    public static final sd1 P = new lu1();
    public static final byte[] Q = {-94, 57, 79, 82, 90, -101, 79, Command.INFO_TRANSPARENCY_GAIN_NUM, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final zr1 R = new zr1$b().y0("application/x-emsg").P();
    public long A;
    public long B;
    public long C;
    public nu1$b D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public boolean I;
    public pd1 J;
    public g25[] K;
    public g25[] L;
    public boolean M;
    public boolean N;
    public long O;
    public final eq4$a a;
    public final int b;
    public final a25 c;
    public final List d;
    public final SparseArray e;
    public final op3 f;
    public final op3 g;
    public final op3 h;
    public final byte[] i;
    public final op3 j;
    public final pz4 k;
    public final t91 l;
    public final op3 m;
    public final ArrayDeque n;
    public final ArrayDeque o;
    public final n54 p;
    public final g25 q;
    public final pa0 r;
    public p s;
    public int t;
    public int u;
    public long v;
    public int w;
    public op3 x;
    public long y;
    public int z;

    public nu1(eq4$a eq4_a, int i, pz4 pz4Var, a25 a25Var, List list, g25 g25Var) {
        this.a = eq4_a;
        this.b = i;
        this.k = pz4Var;
        this.c = a25Var;
        this.d = Collections.unmodifiableList(list);
        this.q = g25Var;
        this.l = new t91();
        this.m = new op3(16);
        this.f = new op3(o33.a);
        this.g = new op3(6);
        this.h = new op3();
        byte[] bArr = new byte[16];
        this.i = bArr;
        this.j = new op3(bArr);
        this.n = new ArrayDeque();
        this.o = new ArrayDeque();
        this.e = new SparseArray();
        this.s = p.of();
        this.B = -9223372036854775807L;
        this.A = -9223372036854775807L;
        this.C = -9223372036854775807L;
        this.J = pd1.b0;
        this.K = new g25[0];
        this.L = new g25[0];
        this.p = new n54(new mu1(this));
        this.r = new pa0();
        this.O = -1L;
    }

    public static long A(op3 op3Var) {
        op3Var.f0(8);
        return st.q(op3Var.z()) == 0 ? op3Var.S() : op3Var.X();
    }

    public static void B(f23$b f23_b, SparseArray sparseArray, boolean z, int i, byte[] bArr) throws rp3 {
        int size = f23_b.d.size();
        for (int i2 = 0; i2 < size; i2++) {
            f23$b f23_b2 = (f23$b) f23_b.d.get(i2);
            if (f23_b2.a == 1953653094) {
                K(f23_b2, sparseArray, z, i, bArr);
            }
        }
    }

    public static void C(op3 op3Var, c25 c25Var) throws rp3 {
        op3Var.f0(8);
        int iZ = op3Var.z();
        if ((st.p(iZ) & 1) == 1) {
            op3Var.g0(8);
        }
        int iU = op3Var.U();
        if (iU == 1) {
            c25Var.d += st.q(iZ) == 0 ? op3Var.S() : op3Var.X();
        } else {
            throw rp3.createForMalformedContainer("Unexpected saio entry count: " + iU, null);
        }
    }

    public static void D(b25 b25Var, op3 op3Var, c25 c25Var) throws rp3 {
        int i;
        int i2 = b25Var.d;
        op3Var.f0(8);
        if ((st.p(op3Var.z()) & 1) == 1) {
            op3Var.g0(8);
        }
        int iQ = op3Var.Q();
        int iU = op3Var.U();
        if (iU > c25Var.f) {
            throw rp3.createForMalformedContainer("Saiz sample count " + iU + " is greater than fragment sample count" + c25Var.f, null);
        }
        if (iQ == 0) {
            boolean[] zArr = c25Var.m;
            i = 0;
            for (int i3 = 0; i3 < iU; i3++) {
                int iQ2 = op3Var.Q();
                i += iQ2;
                zArr[i3] = iQ2 > i2;
            }
        } else {
            i = iQ * iU;
            Arrays.fill(c25Var.m, 0, iU, iQ > i2);
        }
        Arrays.fill(c25Var.m, iU, c25Var.f, false);
        if (i > 0) {
            c25Var.d(i);
        }
    }

    public static void E(f23$b f23_b, String str, c25 c25Var) throws rp3 {
        byte[] bArr = null;
        op3 op3Var = null;
        op3 op3Var2 = null;
        for (int i = 0; i < f23_b.c.size(); i++) {
            f23$c f23_c = (f23$c) f23_b.c.get(i);
            op3 op3Var3 = f23_c.b;
            int i2 = f23_c.a;
            if (i2 == 1935828848) {
                op3Var3.f0(12);
                if (op3Var3.z() == 1936025959) {
                    op3Var = op3Var3;
                }
            } else if (i2 == 1936158820) {
                op3Var3.f0(12);
                if (op3Var3.z() == 1936025959) {
                    op3Var2 = op3Var3;
                }
            }
        }
        if (op3Var == null || op3Var2 == null) {
            return;
        }
        op3Var.f0(8);
        int iQ = st.q(op3Var.z());
        op3Var.g0(4);
        if (iQ == 1) {
            op3Var.g0(4);
        }
        if (op3Var.z() != 1) {
            throw rp3.createForUnsupportedContainerFeature("Entry count in sbgp != 1 (unsupported).");
        }
        op3Var2.f0(8);
        int iQ2 = st.q(op3Var2.z());
        op3Var2.g0(4);
        if (iQ2 == 1) {
            if (op3Var2.S() == 0) {
                throw rp3.createForUnsupportedContainerFeature("Variable length description in sgpd found (unsupported)");
            }
        } else if (iQ2 >= 2) {
            op3Var2.g0(4);
        }
        if (op3Var2.S() != 1) {
            throw rp3.createForUnsupportedContainerFeature("Entry count in sgpd != 1 (unsupported).");
        }
        op3Var2.g0(1);
        int iQ3 = op3Var2.Q();
        int i3 = (iQ3 & 240) >> 4;
        int i4 = iQ3 & 15;
        boolean z = op3Var2.Q() == 1;
        if (z) {
            int iQ4 = op3Var2.Q();
            byte[] bArr2 = new byte[16];
            op3Var2.u(bArr2, 0, 16);
            if (iQ4 == 0) {
                int iQ5 = op3Var2.Q();
                bArr = new byte[iQ5];
                op3Var2.u(bArr, 0, iQ5);
            }
            c25Var.l = true;
            c25Var.n = new b25(z, str, iQ4, bArr2, i3, i4, bArr);
        }
    }

    public static void F(op3 op3Var, int i, c25 c25Var) throws rp3 {
        op3Var.f0(i + 8);
        int iP = st.p(op3Var.z());
        if ((iP & 1) != 0) {
            throw rp3.createForUnsupportedContainerFeature("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iP & 2) != 0;
        int iU = op3Var.U();
        if (iU == 0) {
            Arrays.fill(c25Var.m, 0, c25Var.f, false);
            return;
        }
        if (iU == c25Var.f) {
            Arrays.fill(c25Var.m, 0, iU, z);
            c25Var.d(op3Var.a());
            c25Var.b(op3Var);
        } else {
            throw rp3.createForMalformedContainer("Senc sample count " + iU + " is different from fragment sample count" + c25Var.f, null);
        }
    }

    public static void G(op3 op3Var, c25 c25Var) throws rp3 {
        F(op3Var, 0, c25Var);
    }

    public static Pair H(op3 op3Var, long j) throws rp3 {
        long jX;
        long jX2;
        op3Var.f0(8);
        int iQ = st.q(op3Var.z());
        op3Var.g0(4);
        long jS = op3Var.S();
        if (iQ == 0) {
            jX = op3Var.S();
            jX2 = op3Var.S();
        } else {
            jX = op3Var.X();
            jX2 = op3Var.X();
        }
        long j2 = j + jX2;
        long jY0 = f85.Y0(jX, 1000000L, jS);
        op3Var.g0(2);
        int iY = op3Var.Y();
        int[] iArr = new int[iY];
        long[] jArr = new long[iY];
        long[] jArr2 = new long[iY];
        long[] jArr3 = new long[iY];
        long j3 = j2;
        long jY1 = jY0;
        int i = 0;
        while (i < iY) {
            int iZ = op3Var.z();
            if ((Integer.MIN_VALUE & iZ) != 0) {
                throw rp3.createForMalformedContainer("Unhandled indirect reference", null);
            }
            long jS2 = op3Var.S();
            iArr[i] = iZ & Integer.MAX_VALUE;
            jArr[i] = j3;
            jArr3[i] = jY1;
            jX += jS2;
            long[] jArr4 = jArr3;
            jY1 = f85.Y0(jX, 1000000L, jS);
            jArr2[i] = jY1 - jArr4[i];
            op3Var.g0(4);
            j3 += (long) iArr[i];
            i++;
            jArr3 = jArr4;
        }
        return Pair.create(Long.valueOf(jY0), new oa0(iArr, jArr, jArr2, jArr3));
    }

    public static long I(op3 op3Var) {
        op3Var.f0(8);
        return st.q(op3Var.z()) == 1 ? op3Var.X() : op3Var.S();
    }

    public static nu1$b J(op3 op3Var, SparseArray sparseArray, boolean z) {
        op3Var.f0(8);
        int iP = st.p(op3Var.z());
        nu1$b nu1_b = (nu1$b) (z ? sparseArray.valueAt(0) : sparseArray.get(op3Var.z()));
        if (nu1_b == null) {
            return null;
        }
        if ((iP & 1) != 0) {
            long jX = op3Var.X();
            c25 c25Var = nu1_b.b;
            c25Var.c = jX;
            c25Var.d = jX;
        }
        eu0 eu0Var = nu1_b.e;
        nu1_b.b.a = new eu0((iP & 2) != 0 ? op3Var.z() - 1 : eu0Var.a, (iP & 8) != 0 ? op3Var.z() : eu0Var.b, (iP & 16) != 0 ? op3Var.z() : eu0Var.c, (iP & 32) != 0 ? op3Var.z() : eu0Var.d);
        return nu1_b;
    }

    public static void K(f23$b f23_b, SparseArray sparseArray, boolean z, int i, byte[] bArr) throws rp3 {
        nu1$b nu1_bJ = J(((f23$c) fw3.n(f23_b.e(1952868452))).b, sparseArray, z);
        if (nu1_bJ == null) {
            return;
        }
        c25 c25Var = nu1_bJ.b;
        long j = c25Var.q;
        boolean z2 = c25Var.r;
        nu1_bJ.k();
        nu1$b.b(nu1_bJ, true);
        f23$c f23_cE = f23_b.e(1952867444);
        if (f23_cE == null || (i & 2) != 0) {
            c25Var.q = j;
            c25Var.r = z2;
        } else {
            c25Var.q = I(f23_cE.b);
            c25Var.r = true;
        }
        N(f23_b, nu1_bJ, i);
        b25 b25VarB = nu1_bJ.d.a.b(((eu0) fw3.n(c25Var.a)).a);
        f23$c f23_cE2 = f23_b.e(1935763834);
        if (f23_cE2 != null) {
            D((b25) fw3.n(b25VarB), f23_cE2.b, c25Var);
        }
        f23$c f23_cE3 = f23_b.e(1935763823);
        if (f23_cE3 != null) {
            C(f23_cE3.b, c25Var);
        }
        f23$c f23_cE4 = f23_b.e(1936027235);
        if (f23_cE4 != null) {
            G(f23_cE4.b, c25Var);
        }
        E(f23_b, b25VarB != null ? b25VarB.b : null, c25Var);
        int size = f23_b.c.size();
        for (int i2 = 0; i2 < size; i2++) {
            f23$c f23_c = (f23$c) f23_b.c.get(i2);
            if (f23_c.a == 1970628964) {
                O(f23_c.b, c25Var, bArr);
            }
        }
    }

    public static Pair L(op3 op3Var) {
        op3Var.f0(12);
        return Pair.create(Integer.valueOf(op3Var.z()), new eu0(op3Var.z() - 1, op3Var.z(), op3Var.z(), op3Var.z()));
    }

    public static int M(nu1$b nu1_b, int i, int i2, op3 op3Var, int i3) throws rp3 {
        int iZ;
        op3Var.f0(8);
        int iP = st.p(op3Var.z());
        a25 a25Var = nu1_b.d.a;
        c25 c25Var = nu1_b.b;
        eu0 eu0Var = (eu0) f85.h(c25Var.a);
        c25Var.h[i] = op3Var.U();
        long[] jArr = c25Var.g;
        long j = c25Var.c;
        jArr[i] = j;
        if ((iP & 1) != 0) {
            jArr[i] = j + ((long) op3Var.z());
        }
        boolean z = (iP & 4) != 0;
        int iZ2 = eu0Var.d;
        if (z) {
            iZ2 = op3Var.z();
        }
        boolean z2 = (iP & 256) != 0;
        boolean z3 = (iP & 512) != 0;
        boolean z4 = (iP & DataUtil.SIZE_1K) != 0;
        boolean z5 = (iP & 2048) != 0;
        long j2 = r(a25Var) ? ((long[]) f85.h(a25Var.j))[0] : 0L;
        int[] iArr = c25Var.i;
        long[] jArr2 = c25Var.j;
        boolean[] zArr = c25Var.k;
        boolean z6 = z5;
        boolean z7 = a25Var.b == 2 && (i2 & 1) != 0;
        int i4 = i3 + c25Var.h[i];
        boolean z8 = z;
        long j3 = a25Var.c;
        long j4 = c25Var.q;
        int i5 = i3;
        while (i5 < i4) {
            int iJ = j(z2 ? op3Var.z() : eu0Var.b);
            int iJ2 = j(z3 ? op3Var.z() : eu0Var.c);
            if (z4) {
                iZ = op3Var.z();
            } else {
                iZ = (i5 == 0 && z8) ? iZ2 : eu0Var.d;
            }
            int i6 = i5;
            long jY0 = f85.Y0((((long) (z6 ? op3Var.z() : 0)) + j4) - j2, 1000000L, j3);
            jArr2[i6] = jY0;
            if (!c25Var.r) {
                jArr2[i6] = jY0 + nu1_b.d.i;
            }
            iArr[i6] = iJ2;
            zArr[i6] = ((iZ >> 16) & 1) == 0 && (!z7 || i6 == 0);
            j4 += (long) iJ;
            i5 = i6 + 1;
            i4 = i4;
            z7 = z7;
        }
        int i7 = i4;
        c25Var.q = j4;
        return i7;
    }

    public static void N(f23$b f23_b, nu1$b nu1_b, int i) throws rp3 {
        List list = f23_b.c;
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            f23$c f23_c = (f23$c) list.get(i4);
            if (f23_c.a == 1953658222) {
                op3 op3Var = f23_c.b;
                op3Var.f0(12);
                int iU = op3Var.U();
                if (iU > 0) {
                    i3 += iU;
                    i2++;
                }
            }
        }
        nu1_b.h = 0;
        nu1_b.g = 0;
        nu1_b.f = 0;
        nu1_b.b.e(i2, i3);
        int i5 = 0;
        int iM = 0;
        for (int i6 = 0; i6 < size; i6++) {
            f23$c f23_c2 = (f23$c) list.get(i6);
            if (f23_c2.a == 1953658222) {
                iM = M(nu1_b, i5, i, f23_c2.b, iM);
                i5++;
            }
        }
    }

    public static void O(op3 op3Var, c25 c25Var, byte[] bArr) throws rp3 {
        op3Var.f0(8);
        op3Var.u(bArr, 0, 16);
        if (Arrays.equals(bArr, Q)) {
            F(op3Var, 16, c25Var);
        }
    }

    private boolean Q(od1 od1Var) throws rp3 {
        if (this.w == 0) {
            if (!od1Var.h(this.m.f(), 0, 8, true)) {
                return false;
            }
            this.w = 8;
            this.m.f0(0);
            this.v = this.m.S();
            this.u = this.m.z();
        }
        long j = this.v;
        if (j == 1) {
            od1Var.readFully(this.m.f(), 8, 8);
            this.w += 8;
            this.v = this.m.X();
        } else if (j == 0) {
            long jC = od1Var.c();
            if (jC == -1 && !this.n.isEmpty()) {
                jC = ((f23$b) this.n.peek()).b;
            }
            if (jC != -1) {
                this.v = (jC - od1Var.getPosition()) + ((long) this.w);
            }
        }
        long j2 = this.v;
        int i = this.w;
        if (j2 < i) {
            if (this.u != 1718773093 || i != 8) {
                throw rp3.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
            }
            j2 = i;
            this.v = j2;
        }
        if (this.O != -1) {
            if (this.u == 1936286840) {
                this.j.b0((int) j2);
                System.arraycopy(this.m.f(), 0, this.j.f(), 0, 8);
                od1Var.readFully(this.j.f(), 8, (int) (this.v - ((long) this.w)));
                this.r.a((oa0) H(new f23$c(1936286840, this.j).b, od1Var.j()).second);
            } else {
                od1Var.d((int) (j2 - ((long) i)), true);
            }
            l();
            return true;
        }
        long position = od1Var.getPosition() - ((long) this.w);
        int i2 = this.u;
        if ((i2 == 1836019558 || i2 == 1835295092) && !this.M) {
            this.J.j(new xd4$b(this.B, position));
            this.M = true;
        }
        if (this.u == 1836019558) {
            int size = this.e.size();
            for (int i3 = 0; i3 < size; i3++) {
                c25 c25Var = ((nu1$b) this.e.valueAt(i3)).b;
                c25Var.b = position;
                c25Var.d = position;
                c25Var.c = position;
            }
        }
        int i4 = this.u;
        if (i4 == 1835295092) {
            this.D = null;
            this.y = position + this.v;
            this.t = 2;
            return true;
        }
        if (U(i4)) {
            long position2 = od1Var.getPosition();
            long j3 = this.v;
            long j4 = (position2 + j3) - 8;
            if (j3 != this.w && this.u == 1835365473) {
                s(od1Var);
            }
            this.n.push(new f23$b(this.u, j4));
            if (this.v == this.w) {
                P(j4);
            } else {
                l();
            }
        } else if (V(this.u)) {
            if (this.w != 8) {
                throw rp3.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
            }
            if (this.v > 2147483647L) {
                throw rp3.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
            }
            op3 op3Var = new op3((int) this.v);
            System.arraycopy(this.m.f(), 0, op3Var.f(), 0, 8);
            this.x = op3Var;
            this.t = 1;
        } else {
            if (this.v > 2147483647L) {
                throw rp3.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.x = null;
            this.t = 1;
        }
        return true;
    }

    private void R(od1 od1Var) throws rp3 {
        int i = (int) (this.v - ((long) this.w));
        op3 op3Var = this.x;
        if (op3Var != null) {
            od1Var.readFully(op3Var.f(), 8, i);
            w(new f23$c(this.u, op3Var), od1Var);
        } else {
            od1Var.m(i);
        }
        P(od1Var.getPosition());
    }

    public static boolean U(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1836019558 || i == 1953653094 || i == 1836475768 || i == 1701082227 || i == 1835365473;
    }

    public static boolean V(int i) {
        return i == 1751411826 || i == 1835296868 || i == 1836476516 || i == 1936286840 || i == 1937011556 || i == 1937011827 || i == 1668576371 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1937011571 || i == 1952867444 || i == 1952868452 || i == 1953196132 || i == 1953654136 || i == 1953658222 || i == 1886614376 || i == 1935763834 || i == 1935763823 || i == 1936027235 || i == 1970628964 || i == 1935828848 || i == 1936158820 || i == 1701606260 || i == 1835362404 || i == 1701671783 || i == 1969517665 || i == 1801812339 || i == 1768715124;
    }

    public static /* synthetic */ nd1[] g() {
        return new nd1[]{new nu1(eq4$a.a, 32)};
    }

    public static /* synthetic */ void h(nu1 nu1Var, long j, op3 op3Var) {
        h90.a(j, op3Var, nu1Var.L);
    }

    public static int j(int i) throws rp3 {
        if (i >= 0) {
            return i;
        }
        throw rp3.createForMalformedContainer("Unexpected negative value: " + i, null);
    }

    public static int k(int i) {
        int i2 = (i & 1) != 0 ? 64 : 0;
        return (i & 2) != 0 ? i2 | 128 : i2;
    }

    public static w31 n(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            f23$c f23_c = (f23$c) list.get(i);
            if (f23_c.a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrF = f23_c.b.f();
                UUID uuidF = nz3.f(bArrF);
                if (uuidF == null) {
                    nn2.h("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new w31$b(uuidF, "video/mp4", bArrF));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new w31(arrayList);
    }

    public static nu1$b o(SparseArray sparseArray) {
        int size = sparseArray.size();
        nu1$b nu1_b = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            nu1$b nu1_b2 = (nu1$b) sparseArray.valueAt(i);
            if ((nu1$b.a(nu1_b2) || nu1_b2.f != nu1_b2.d.b) && (!nu1$b.a(nu1_b2) || nu1_b2.h != nu1_b2.b.e)) {
                long jD = nu1_b2.d();
                if (jD < j) {
                    nu1_b = nu1_b2;
                    j = jD;
                }
            }
        }
        return nu1_b;
    }

    public static boolean r(a25 a25Var) {
        long[] jArr = a25Var.i;
        if (jArr != null && jArr.length == 1 && a25Var.j != null) {
            long j = jArr[0];
            if (j == 0 || f85.Y0(j, 1000000L, a25Var.d) + f85.Y0(a25Var.j[0], 1000000L, a25Var.c) >= a25Var.e) {
                return true;
            }
        }
        return false;
    }

    public final void P(long j) throws rp3 {
        while (!this.n.isEmpty() && ((f23$b) this.n.peek()).b == j) {
            u((f23$b) this.n.pop());
        }
        l();
    }

    public final void S(od1 od1Var) throws rp3 {
        int size = this.e.size();
        long j = Long.MAX_VALUE;
        nu1$b nu1_b = null;
        for (int i = 0; i < size; i++) {
            c25 c25Var = ((nu1$b) this.e.valueAt(i)).b;
            if (c25Var.p) {
                long j2 = c25Var.d;
                if (j2 < j) {
                    nu1_b = (nu1$b) this.e.valueAt(i);
                    j = j2;
                }
            }
        }
        if (nu1_b == null) {
            this.t = 3;
            return;
        }
        int position = (int) (j - od1Var.getPosition());
        if (position < 0) {
            throw rp3.createForMalformedContainer("Offset to encryption data was negative.", null);
        }
        od1Var.m(position);
        nu1_b.b.a(od1Var);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x010f  */
    public final boolean T(od1 od1Var) throws rp3 {
        int iD;
        int iP;
        int i;
        nu1$b nu1_bO = this.D;
        if (nu1_bO == null) {
            nu1_bO = o(this.e);
            if (nu1_bO == null) {
                int position = (int) (this.y - od1Var.getPosition());
                if (position < 0) {
                    throw rp3.createForMalformedContainer("Offset to end of mdat was negative.", null);
                }
                od1Var.m(position);
                l();
                return false;
            }
            int iD2 = (int) (nu1_bO.d() - od1Var.getPosition());
            if (iD2 < 0) {
                nn2.h("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iD2 = 0;
            }
            od1Var.m(iD2);
            this.D = nu1_bO;
        }
        if (this.t == 3) {
            this.E = nu1_bO.f();
            this.H = !i(nu1_bO.d.a.g);
            if (nu1_bO.f < nu1_bO.i) {
                od1Var.m(this.E);
                nu1_bO.m();
                if (!nu1_bO.h()) {
                    this.D = null;
                }
                this.t = 3;
                return true;
            }
            if (nu1_bO.d.a.h == 1) {
                this.E -= 8;
                od1Var.m(8);
            }
            boolean zEquals = "audio/ac4".equals(nu1_bO.d.a.g.o);
            int i2 = this.E;
            if (zEquals) {
                this.F = nu1_bO.i(i2, 7);
                v1.b(this.E, this.j);
                nu1_bO.a.a(this.j, 7);
                i = this.F + 7;
                this.F = i;
            } else {
                i = nu1_bO.i(i2, 0);
                this.F = i;
            }
            this.E += i;
            this.t = 4;
            this.G = 0;
        }
        a25 a25Var = nu1_bO.d.a;
        g25 g25Var = nu1_bO.a;
        long jE = nu1_bO.e();
        pz4 pz4Var = this.k;
        if (pz4Var != null) {
            jE = pz4Var.a(jE);
        }
        if (a25Var.k == 0) {
            while (true) {
                int i3 = this.F;
                int i4 = this.E;
                if (i3 >= i4) {
                    break;
                }
                this.F += g25Var.d(od1Var, i4 - i3, false);
            }
        } else {
            byte[] bArrF = this.g.f();
            bArrF[0] = 0;
            bArrF[1] = 0;
            bArrF[2] = 0;
            int i5 = 4 - a25Var.k;
            while (this.F < this.E) {
                int i6 = this.G;
                if (i6 == 0) {
                    if (this.L.length > 0 || !this.H) {
                        iP = o33.p(a25Var.g);
                        if (a25Var.k + iP > this.E - this.F) {
                            iP = 0;
                        }
                    } else {
                        iP = 0;
                    }
                    od1Var.readFully(bArrF, i5, a25Var.k + iP);
                    this.g.f0(0);
                    int iZ = this.g.z();
                    if (iZ < 0) {
                        throw rp3.createForMalformedContainer("Invalid NAL length", null);
                    }
                    this.G = iZ - iP;
                    this.f.f0(0);
                    g25Var.a(this.f, 4);
                    this.F += 4;
                    this.E += i5;
                    this.I = this.L.length > 0 && iP > 0 && o33.o(a25Var.g, bArrF[4]);
                    g25Var.a(this.g, iP);
                    this.F += iP;
                    if (iP > 0 && !this.H && o33.l(bArrF, 4, iP, a25Var.g)) {
                        this.H = true;
                    }
                } else {
                    if (this.I) {
                        this.h.b0(i6);
                        od1Var.readFully(this.h.f(), 0, this.G);
                        g25Var.a(this.h, this.G);
                        iD = this.G;
                        int iM = o33.M(this.h.f(), this.h.j());
                        this.h.f0(0);
                        this.h.e0(iM);
                        int i7 = a25Var.g.q;
                        n54 n54Var = this.p;
                        if (i7 != -1) {
                            int iF = n54Var.f();
                            int i8 = a25Var.g.q;
                            if (iF != i8) {
                                this.p.g(i8);
                            }
                        } else if (n54Var.f() != 0) {
                            this.p.g(0);
                        }
                        this.p.a(jE, this.h);
                        if ((nu1_bO.c() & 4) != 0) {
                            this.p.d();
                        }
                    } else {
                        iD = g25Var.d(od1Var, i6, false);
                    }
                    this.F += iD;
                    this.G -= iD;
                }
            }
        }
        int iC = nu1_bO.c();
        if (!this.H) {
            iC |= 67108864;
        }
        int i9 = iC;
        b25 b25VarG = nu1_bO.g();
        g25Var.b(jE, i9, this.E, 0, b25VarG != null ? b25VarG.c : null);
        z(jE);
        if (!nu1_bO.h()) {
            this.D = null;
        }
        this.t = 3;
        return true;
    }

    @Override // defpackage.nd1
    public void a(long j, long j2) {
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            ((nu1$b) this.e.valueAt(i)).k();
        }
        this.o.clear();
        this.z = 0;
        this.p.b();
        this.A = j2;
        this.n.clear();
        l();
    }

    @Override // defpackage.nd1
    public int b(od1 od1Var, xv3 xv3Var) throws rp3 {
        while (true) {
            int i = this.t;
            if (i != 0) {
                if (i == 1) {
                    R(od1Var);
                } else if (i == 2) {
                    S(od1Var);
                } else if (T(od1Var)) {
                    return 0;
                }
            } else if (!Q(od1Var)) {
                long j = this.O;
                if (j == -1) {
                    this.p.d();
                    return -1;
                }
                xv3Var.a = j;
                this.O = -1L;
                this.J.j(this.r.b());
                this.N = true;
                return 1;
            }
        }
    }

    @Override // defpackage.nd1
    public boolean c(od1 od1Var) {
        qj4 qj4VarB = rj4.b(od1Var);
        this.s = qj4VarB != null ? p.of(qj4VarB) : p.of();
        return qj4VarB == null;
    }

    @Override // defpackage.nd1
    public /* bridge */ /* synthetic */ List e() {
        return p();
    }

    @Override // defpackage.nd1
    public void f(pd1 pd1Var) {
        this.J = (this.b & 32) == 0 ? new fq4(pd1Var, this.a) : pd1Var;
        l();
        q();
        a25 a25Var = this.c;
        if (a25Var != null) {
            zr1$b zr1_bB = a25Var.g.b();
            zr1_bB.W(uz2.a(this.c.g));
            this.e.put(0, new nu1$b(this.J.q(0, this.c.b), new h25(this.c, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0), new eu0(0, 0, 0, 0), zr1_bB.P()));
            this.J.m();
        }
    }

    public final boolean i(zr1 zr1Var) {
        if (Objects.equals(zr1Var.o, "video/avc")) {
            return (this.b & 64) != 0;
        }
        return Objects.equals(zr1Var.o, "video/hevc") && (this.b & 128) != 0;
    }

    public final void l() {
        this.t = 0;
        this.w = 0;
    }

    public final eu0 m(SparseArray sparseArray, int i) {
        return sparseArray.size() == 1 ? (eu0) sparseArray.valueAt(0) : (eu0) fw3.n((eu0) sparseArray.get(i));
    }

    public p p() {
        return this.s;
    }

    public final void q() {
        int i;
        g25[] g25VarArr = new g25[2];
        this.K = g25VarArr;
        g25 g25Var = this.q;
        int i2 = 0;
        if (g25Var != null) {
            g25VarArr[0] = g25Var;
            i = 1;
        } else {
            i = 0;
        }
        int i3 = 100;
        if ((this.b & 4) != 0) {
            g25VarArr[i] = this.J.q(100, 5);
            i3 = 101;
            i++;
        }
        g25[] g25VarArr2 = (g25[]) f85.T0(this.K, i);
        this.K = g25VarArr2;
        for (g25 g25Var2 : g25VarArr2) {
            g25Var2.g(R);
        }
        this.L = new g25[this.d.size()];
        while (i2 < this.L.length) {
            g25 g25VarQ = this.J.q(i3, 3);
            g25VarQ.g((zr1) this.d.get(i2));
            this.L[i2] = g25VarQ;
            i2++;
            i3++;
        }
    }

    public final void s(od1 od1Var) {
        this.j.b0(8);
        od1Var.o(this.j.f(), 0, 8);
        st.g(this.j);
        od1Var.m(this.j.g());
        od1Var.g();
    }

    public final void u(f23$b f23_b) throws rp3 {
        int i = f23_b.a;
        if (i == 1836019574) {
            y(f23_b);
        } else if (i == 1836019558) {
            x(f23_b);
        } else {
            if (this.n.isEmpty()) {
                return;
            }
            ((f23$b) this.n.peek()).b(f23_b);
        }
    }

    public final void v(op3 op3Var) {
        String str;
        String str2;
        long jY0;
        long jY1;
        long jS;
        long jA;
        if (this.K.length == 0) {
            return;
        }
        op3Var.f0(8);
        int iQ = st.q(op3Var.z());
        if (iQ == 0) {
            str = (String) fw3.n(op3Var.K());
            str2 = (String) fw3.n(op3Var.K());
            long jS2 = op3Var.S();
            jY0 = f85.Y0(op3Var.S(), 1000000L, jS2);
            long j = this.C;
            long j2 = j != -9223372036854775807L ? j + jY0 : -9223372036854775807L;
            jY1 = f85.Y0(op3Var.S(), 1000L, jS2);
            jS = op3Var.S();
            jA = j2;
        } else {
            if (iQ != 1) {
                nn2.h("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iQ);
                return;
            }
            long jS3 = op3Var.S();
            jA = f85.Y0(op3Var.X(), 1000000L, jS3);
            long jY2 = f85.Y0(op3Var.S(), 1000L, jS3);
            long jS4 = op3Var.S();
            str = (String) fw3.n(op3Var.K());
            str2 = (String) fw3.n(op3Var.K());
            jY1 = jY2;
            jS = jS4;
            jY0 = -9223372036854775807L;
        }
        String str3 = str;
        String str4 = str2;
        byte[] bArr = new byte[op3Var.a()];
        op3Var.u(bArr, 0, op3Var.a());
        op3 op3Var2 = new op3(this.l.a(new r91(str3, str4, jY1, jS, bArr)));
        int iA = op3Var2.a();
        for (g25 g25Var : this.K) {
            op3Var2.f0(0);
            g25Var.a(op3Var2, iA);
        }
        ArrayDeque arrayDeque = this.o;
        if (jA == -9223372036854775807L) {
            arrayDeque.addLast(new nu1$a(jY0, true, iA));
            this.z += iA;
            return;
        }
        if (!arrayDeque.isEmpty()) {
            this.o.addLast(new nu1$a(jA, false, iA));
            this.z += iA;
            return;
        }
        pz4 pz4Var = this.k;
        if (pz4Var != null && !pz4Var.g()) {
            this.o.addLast(new nu1$a(jA, false, iA));
            this.z += iA;
            return;
        }
        pz4 pz4Var2 = this.k;
        if (pz4Var2 != null) {
            jA = pz4Var2.a(jA);
        }
        long j3 = jA;
        for (g25 g25Var2 : this.K) {
            g25Var2.b(j3, 1, iA, 0, null);
        }
    }

    public final void w(f23$c f23_c, od1 od1Var) throws rp3 {
        if (!this.n.isEmpty()) {
            ((f23$b) this.n.peek()).c(f23_c);
            return;
        }
        int i = f23_c.a;
        if (i != 1936286840) {
            if (i == 1701671783) {
                v(f23_c.b);
                return;
            }
            return;
        }
        Pair pairH = H(f23_c.b, od1Var.getPosition());
        this.r.a((oa0) pairH.second);
        if (!this.M) {
            this.C = ((Long) pairH.first).longValue();
            this.J.j((xd4) pairH.second);
            this.M = true;
        } else {
            if ((this.b & 256) == 0 || this.N || this.r.c() <= 1) {
                return;
            }
            this.O = od1Var.getPosition();
        }
    }

    public final void x(f23$b f23_b) throws rp3 {
        B(f23_b, this.e, this.c != null, this.b, this.i);
        w31 w31VarN = n(f23_b.c);
        if (w31VarN != null) {
            int size = this.e.size();
            for (int i = 0; i < size; i++) {
                ((nu1$b) this.e.valueAt(i)).n(w31VarN);
            }
        }
        if (this.A != -9223372036854775807L) {
            int size2 = this.e.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((nu1$b) this.e.valueAt(i2)).l(this.A);
            }
            this.A = -9223372036854775807L;
        }
    }

    public final void y(f23$b f23_b) {
        int i = 0;
        fw3.t(this.c == null, "Unexpected moov box.");
        w31 w31VarN = n(f23_b.c);
        f23$b f23_b2 = (f23$b) fw3.n(f23_b.d(1836475768));
        SparseArray sparseArray = new SparseArray();
        int size = f23_b2.c.size();
        long jA = -9223372036854775807L;
        for (int i2 = 0; i2 < size; i2++) {
            f23$c f23_c = (f23$c) f23_b2.c.get(i2);
            int i3 = f23_c.a;
            if (i3 == 1953654136) {
                Pair pairL = L(f23_c.b);
                sparseArray.put(((Integer) pairL.first).intValue(), (eu0) pairL.second);
            } else if (i3 == 1835362404) {
                jA = A(f23_c.b);
            }
        }
        f23$b f23_bD = f23_b.d(1835365473);
        wx2 wx2VarI = null;
        wx2 wx2VarU = f23_bD != null ? st.u(f23_bD) : null;
        ax1 ax1Var = new ax1();
        f23$c f23_cE = f23_b.e(1969517665);
        if (f23_cE != null) {
            wx2VarI = st.I(f23_cE);
            ax1Var.e(wx2VarI);
        }
        wx2 wx2Var = wx2VarI;
        wx2 wx2Var2 = new wx2(st.w(((f23$c) fw3.n(f23_b.e(1836476516))).b));
        List listH = st.H(f23_b, ax1Var, jA, w31VarN, (this.b & 16) != 0, false, new ku1(this), false);
        int size2 = listH.size();
        if (this.e.size() != 0) {
            fw3.s(this.e.size() == size2);
            while (i < size2) {
                h25 h25Var = (h25) listH.get(i);
                a25 a25Var = h25Var.a;
                ((nu1$b) this.e.get(a25Var.a)).j(h25Var, m(sparseArray, a25Var.a));
                i++;
            }
            return;
        }
        String strB = uz2.b(listH);
        while (i < size2) {
            h25 h25Var2 = (h25) listH.get(i);
            a25 a25Var2 = h25Var2.a;
            g25 g25VarQ = this.J.q(i, a25Var2.b);
            g25VarQ.e(a25Var2.e);
            zr1$b zr1_bB = a25Var2.g.b();
            zr1_bB.W(strB);
            ky2.k(a25Var2.b, ax1Var, zr1_bB);
            ky2.l(a25Var2.b, wx2VarU, zr1_bB, a25Var2.g.l, wx2Var, wx2Var2);
            this.e.put(a25Var2.a, new nu1$b(g25VarQ, h25Var2, m(sparseArray, a25Var2.a), zr1_bB.P()));
            this.B = Math.max(this.B, a25Var2.e);
            i++;
            ax1Var = ax1Var;
        }
        this.J.m();
    }

    public final void z(long j) {
        while (!this.o.isEmpty()) {
            nu1$a nu1_a = (nu1$a) this.o.removeFirst();
            this.z -= nu1_a.c;
            long jA = nu1_a.a;
            if (nu1_a.b) {
                jA += j;
            }
            pz4 pz4Var = this.k;
            if (pz4Var != null) {
                jA = pz4Var.a(jA);
            }
            long j2 = jA;
            for (g25 g25Var : this.K) {
                g25Var.b(j2, 1, nu1_a.c, this.z, null);
            }
        }
    }

    @Override // defpackage.nd1
    public void release() {
    }

    public a25 t(a25 a25Var) {
        return a25Var;
    }

    public nu1(eq4$a eq4_a, int i) {
        this(eq4_a, i, null, null, p.of(), null);
    }
}
