package defpackage;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class co5 extends xn5 implements Serializable {
    public int j;
    public int k;
    public int l;
    public int m;

    public co5() {
        this.j = 0;
        this.k = 0;
        this.l = Integer.MAX_VALUE;
        this.m = Integer.MAX_VALUE;
    }

    @Override // defpackage.xn5
    public final xn5 a() {
        co5 co5Var = new co5(this.h, this.i);
        co5Var.a(this);
        co5Var.j = this.j;
        co5Var.k = this.k;
        co5Var.l = this.l;
        co5Var.m = this.m;
        return co5Var;
    }

    @Override // defpackage.xn5
    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        return a();
    }

    @Override // defpackage.xn5
    public final String toString() {
        return "AmapCellWcdma{lac=" + this.j + ", cid=" + this.k + ", psc=" + this.l + ", uarfcn=" + this.m + ", mcc='" + this.a + "', mnc='" + this.b + "', signalStrength=" + this.c + ", asuLevel=" + this.d + ", lastUpdateSystemMills=" + this.e + ", lastUpdateUtcMills=" + this.f + ", age=" + this.g + ", main=" + this.h + ", newApi=" + this.i + '}';
    }

    public co5(boolean z, boolean z2) {
        super(z, z2);
        this.j = 0;
        this.k = 0;
        this.l = Integer.MAX_VALUE;
        this.m = Integer.MAX_VALUE;
    }
}
