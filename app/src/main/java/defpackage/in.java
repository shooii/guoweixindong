package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class in extends tb6 implements af6 {
    private static final in zzb;
    private int zzd;
    private int zzf;
    private byte zzi = 2;
    private hc6 zze = tb6.s();
    private String zzg = "";
    private r86 zzh = r86.zzb;

    static {
        in inVar = new in();
        zzb = inVar;
        tb6.y(in.class, inVar);
    }

    public static /* synthetic */ in F() {
        return zzb;
    }

    public static in G(byte[] bArr, da6 da6Var) {
        return (in) tb6.o(zzb, bArr, da6Var);
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzi);
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0002\u0001Л\u0002ᴌ\u0000\u0003ဈ\u0001\u0004ည\u0002", new Object[]{"zzd", "zze", h46.class, "zzf", dy5.a, "zzg", "zzh"});
        }
        if (i2 == 3) {
            return new in();
        }
        if (i2 == 4) {
            return new dk6(null);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzi = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final List H() {
        return this.zze;
    }
}
