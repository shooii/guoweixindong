package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class gh7 extends tb6 implements af6 {
    private static final gh7 zzb;

    static {
        gh7 gh7Var = new gh7();
        zzb = gh7Var;
        tb6.y(gh7.class, gh7Var);
    }

    public static /* synthetic */ gh7 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0000", null);
        }
        if (i2 == 3) {
            return new gh7();
        }
        if (i2 == 4) {
            return new eg7(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
