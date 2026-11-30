package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class hd6 extends tb6 implements af6 {
    private static final hd6 zzb;
    private hc6 zzd = tb6.s();

    static {
        hd6 hd6Var = new hd6();
        zzb = hd6Var;
        tb6.y(hd6.class, hd6Var);
    }

    public static bb6 F() {
        return (bb6) zzb.j();
    }

    public static /* synthetic */ hd6 G() {
        return zzb;
    }

    public static /* synthetic */ void H(hd6 hd6Var, o46 o46Var) {
        o46Var.getClass();
        hc6 hc6Var = hd6Var.zzd;
        if (!hc6Var.e()) {
            hd6Var.zzd = tb6.t(hc6Var);
        }
        hd6Var.zzd.add(o46Var);
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", o46.class});
        }
        if (i2 == 3) {
            return new hd6();
        }
        if (i2 == 4) {
            return new bb6(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
