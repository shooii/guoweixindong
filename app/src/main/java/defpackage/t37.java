package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class t37 extends tb6 implements af6 {
    private static final t37 zzb;
    private int zzd;
    private jt6 zzj;
    private byte zzk = 2;
    private fc6 zze = tb6.r();
    private dc6 zzf = tb6.p();
    private boolean zzg = true;
    private String zzh = "";
    private String zzi = "";

    static {
        t37 t37Var = new t37();
        zzb = t37Var;
        tb6.y(t37.class, t37Var);
    }

    public static /* synthetic */ t37 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzk);
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0006\u0000\u0001\u0001\u000f\u0006\u0000\u0002\u0001\u0001\u0016\u0002\u0013\u0003ဇ\u0000\u0004ဈ\u0001\u0005ဈ\u0002\u000fᐉ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj"});
        }
        if (i2 == 3) {
            return new t37();
        }
        if (i2 == 4) {
            return new j27(null);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzk = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
