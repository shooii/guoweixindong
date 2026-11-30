package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class yn5 extends xn5 implements Serializable {
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;

    public yn5() {
        this.j = 0;
        this.k = 0;
        this.l = 0;
    }

    @Override // defpackage.xn5
    public final xn5 a() {
        yn5 yn5Var = new yn5(this.h, this.i);
        yn5Var.a(this);
        yn5Var.j = this.j;
        yn5Var.k = this.k;
        yn5Var.l = this.l;
        yn5Var.m = this.m;
        yn5Var.n = this.n;
        return yn5Var;
    }

    @Override // defpackage.xn5
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        return a();
    }

    @Override // defpackage.xn5
    public final String toString() {
        return "AmapCellCdma{sid=" + this.j + ", nid=" + this.k + ", bid=" + this.l + ", latitude=" + this.m + ", longitude=" + this.n + ", mcc='" + this.a + "', mnc='" + this.b + "', signalStrength=" + this.c + ", asuLevel=" + this.d + ", lastUpdateSystemMills=" + this.e + ", lastUpdateUtcMills=" + this.f + ", age=" + this.g + ", main=" + this.h + ", newApi=" + this.i + '}';
    }

    public yn5(boolean z, boolean z2) {
        super(z, z2);
        this.j = 0;
        this.k = 0;
        this.l = 0;
    }
}
