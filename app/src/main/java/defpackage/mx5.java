package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class mx5 extends tb6 implements af6 {
    private static final mx5 zzb;
    private int zzd;
    private int zze;
    private int zzf;
    private byte zzg = 2;

    static {
        mx5 mx5Var = new mx5();
        zzb = mx5Var;
        tb6.y(mx5.class, mx5Var);
    }

    public static hx5 H() {
        return (hx5) zzb.j();
    }

    public static /* synthetic */ mx5 I() {
        return zzb;
    }

    public static /* synthetic */ void J(mx5 mx5Var, int i) {
        mx5Var.zzd |= 1;
        mx5Var.zze = i;
    }

    public static /* synthetic */ void K(mx5 mx5Var, int i) {
        mx5Var.zzd |= 2;
        mx5Var.zzf = i;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔄ\u0000\u0002ᔄ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new mx5();
        }
        if (i2 == 4) {
            return new hx5(null);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzg = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int F() {
        return this.zze;
    }

    public final int G() {
        return this.zzf;
    }
}
