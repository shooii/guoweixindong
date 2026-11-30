package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class bo5 extends xn5 implements Serializable {
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;

    public bo5(boolean z) {
        super(z, true);
        this.j = 0;
        this.k = 0;
        this.l = Integer.MAX_VALUE;
        this.m = Integer.MAX_VALUE;
        this.n = Integer.MAX_VALUE;
    }

    @Override // defpackage.xn5
    public final xn5 a() {
        bo5 bo5Var = new bo5(this.h);
        bo5Var.a(this);
        bo5Var.j = this.j;
        bo5Var.k = this.k;
        bo5Var.l = this.l;
        bo5Var.m = this.m;
        bo5Var.n = this.n;
        return bo5Var;
    }

    @Override // defpackage.xn5
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        return a();
    }

    @Override // defpackage.xn5
    public final String toString() {
        return "AmapCellLte{tac=" + this.j + ", ci=" + this.k + ", pci=" + this.l + ", earfcn=" + this.m + ", timingAdvance=" + this.n + ", mcc='" + this.a + "', mnc='" + this.b + "', signalStrength=" + this.c + ", asuLevel=" + this.d + ", lastUpdateSystemMills=" + this.e + ", lastUpdateUtcMills=" + this.f + ", age=" + this.g + ", main=" + this.h + ", newApi=" + this.i + '}';
    }

    public bo5() {
        this.j = 0;
        this.k = 0;
        this.l = Integer.MAX_VALUE;
        this.m = Integer.MAX_VALUE;
        this.n = Integer.MAX_VALUE;
    }
}
