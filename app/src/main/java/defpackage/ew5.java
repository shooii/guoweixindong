package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ew5 extends tb6 implements af6 {
    private static final ew5 zzb;
    private int zzd;
    private yw5 zze;
    private boolean zzf;

    static {
        ew5 ew5Var = new ew5();
        zzb = ew5Var;
        tb6.y(ew5.class, ew5Var);
    }

    public static /* synthetic */ ew5 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new ew5();
        }
        if (i2 == 4) {
            return new eh7(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
