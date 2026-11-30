package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class z37 extends tb6 implements af6 {
    private static final z37 zzb;
    private int zzd;
    private w56 zze;
    private byte zzm = 2;
    private String zzf = "";
    private String zzg = "";
    private hc6 zzh = tb6.s();
    private hc6 zzi = tb6.s();
    private hc6 zzj = tb6.s();
    private hc6 zzk = tb6.s();
    private String zzl = "";

    static {
        z37 z37Var = new z37();
        zzb = z37Var;
        tb6.y(z37.class, z37Var);
    }

    public static /* synthetic */ z37 G() {
        return zzb;
    }

    public static z37 H() {
        return zzb;
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzm);
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0004\u0001\u0001ဉ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004\u001b\u0005\u001b\u0006\u001a\u0007Л\bဈ\u0003", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", i66.class, "zzi", sc7.class, "zzj", "zzk", q56.class, "zzl"});
        }
        if (i2 == 3) {
            return new z37();
        }
        if (i2 == 4) {
            return new p27(null);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzm = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final w56 F() {
        w56 w56Var = this.zze;
        return w56Var == null ? w56.G() : w56Var;
    }

    public final String I() {
        return this.zzf;
    }

    public final String J() {
        return this.zzg;
    }

    public final List K() {
        return this.zzk;
    }

    public final List L() {
        return this.zzi;
    }

    public final List M() {
        return this.zzh;
    }

    public final List N() {
        return this.zzj;
    }
}
