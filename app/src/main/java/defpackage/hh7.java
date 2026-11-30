package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class hh7 extends tb6 implements af6 {
    private static final hh7 zzb;
    private int zzd;
    private double zze;
    private double zzf;
    private byte zzg = 2;

    static {
        hh7 hh7Var = new hh7();
        zzb = hh7Var;
        tb6.y(hh7.class, hh7Var);
    }

    public static /* synthetic */ hh7 H() {
        return zzb;
    }

    public static hh7 I() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzg);
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0002\u0001ᔀ\u0000\u0002ᔀ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new hh7();
        }
        if (i2 == 4) {
            return new fg7(null);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzg = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final double F() {
        return this.zze;
    }

    public final double G() {
        return this.zzf;
    }
}
