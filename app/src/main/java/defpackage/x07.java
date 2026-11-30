package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class x07 extends tb6 implements af6 {
    private static final x07 zzb;
    private int zzd;
    private String zze = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private ew6 zzj;
    private ew6 zzk;

    static {
        x07 x07Var = new x07();
        zzb = x07Var;
        tb6.y(x07.class, x07Var);
    }

    public static /* synthetic */ x07 H() {
        return zzb;
    }

    public static x07 I() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဉ\u0005\u0007ဉ\u0006", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new x07();
        }
        if (i2 == 4) {
            return new py6(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final ew6 F() {
        ew6 ew6Var = this.zzk;
        return ew6Var == null ? ew6.M() : ew6Var;
    }

    public final ew6 G() {
        ew6 ew6Var = this.zzj;
        return ew6Var == null ? ew6.M() : ew6Var;
    }

    public final String J() {
        return this.zzf;
    }

    public final String K() {
        return this.zzg;
    }

    public final String L() {
        return this.zzh;
    }

    public final String M() {
        return this.zzi;
    }

    public final String N() {
        return this.zze;
    }
}
