package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class iz5 extends tb6 implements af6 {
    private static final iz5 zzb;
    private int zzd;
    private int zzf;
    private boolean zzh;
    private byte zzi = 2;
    private String zze = "";
    private String zzg = "";

    static {
        iz5 iz5Var = new iz5();
        zzb = iz5Var;
        tb6.y(iz5.class, iz5Var);
    }

    public static /* synthetic */ iz5 F() {
        return zzb;
    }

    public static iz5 G() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0001\u0001ᔈ\u0000\u0002᠌\u0001\u0003ဈ\u0002\u0004ဇ\u0003", new Object[]{"zzd", "zze", "zzf", yy5.a, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new iz5();
        }
        if (i2 == 4) {
            return new ty5(null);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzi = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final String H() {
        return this.zzg;
    }

    public final String I() {
        return this.zze;
    }

    public final int J() {
        int iA = dz5.a(this.zzf);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
