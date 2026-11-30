package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ef7 extends tb6 implements af6 {
    private static final ef7 zzb;
    private int zzd;
    private ew5 zze;

    static {
        ef7 ef7Var = new ef7();
        zzb = ef7Var;
        tb6.y(ef7.class, ef7Var);
    }

    public static /* synthetic */ ef7 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0001\u0000\u0001\u000f\u000f\u0001\u0000\u0000\u0000\u000fဉ\u0000", new Object[]{"zzd", "zze"});
        }
        if (i2 == 3) {
            return new ef7();
        }
        if (i2 == 4) {
            return new wd7(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
