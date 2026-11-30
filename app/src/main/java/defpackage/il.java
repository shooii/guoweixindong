package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class il implements fl {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    public il(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
    }

    public static il c(op3 op3Var) {
        int iD = op3Var.D();
        op3Var.g0(12);
        int iD2 = op3Var.D();
        int iD3 = op3Var.D();
        int iD4 = op3Var.D();
        op3Var.g0(4);
        int iD5 = op3Var.D();
        int iD6 = op3Var.D();
        op3Var.g0(4);
        return new il(iD, iD2, iD3, iD4, iD5, iD6, op3Var.D());
    }

    public long a() {
        return f85.Y0(this.e, ((long) this.c) * 1000000, this.d);
    }

    public int b() {
        int i = this.a;
        if (i == 1935960438) {
            return 2;
        }
        if (i == 1935963489) {
            return 1;
        }
        if (i == 1937012852) {
            return 3;
        }
        nn2.h("AviStreamHeaderChunk", "Found unsupported streamType fourCC: " + Integer.toHexString(this.a));
        return -1;
    }

    @Override // defpackage.fl
    public int getType() {
        return 1752331379;
    }
}
