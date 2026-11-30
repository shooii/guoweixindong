package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class i66 extends tb6 implements af6 {
    private static final i66 zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        i66 i66Var = new i66();
        zzb = i66Var;
        tb6.y(i66.class, i66Var);
    }

    public static /* synthetic */ i66 F() {
        return zzb;
    }

    public static i66 G() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", c66.a, "zzf"});
        }
        if (i2 == 3) {
            return new i66();
        }
        if (i2 == 4) {
            return new z56(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }

    public final String H() {
        return this.zzf;
    }

    public final int I() {
        int iA = f66.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
