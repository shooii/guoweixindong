package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class fp6 extends tb6 implements af6 {
    private static final fp6 zzb;
    private int zzd;
    private boolean zze;
    private int zzf;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private boolean zzg = true;
    private String zzl = "";
    private String zzm = "";

    static {
        fp6 fp6Var = new fp6();
        zzb = fp6Var;
        tb6.y(fp6.class, fp6Var);
    }

    public static /* synthetic */ fp6 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            bc6 bc6Var = lp6.a;
            bc6 bc6Var2 = zo6.a;
            bc6 bc6Var3 = ip6.a;
            return tb6.v(zzb, "\u0001\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဇ\u0000\u0002᠌\u0001\u0003ဇ\u0002\u0004᠌\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007᠌\u0006\bဈ\u0007\tဈ\b", new Object[]{"zzd", "zze", "zzf", bc6Var, "zzg", "zzh", bc6Var2, "zzi", bc6Var3, "zzj", bc6Var3, "zzk", bc6Var3, "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new fp6();
        }
        if (i2 == 4) {
            return new cp6(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
