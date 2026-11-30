package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class o46 extends tb6 implements af6 {
    private static final o46 zzb;
    private int zzd;
    private dc6 zze = tb6.p();
    private dc6 zzf = tb6.p();
    private int zzg;
    private int zzh;
    private int zzi;
    private int zzj;

    static {
        o46 o46Var = new o46();
        zzb = o46Var;
        tb6.y(o46.class, o46Var);
    }

    public static s06 F() {
        return (s06) zzb.j();
    }

    public static /* synthetic */ o46 G() {
        return zzb;
    }

    public static /* synthetic */ void H(o46 o46Var, int i) {
        o46Var.zzd |= 2;
        o46Var.zzh = i;
    }

    public static /* synthetic */ void I(o46 o46Var, float f) {
        dc6 dc6Var = o46Var.zze;
        if (!dc6Var.e()) {
            o46Var.zze = tb6.q(dc6Var);
        }
        o46Var.zze.l(f);
    }

    public static /* synthetic */ void J(o46 o46Var, float f) {
        dc6 dc6Var = o46Var.zzf;
        if (!dc6Var.e()) {
            o46Var.zzf = tb6.q(dc6Var);
        }
        o46Var.zzf.l(f);
    }

    public static /* synthetic */ void K(o46 o46Var, int i) {
        o46Var.zzd |= 1;
        o46Var.zzg = i;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0002\u0000\u0001\u0013\u0002\u0013\u0003ဋ\u0000\u0004ဋ\u0001\u0005ဋ\u0002\u0006ဋ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new o46();
        }
        if (i2 == 4) {
            return new s06(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
