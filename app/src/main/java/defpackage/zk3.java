package defpackage;

import com.bluetrum.utils.BluetoothUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zk3 {
    public int a;
    public int b;
    public long c;
    public long d;
    public long e;
    public long f;
    public int g;
    public int h;
    public int i;
    public final int[] j = new int[BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA];
    public final op3 k = new op3(BluetoothUtils.DATA_TYPE_MANUFACTURER_SPECIFIC_DATA);

    public boolean a(od1 od1Var, boolean z) throws rp3 {
        b();
        this.k.b0(27);
        if (!qd1.c(od1Var, this.k.f(), 0, 27, z) || this.k.S() != 1332176723) {
            return false;
        }
        int iQ = this.k.Q();
        this.a = iQ;
        if (iQ != 0) {
            if (z) {
                return false;
            }
            throw rp3.createForUnsupportedContainerFeature("unsupported bit stream revision");
        }
        this.b = this.k.Q();
        this.c = this.k.E();
        this.d = this.k.G();
        this.e = this.k.G();
        this.f = this.k.G();
        int iQ2 = this.k.Q();
        this.g = iQ2;
        this.h = iQ2 + 27;
        this.k.b0(iQ2);
        if (!qd1.c(od1Var, this.k.f(), 0, this.g, z)) {
            return false;
        }
        for (int i = 0; i < this.g; i++) {
            this.j[i] = this.k.Q();
            this.i += this.j[i];
        }
        return true;
    }

    public void b() {
        this.a = 0;
        this.b = 0;
        this.c = 0L;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = 0;
        this.h = 0;
        this.i = 0;
    }

    public boolean c(od1 od1Var) {
        return d(od1Var, -1L);
    }

    public boolean d(od1 od1Var, long j) {
        fw3.d(od1Var.getPosition() == od1Var.j());
        this.k.b0(4);
        while (true) {
            if ((j != -1 && od1Var.getPosition() + 4 >= j) || !qd1.c(od1Var, this.k.f(), 0, 4, true)) {
                break;
            }
            this.k.f0(0);
            if (this.k.S() == 1332176723) {
                od1Var.g();
                return true;
            }
            od1Var.m(1);
        }
        do {
            if (j != -1 && od1Var.getPosition() >= j) {
                break;
            }
        } while (od1Var.b(1) != -1);
        return false;
    }
}
