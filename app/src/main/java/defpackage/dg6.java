package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class dg6 extends q76 {
    public final zg6 a;
    public f86 b = a();
    public final /* synthetic */ fh6 c;

    public dg6(fh6 fh6Var) {
        this.c = fh6Var;
        this.a = new zg6(fh6Var, null);
    }

    public final f86 a() {
        zg6 zg6Var = this.a;
        if (zg6Var.hasNext()) {
            return zg6Var.a().zzq();
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // defpackage.f86
    public final byte zza() {
        f86 f86Var = this.b;
        if (f86Var == null) {
            gv.a();
            return (byte) 0;
        }
        byte bZza = f86Var.zza();
        if (!this.b.hasNext()) {
            this.b = a();
        }
        return bZza;
    }
}
