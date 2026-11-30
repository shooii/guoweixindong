package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class wo6 extends tb6 implements af6 {
    private static final wo6 zzb;
    private int zzd;
    private boolean zze;
    private boolean zzf;

    static {
        wo6 wo6Var = new wo6();
        zzb = wo6Var;
        tb6.y(wo6.class, wo6Var);
    }

    public static /* synthetic */ wo6 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0002\u0000\u0001\u0005\u0006\u0002\u0000\u0000\u0000\u0005ဇ\u0000\u0006ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new wo6();
        }
        if (i2 == 4) {
            return new to6(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
