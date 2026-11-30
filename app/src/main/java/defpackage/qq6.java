package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class qq6 extends tb6 implements af6 {
    private static final qq6 zzb;
    private int zzd;
    private int zzg;
    private jb7 zzh;
    private t37 zzi;
    private jt6 zzj;
    private int zzk;
    private byte zzm = 2;
    private int zze = 17;
    private hc6 zzf = tb6.s();
    private hc6 zzl = tb6.s();

    static {
        qq6 qq6Var = new qq6();
        zzb = qq6Var;
        tb6.y(qq6.class, qq6Var);
    }

    public static /* synthetic */ qq6 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\b\u0000\u0001\u0001\u000f\b\u0000\u0002\u0004\u0001᠌\u0000\u0003Л\u0004င\u0001\u0005ᐉ\u0002\u0006ᐉ\u0003\u0007င\u0005\b\u001b\u000fᐉ\u0004", new Object[]{"zzd", "zze", hn6.a, "zzf", vx5.class, "zzg", "zzh", "zzi", "zzk", "zzl", my5.class, "zzj"});
        }
        if (i2 == 3) {
            return new qq6();
        }
        if (i2 == 4) {
            return new wj6(null);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzm = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
