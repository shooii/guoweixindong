package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class xp6 extends tb6 implements af6 {
    private static final xp6 zzb;
    private int zzd;
    private boolean zzf;
    private int zzg;
    private boolean zzj;
    private int zzm;
    private int zzn;
    private boolean zzo;
    private int zze = -1;
    private r86 zzh = r86.zzb;
    private String zzi = "";
    private boolean zzk = true;
    private boolean zzl = true;

    static {
        xp6 xp6Var = new xp6();
        zzb = xp6Var;
        tb6.y(xp6.class, xp6Var);
    }

    public static /* synthetic */ xp6 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            bc6 bc6Var = rp6.a;
            bc6 bc6Var2 = up6.a;
            return tb6.v(zzb, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0000\u0000\u0001င\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ည\u0003\u0005ဈ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bဇ\u0007\t᠌\b\n᠌\t\u000bဇ\n", new Object[]{"zzd", "zze", "zzf", "zzg", bc6Var, "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", bc6Var2, "zzn", bc6Var2, "zzo"});
        }
        if (i2 == 3) {
            return new xp6();
        }
        if (i2 == 4) {
            return new op6(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
