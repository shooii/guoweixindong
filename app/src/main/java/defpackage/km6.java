package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class km6 extends tb6 implements af6 {
    private static final km6 zzb;
    private int zzd;
    private String zze = "";
    private int zzf = 1;
    private boolean zzg;
    private int zzh;

    static {
        km6 km6Var = new km6();
        zzb = km6Var;
        tb6.y(km6.class, km6Var);
    }

    public static /* synthetic */ km6 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004င\u0003", new Object[]{"zzd", "zze", "zzf", hm6.a, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new km6();
        }
        if (i2 == 4) {
            return new em6(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
