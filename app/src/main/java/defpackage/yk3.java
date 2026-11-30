package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yk3 {
    public final zk3 a = new zk3();
    public final op3 b = new op3(new byte[65025], 0);
    public int c = -1;
    public int d;
    public boolean e;

    public final int a(int i) {
        int i2;
        int i3 = 0;
        this.d = 0;
        do {
            int i4 = this.d;
            int i5 = i + i4;
            zk3 zk3Var = this.a;
            if (i5 >= zk3Var.g) {
                break;
            }
            int[] iArr = zk3Var.j;
            this.d = i4 + 1;
            i2 = iArr[i4 + i];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public zk3 b() {
        return this.a;
    }

    public op3 c() {
        return this.b;
    }

    public boolean d(od1 od1Var) {
        fw3.s(od1Var != null);
        if (this.e) {
            this.e = false;
            this.b.b0(0);
        }
        while (!this.e) {
            int i = this.c;
            if (i < 0) {
                if (!this.a.c(od1Var) || !this.a.a(od1Var, true)) {
                    return false;
                }
                zk3 zk3Var = this.a;
                int iA = zk3Var.h;
                if ((zk3Var.b & 1) == 1 && this.b.j() == 0) {
                    iA += a(0);
                    i = this.d;
                } else {
                    i = 0;
                }
                if (!qd1.f(od1Var, iA)) {
                    return false;
                }
                this.c = i;
            }
            int iA2 = a(i);
            int i2 = this.c + this.d;
            if (iA2 > 0) {
                op3 op3Var = this.b;
                op3Var.d(op3Var.j() + iA2);
                if (!qd1.e(od1Var, this.b.f(), this.b.j(), iA2)) {
                    return false;
                }
                op3 op3Var2 = this.b;
                op3Var2.e0(op3Var2.j() + iA2);
                this.e = this.a.j[i2 + (-1)] != 255;
            }
            if (i2 == this.a.g) {
                i2 = -1;
            }
            this.c = i2;
        }
        return true;
    }

    public void e() {
        this.a.b();
        this.b.b0(0);
        this.c = -1;
        this.e = false;
    }

    public void f() {
        if (this.b.f().length == 65025) {
            return;
        }
        op3 op3Var = this.b;
        op3Var.d0(Arrays.copyOf(op3Var.f(), Math.max(65025, this.b.j())), this.b.j());
    }
}
