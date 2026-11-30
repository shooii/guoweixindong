package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class tw5 extends tb6 implements af6 {
    private static final tw5 zzb;
    private int zzd;
    private String zze = "";
    private r86 zzf;
    private String zzg;
    private r86 zzh;
    private float zzi;
    private float zzj;
    private float zzk;
    private float zzl;
    private int zzm;

    static {
        tw5 tw5Var = new tw5();
        zzb = tw5Var;
        tb6.y(tw5.class, tw5Var);
    }

    public tw5() {
        r86 r86Var = r86.zzb;
        this.zzf = r86Var;
        this.zzg = "";
        this.zzh = r86Var;
        this.zzi = 0.25f;
        this.zzj = 0.25f;
        this.zzk = 0.5f;
        this.zzl = 0.85f;
        this.zzm = 1;
    }

    public static mw5 F() {
        return (mw5) zzb.j();
    }

    public static /* synthetic */ tw5 G() {
        return zzb;
    }

    public static /* synthetic */ void H(tw5 tw5Var, r86 r86Var) {
        r86Var.getClass();
        tw5Var.zzd |= 2;
        tw5Var.zzf = r86Var;
    }

    public static /* synthetic */ void I(tw5 tw5Var, r86 r86Var) {
        r86Var.getClass();
        tw5Var.zzd |= 8;
        tw5Var.zzh = r86Var;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0004\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဈ\u0002\u0004ည\u0003\u0005ခ\u0004\u0006ခ\u0005\u0007ခ\u0006\bခ\u0007\tင\b", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
        }
        if (i2 == 3) {
            return new tw5();
        }
        if (i2 == 4) {
            return new mw5(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
