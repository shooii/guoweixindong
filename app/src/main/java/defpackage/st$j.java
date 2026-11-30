package defpackage;

import com.bluetrum.utils.BluetoothUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class st$j implements st$f {
    public final op3 a;
    public final int b;
    public final int c;
    public int d;
    public int e;

    public st$j(f23$c f23_c) {
        op3 op3Var = f23_c.b;
        this.a = op3Var;
        op3Var.f0(12);
        this.c = op3Var.U() & BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA;
        this.b = op3Var.U();
    }

    @Override // defpackage.st$f
    public int a() {
        int i = this.c;
        if (i == 8) {
            return this.a.Q();
        }
        if (i == 16) {
            return this.a.Y();
        }
        int i2 = this.d;
        this.d = i2 + 1;
        if (i2 % 2 != 0) {
            return this.e & 15;
        }
        int iQ = this.a.Q();
        this.e = iQ;
        return (iQ & 240) >> 4;
    }

    @Override // defpackage.st$f
    public int b() {
        return -1;
    }

    @Override // defpackage.st$f
    public int c() {
        return this.b;
    }
}
