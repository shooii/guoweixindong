package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class fd6 extends tb6 implements af6 {
    private static final fd6 zzb;
    private int zzd;
    private jt6 zzi;
    private fd6 zzj;
    private ef7 zzk;
    private byte zzl = 2;
    private String zze = "";
    private hc6 zzf = tb6.s();
    private hc6 zzg = tb6.s();
    private hc6 zzh = tb6.s();

    static {
        fd6 fd6Var = new fd6();
        zzb = fd6Var;
        tb6.y(fd6.class, fd6Var);
        tb6.l(jt6.H(), fd6Var, fd6Var, null, 12208774, uk6.zzk, fd6.class);
    }

    public static /* synthetic */ fd6 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzl);
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0007\u0000\u0001\u0002Ǵ\u0007\u0000\u0003\u0004\u0002Л\u0005Л\u0006\u001b\bᐉ\u0001\nဈ\u0000\u000bᐉ\u0002Ǵဉ\u0003", new Object[]{"zzd", "zzf", qq6.class, "zzh", qq6.class, "zzg", ty6.class, "zzi", "zze", "zzj", "zzk"});
        }
        if (i2 == 3) {
            return new fd6();
        }
        if (i2 == 4) {
            return new za6(null);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzl = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }
}
