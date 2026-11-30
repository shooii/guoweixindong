package defpackage;

import com.bluetrum.devicemanager.cmd.Command;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class kz3 {
    public boolean c;
    public boolean d;
    public boolean e;
    public final pz4 a = new pz4(0);
    public long f = -9223372036854775807L;
    public long g = -9223372036854775807L;
    public long h = -9223372036854775807L;
    public final op3 b = new op3();

    public static boolean a(byte[] bArr) {
        return (bArr[0] & 196) == 68 && (bArr[2] & 4) == 4 && (bArr[4] & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3;
    }

    public static long l(op3 op3Var) {
        int iG = op3Var.g();
        if (op3Var.a() < 9) {
            return -9223372036854775807L;
        }
        byte[] bArr = new byte[9];
        op3Var.u(bArr, 0, 9);
        op3Var.f0(iG);
        if (a(bArr)) {
            return m(bArr);
        }
        return -9223372036854775807L;
    }

    public static long m(byte[] bArr) {
        byte b = bArr[0];
        long j = (((((long) b) & 56) >> 3) << 30) | ((((long) b) & 3) << 28) | ((((long) bArr[1]) & 255) << 20);
        byte b2 = bArr[2];
        return j | (((((long) b2) & 248) >> 3) << 15) | ((((long) b2) & 3) << 13) | ((((long) bArr[3]) & 255) << 5) | ((((long) bArr[4]) & 248) >> 3);
    }

    public final int b(od1 od1Var) {
        this.b.c0(f85.f);
        this.c = true;
        od1Var.g();
        return 0;
    }

    public long c() {
        return this.h;
    }

    public pz4 d() {
        return this.a;
    }

    public boolean e() {
        return this.c;
    }

    public final int f(byte[] bArr, int i) {
        return ((bArr[i] & Command.INFO_MAX_PACKET_SIZE) << 24) | ((bArr[i + 1] & Command.INFO_MAX_PACKET_SIZE) << 16) | ((bArr[i + 2] & Command.INFO_MAX_PACKET_SIZE) << 8) | (bArr[i + 3] & Command.INFO_MAX_PACKET_SIZE);
    }

    public int g(od1 od1Var, xv3 xv3Var) {
        if (!this.e) {
            return j(od1Var, xv3Var);
        }
        if (this.g == -9223372036854775807L) {
            return b(od1Var);
        }
        if (!this.d) {
            return h(od1Var, xv3Var);
        }
        long j = this.f;
        if (j == -9223372036854775807L) {
            return b(od1Var);
        }
        this.h = this.a.c(this.g) - this.a.b(j);
        return b(od1Var);
    }

    public final int h(od1 od1Var, xv3 xv3Var) {
        int iMin = (int) Math.min(20000L, od1Var.c());
        if (od1Var.getPosition() != 0) {
            xv3Var.a = 0L;
            return 1;
        }
        this.b.b0(iMin);
        od1Var.g();
        od1Var.o(this.b.f(), 0, iMin);
        this.f = i(this.b);
        this.d = true;
        return 0;
    }

    public final long i(op3 op3Var) {
        int iJ = op3Var.j();
        for (int iG = op3Var.g(); iG < iJ - 3; iG++) {
            if (f(op3Var.f(), iG) == 442) {
                op3Var.f0(iG + 4);
                long jL = l(op3Var);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }

    public final int j(od1 od1Var, xv3 xv3Var) {
        long jC = od1Var.c();
        int iMin = (int) Math.min(20000L, jC);
        long j = jC - ((long) iMin);
        if (od1Var.getPosition() != j) {
            xv3Var.a = j;
            return 1;
        }
        this.b.b0(iMin);
        od1Var.g();
        od1Var.o(this.b.f(), 0, iMin);
        this.g = k(this.b);
        this.e = true;
        return 0;
    }

    public final long k(op3 op3Var) {
        int iG = op3Var.g();
        for (int iJ = op3Var.j() - 4; iJ >= iG; iJ--) {
            if (f(op3Var.f(), iJ) == 442) {
                op3Var.f0(iJ + 4);
                long jL = l(op3Var);
                if (jL != -9223372036854775807L) {
                    return jL;
                }
            }
        }
        return -9223372036854775807L;
    }
}
