package defpackage;

import com.bluetrum.devicemanager.cmd.Command;
import java.util.ArrayDeque;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class it0 implements a61 {
    public final byte[] a = new byte[8];
    public final ArrayDeque b = new ArrayDeque();
    public final n85 c = new n85();
    public z51 d;
    public int e;
    public int f;
    public long g;

    public static String f(od1 od1Var, int i) {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        od1Var.readFully(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    @Override // defpackage.a61
    public boolean a(od1 od1Var) throws rp3 {
        fw3.n(this.d);
        while (true) {
            it0$b it0_b = (it0$b) this.b.peek();
            if (it0_b != null && od1Var.getPosition() >= it0$b.a(it0_b)) {
                this.d.a(it0$b.b((it0$b) this.b.pop()));
                return true;
            }
            int i = this.e;
            if (i == 0) {
                long jD = this.c.d(od1Var, true, false, 4);
                if (jD == -2) {
                    jD = c(od1Var);
                }
                if (jD == -1) {
                    return false;
                }
                this.f = (int) jD;
                this.e = 1;
                i = 1;
            }
            if (i == 1) {
                this.g = this.c.d(od1Var, false, true, 8);
                this.e = 2;
            }
            int iE = this.d.e(this.f);
            if (iE != 0) {
                if (iE == 1) {
                    long position = od1Var.getPosition();
                    this.b.push(new it0$b(this.f, this.g + position, null));
                    this.d.h(this.f, position, this.g);
                    this.e = 0;
                    return true;
                }
                if (iE == 2) {
                    long j = this.g;
                    if (j <= 8) {
                        this.d.d(this.f, e(od1Var, (int) j));
                        this.e = 0;
                        return true;
                    }
                    throw rp3.createForMalformedContainer("Invalid integer size: " + this.g, null);
                }
                if (iE == 3) {
                    long j2 = this.g;
                    if (j2 <= 2147483647L) {
                        this.d.g(this.f, f(od1Var, (int) j2));
                        this.e = 0;
                        return true;
                    }
                    throw rp3.createForMalformedContainer("String element size: " + this.g, null);
                }
                if (iE == 4) {
                    this.d.c(this.f, (int) this.g, od1Var);
                    this.e = 0;
                    return true;
                }
                if (iE != 5) {
                    throw rp3.createForMalformedContainer("Invalid element type " + iE, null);
                }
                long j3 = this.g;
                if (j3 == 4 || j3 == 8) {
                    this.d.b(this.f, d(od1Var, (int) j3));
                    this.e = 0;
                    return true;
                }
                throw rp3.createForMalformedContainer("Invalid float size: " + this.g, null);
            }
            od1Var.m((int) this.g);
            this.e = 0;
        }
    }

    @Override // defpackage.a61
    public void b(z51 z51Var) {
        this.d = z51Var;
    }

    public final long c(od1 od1Var) {
        od1Var.g();
        while (true) {
            od1Var.o(this.a, 0, 4);
            int iC = n85.c(this.a[0]);
            if (iC != -1 && iC <= 4) {
                int iA = (int) n85.a(this.a, iC, false);
                if (this.d.f(iA)) {
                    od1Var.m(iC);
                    return iA;
                }
            }
            od1Var.m(1);
        }
    }

    public final double d(od1 od1Var, int i) {
        long jE = e(od1Var, i);
        return i == 4 ? Float.intBitsToFloat((int) jE) : Double.longBitsToDouble(jE);
    }

    public final long e(od1 od1Var, int i) {
        od1Var.readFully(this.a, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | ((long) (this.a[i2] & Command.INFO_MAX_PACKET_SIZE));
        }
        return j;
    }

    @Override // defpackage.a61
    public void reset() {
        this.e = 0;
        this.b.clear();
        this.c.e();
    }
}
