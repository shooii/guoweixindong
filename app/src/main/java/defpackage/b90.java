package defpackage;

import cn.jiguang.android.BuildConfig;
import com.bluetrum.devicemanager.cmd.Command;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b90 extends f90 {
    public final int i;
    public final int j;
    public final int k;
    public final long l;
    public List o;
    public List p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public byte u;
    public byte v;
    public boolean x;
    public long y;
    public static final int[] z = {11, 1, 3, 12, 14, 5, 7, 9};
    public static final int[] A = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] B = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    public static final int[] C = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
    public static final int[] D = {174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, BuildConfig.Build_ID, 244, 251};
    public static final int[] E = {193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};
    public static final int[] F = {195, 227, 205, 204, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
    public static final boolean[] G = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    public final op3 h = new op3();
    public final ArrayList m = new ArrayList();
    public b90$a n = new b90$a(0, 4);
    public int w = 0;

    public b90(String str, int i, long j) {
        if (j != -9223372036854775807L) {
            fw3.d(j >= 16000);
            this.l = j * 1000;
        } else {
            this.l = -9223372036854775807L;
        }
        this.i = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i == 1) {
            this.k = 0;
            this.j = 0;
        } else if (i == 2) {
            this.k = 1;
            this.j = 0;
        } else if (i == 3) {
            this.k = 0;
            this.j = 1;
        } else if (i != 4) {
            nn2.h("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.k = 0;
            this.j = 0;
        } else {
            this.k = 1;
            this.j = 1;
        }
        O(0);
        N();
        this.x = true;
        this.y = -9223372036854775807L;
    }

    public static boolean B(byte b) {
        return (b & 224) == 0;
    }

    public static boolean C(byte b, byte b2) {
        return (b & 246) == 18 && (b2 & 224) == 32;
    }

    public static boolean D(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 32;
    }

    public static boolean E(byte b, byte b2) {
        return (b & 246) == 20 && (b2 & 240) == 32;
    }

    public static boolean F(byte b, byte b2) {
        return (b & 240) == 16 && (b2 & 192) == 64;
    }

    public static boolean G(byte b) {
        return (b & 240) == 16;
    }

    public static boolean I(byte b) {
        return (b & 246) == 20;
    }

    public static boolean J(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 48;
    }

    public static boolean K(byte b, byte b2) {
        return (b & 247) == 23 && b2 >= 33 && b2 <= 35;
    }

    public static boolean L(byte b) {
        return 1 <= b && b <= 15;
    }

    public static /* synthetic */ int[] q() {
        return B;
    }

    public static char r(byte b) {
        return (char) C[(b & 127) - 32];
    }

    public static int s(byte b) {
        return (b >> 3) & 1;
    }

    public static char u(byte b) {
        return (char) E[b & Command.INFO_BASS_ENGINE_VALUE];
    }

    public static char v(byte b) {
        return (char) F[b & Command.INFO_BASS_ENGINE_VALUE];
    }

    public static char w(byte b, byte b2) {
        return (b & 1) == 0 ? u(b2) : v(b2);
    }

    public static char x(byte b) {
        return (char) D[b & 15];
    }

    public final void A(byte b, byte b2) {
        int i = z[b & 7];
        if ((b2 & 32) != 0) {
            i++;
        }
        if (i != b90$a.b(this.n)) {
            if (this.q != 1 && !this.n.i()) {
                b90$a b90_a = new b90$a(this.q, this.r);
                this.n = b90_a;
                this.m.add(b90_a);
            }
            b90$a.c(this.n, i);
        }
        boolean z2 = (b2 & Command.INFO_FW_CHECKSUM) == 16;
        boolean z3 = (b2 & 1) == 1;
        int i2 = (b2 >> 1) & 7;
        this.n.p(z2 ? 8 : i2, z3);
        if (z2) {
            b90$a.d(this.n, A[i2]);
        }
    }

    public final boolean H(boolean z2, byte b, byte b2) {
        if (!z2 || !G(b)) {
            this.t = false;
        } else {
            if (this.t && this.u == b && this.v == b2) {
                this.t = false;
                return true;
            }
            this.t = true;
            this.u = b;
            this.v = b2;
        }
        return false;
    }

    public final void M(byte b, byte b2) {
        if (L(b)) {
            this.x = false;
            return;
        }
        if (I(b)) {
            if (b2 != 32 && b2 != 47) {
                switch (b2) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b2) {
                            case 42:
                            case 43:
                                this.x = false;
                                break;
                        }
                        return;
                }
            }
            this.x = true;
        }
    }

    public final void N() {
        this.n.j(this.q);
        this.m.clear();
        this.m.add(this.n);
    }

    public final void O(int i) {
        int i2 = this.q;
        if (i2 == i) {
            return;
        }
        this.q = i;
        if (i == 3) {
            for (int i3 = 0; i3 < this.m.size(); i3++) {
                ((b90$a) this.m.get(i3)).l(i);
            }
            return;
        }
        N();
        if (i2 == 3 || i == 1 || i == 0) {
            this.o = Collections.EMPTY_LIST;
        }
    }

    public final void P(int i) {
        this.r = i;
        this.n.m(i);
    }

    public final boolean Q() {
        return (this.l == -9223372036854775807L || this.y == -9223372036854775807L || l() - this.y < this.l) ? false : true;
    }

    public final boolean R(byte b) {
        if (B(b)) {
            this.w = s(b);
        }
        return this.w == this.k;
    }

    @Override // defpackage.f90, defpackage.ep0
    public /* bridge */ /* synthetic */ Object a() {
        return j();
    }

    @Override // defpackage.f90, defpackage.xp4
    public /* bridge */ /* synthetic */ void b(long j) {
        super.b(j);
    }

    @Override // defpackage.f90, defpackage.ep0
    public void flush() {
        super.flush();
        this.o = null;
        this.p = null;
        O(0);
        P(4);
        N();
        this.s = false;
        this.t = false;
        this.u = (byte) 0;
        this.v = (byte) 0;
        this.w = 0;
        this.x = true;
        this.y = -9223372036854775807L;
    }

    @Override // defpackage.f90
    public wp4 g() {
        List list = this.o;
        this.p = list;
        return new g90((List) fw3.n(list));
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    @Override // defpackage.f90
    public void h(aq4 aq4Var) {
        boolean z2;
        ByteBuffer byteBuffer = (ByteBuffer) fw3.n(aq4Var.d);
        this.h.d0(byteBuffer.array(), byteBuffer.limit());
        boolean z3 = false;
        while (true) {
            int iA = this.h.a();
            int i = this.i;
            if (iA < i) {
                break;
            }
            int iQ = i == 2 ? -4 : this.h.Q();
            int iQ2 = this.h.Q();
            int iQ3 = this.h.Q();
            if ((iQ & 2) == 0 && (iQ & 1) == this.j) {
                byte b = (byte) (iQ2 & 127);
                byte b2 = (byte) (iQ3 & 127);
                if (b != 0 || b2 != 0) {
                    boolean z4 = this.s;
                    if ((iQ & 4) == 4) {
                        boolean[] zArr = G;
                        if (zArr[iQ2] && zArr[iQ3]) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } else {
                        z2 = false;
                    }
                    this.s = z2;
                    if (!H(z2, b, b2)) {
                        if (this.s) {
                            M(b, b2);
                            if (this.x && R(b)) {
                                if (!B(b)) {
                                    this.n.e(r(b));
                                    if ((b2 & 224) != 0) {
                                        this.n.e(r(b2));
                                    }
                                } else if (J(b, b2)) {
                                    this.n.e(x(b2));
                                } else if (C(b, b2)) {
                                    this.n.f();
                                    this.n.e(w(b, b2));
                                } else if (D(b, b2)) {
                                    y(b2);
                                } else if (F(b, b2)) {
                                    A(b, b2);
                                } else if (K(b, b2)) {
                                    b90$a.a(this.n, b2 - 32);
                                } else if (E(b, b2)) {
                                    z(b2);
                                }
                                z3 = true;
                            }
                        } else if (z4) {
                            N();
                            z3 = true;
                        }
                    }
                }
            }
        }
        if (z3) {
            int i2 = this.q;
            if (i2 == 1 || i2 == 3) {
                this.o = t();
                this.y = l();
            }
        }
    }

    @Override // defpackage.f90
    public /* bridge */ /* synthetic */ aq4 i() {
        return super.i();
    }

    @Override // defpackage.f90
    public bq4 j() {
        bq4 bq4VarK;
        bq4 bq4VarJ = super.j();
        if (bq4VarJ != null) {
            return bq4VarJ;
        }
        if (!Q() || (bq4VarK = k()) == null) {
            return null;
        }
        this.o = Collections.EMPTY_LIST;
        this.y = -9223372036854775807L;
        bq4VarK.u(l(), g(), Long.MAX_VALUE);
        return bq4VarK;
    }

    @Override // defpackage.f90
    public boolean m() {
        return this.o != this.p;
    }

    @Override // defpackage.f90
    public /* bridge */ /* synthetic */ void n(aq4 aq4Var) {
        super.n(aq4Var);
    }

    public final List t() {
        int size = this.m.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i = 0; i < size; i++) {
            vl0 vl0VarG = ((b90$a) this.m.get(i)).g(Integer.MIN_VALUE);
            arrayList.add(vl0VarG);
            if (vl0VarG != null) {
                iMin = Math.min(iMin, vl0VarG.i);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            vl0 vl0Var = (vl0) arrayList.get(i2);
            if (vl0Var != null) {
                if (vl0Var.i != iMin) {
                    vl0Var = (vl0) fw3.n(((b90$a) this.m.get(i2)).g(iMin));
                }
                arrayList2.add(vl0Var);
            }
        }
        return arrayList2;
    }

    public final void y(byte b) {
        this.n.e(' ');
        this.n.p((b >> 1) & 7, (b & 1) == 1);
    }

    public final void z(byte b) {
        if (b == 32) {
            O(2);
            return;
        }
        if (b == 41) {
            O(3);
            return;
        }
        switch (b) {
            case 37:
                O(1);
                P(2);
                break;
            case 38:
                O(1);
                P(3);
                break;
            case 39:
                O(1);
                P(4);
                break;
            default:
                int i = this.q;
                if (i != 0) {
                    if (b != 33) {
                        switch (b) {
                            case 44:
                                this.o = Collections.EMPTY_LIST;
                                if (i == 1 || i == 3) {
                                    N();
                                }
                                break;
                            case 45:
                                if (i == 1 && !this.n.i()) {
                                    this.n.k();
                                    break;
                                }
                                break;
                            case 46:
                                N();
                                break;
                            case 47:
                                this.o = t();
                                N();
                                break;
                        }
                    } else {
                        this.n.f();
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.f90, defpackage.ep0
    public void release() {
    }
}
