package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class q56 extends tb6 implements af6 {
    private static final q56 zzb;
    private int zzd;
    private int zze;
    private fd6 zzg;
    private byte zzh = 2;
    private hc6 zzf = tb6.s();

    static {
        q56 q56Var = new q56();
        zzb = q56Var;
        tb6.y(q56.class, q56Var);
    }

    public static /* synthetic */ q56 F() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzh);
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0001\u0001᠌\u0000\u0002\u001a\u0003ᐉ\u0001", new Object[]{"zzd", "zze", k56.a, "zzf", "zzg"});
        }
        if (i2 == 3) {
            return new q56();
        }
        if (i2 == 4) {
            return new h56(null);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzh = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final List G() {
        return this.zzf;
    }

    public final int H() {
        int iA = n56.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
