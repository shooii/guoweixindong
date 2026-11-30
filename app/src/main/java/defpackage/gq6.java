package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class gq6 extends tb6 implements af6 {
    private static final gq6 zzb;
    private int zzd;
    private int zze;
    private int zzf = 100;
    private int zzg;

    static {
        gq6 gq6Var = new gq6();
        zzb = gq6Var;
        tb6.y(gq6.class, gq6Var);
    }

    public static /* synthetic */ gq6 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002င\u0001\u0003င\u0002", new Object[]{"zzd", "zze", aq6.a, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new gq6();
        }
        if (i2 == 4) {
            return new dq6(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
