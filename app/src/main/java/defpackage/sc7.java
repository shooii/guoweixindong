package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class sc7 extends tb6 implements af6 {
    private static final sc7 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";

    static {
        sc7 sc7Var = new sc7();
        zzb = sc7Var;
        tb6.y(sc7.class, sc7Var);
    }

    public static /* synthetic */ sc7 F() {
        return zzb;
    }

    public static sc7 G() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003", new Object[]{"zzd", "zze", ga7.a, "zzf", "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new sc7();
        }
        if (i2 == 4) {
            return new h87(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String H() {
        return this.zzf;
    }

    public final String I() {
        return this.zzh;
    }

    public final String J() {
        return this.zzg;
    }

    public final int K() {
        int iA = ob7.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
