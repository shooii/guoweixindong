package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class g57 extends tb6 implements af6 {
    private static final g57 zzb;
    private hc6 zzd = tb6.s();
    private hc6 zze = tb6.s();

    static {
        g57 g57Var = new g57();
        zzb = g57Var;
        tb6.y(g57.class, g57Var);
    }

    public static /* synthetic */ g57 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0002\u0000\u0001\u001b\u0002\u001b", new Object[]{"zzd", e17.class, "zze", e17.class});
        }
        if (i2 == 3) {
            return new g57();
        }
        if (i2 == 4) {
            return new w37(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
