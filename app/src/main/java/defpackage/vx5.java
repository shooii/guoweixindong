package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class vx5 extends tb6 implements af6 {
    private static final vx5 zzb;
    private int zzd;
    private ef7 zzj;
    private jt6 zzk;
    private byte zzl = 2;
    private String zze = "";
    private String zzf = "";
    private fc6 zzg = tb6.r();
    private String zzh = "";
    private String zzi = "";

    static {
        vx5 vx5Var = new vx5();
        zzb = vx5Var;
        tb6.y(vx5.class, vx5Var);
        tb6.l(jt6.H(), vx5Var, vx5Var, null, 308676116, uk6.zzk, vx5.class);
    }

    public static /* synthetic */ vx5 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzl);
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0007\u0000\u0001\u0001Ǵ\u0007\u0000\u0001\u0002\u0001ᔈ\u0000\u0002ဈ\u0001\u0003ࠞ\u0005ဈ\u0002\u0006ဈ\u0003\u000fᐉ\u0005Ǵဉ\u0004", new Object[]{"zzd", "zze", "zzf", "zzg", px5.a, "zzh", "zzi", "zzk", "zzj"});
        }
        if (i2 == 3) {
            return new vx5();
        }
        if (i2 == 4) {
            return new kx5(null);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzl = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
