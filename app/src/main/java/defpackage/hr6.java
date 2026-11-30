package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class hr6 extends tb6 implements af6 {
    private static final hr6 zzb;
    private int zzd;
    private hc6 zze = tb6.s();
    private nr6 zzf;
    private pl6 zzg;

    static {
        hr6 hr6Var = new hr6();
        zzb = hr6Var;
        tb6.y(hr6.class, hr6Var);
    }

    public static /* synthetic */ hr6 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000\u0003ဉ\u0001", new Object[]{"zzd", "zze", rs6.class, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new hr6();
        }
        if (i2 == 4) {
            return new er6(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
