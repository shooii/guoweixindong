package defpackage;

import com.iflytek.sparkchain.utils.Encrypter;
import com.umeng.analytics.pro.bc;
import io.netty.channel.internal.ChannelUtils;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class h46 extends tb6 implements af6 {
    private static final h46 zzb;
    private byte zzA = 2;
    private int zzd;
    private int zze;
    private r86 zzf;
    private String zzg;
    private bx5 zzh;
    private int zzi;
    private z37 zzj;
    private sc7 zzk;
    private i66 zzl;
    private xx5 zzm;
    private iz5 zzn;
    private oy5 zzo;
    private hh7 zzp;
    private x07 zzq;
    private s67 zzr;
    private wq6 zzs;
    private hc6 zzt;
    private fc6 zzu;
    private String zzv;
    private hc6 zzw;
    private boolean zzx;
    private double zzy;
    private r86 zzz;

    static {
        h46 h46Var = new h46();
        zzb = h46Var;
        tb6.y(h46.class, h46Var);
    }

    public h46() {
        r86 r86Var = r86.zzb;
        this.zzf = r86Var;
        this.zzg = "";
        this.zzt = tb6.s();
        this.zzu = tb6.r();
        this.zzv = "";
        this.zzw = tb6.s();
        this.zzx = true;
        this.zzz = r86Var;
    }

    public static /* synthetic */ h46 I() {
        return zzb;
    }

    public static /* synthetic */ void W(h46 h46Var, int i, mx5 mx5Var) {
        mx5Var.getClass();
        hc6 hc6Var = h46Var.zzt;
        if (!hc6Var.e()) {
            h46Var.zzt = tb6.t(hc6Var);
        }
        h46Var.zzt.set(i, mx5Var);
    }

    @Override // defpackage.tb6
    public final Object E(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return Byte.valueOf(this.zzA);
        }
        if (i2 == 2) {
            return tb6.v(zzb, "\u0004\u0016\u0000\u0001\u0001\u0017\u0016\u0000\u0003\u000b\u0001ᴌ\u0000\u0002ᔊ\u0001\u0003ᔈ\u0002\u0004ᴌ\u0004\u0005ᐉ\u0005\u0006ဉ\u0006\u0007ဉ\u0007\bᐉ\b\tᐉ\t\nᐉ\n\u000bЛ\fဈ\u000f\rЛ\u000eည\u0012\u000fᐉ\u000b\u0010ဉ\f\u0011ဉ\r\u0012\u0016\u0013ဉ\u000e\u0014ဇ\u0010\u0015က\u0011\u0017ဉ\u0003", new Object[]{"zzd", "zze", r76.a, "zzf", "zzg", "zzi", md6.a, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzt", mx5.class, "zzv", "zzw", mx5.class, "zzz", "zzp", "zzq", "zzr", "zzu", "zzs", "zzx", "zzy", "zzh"});
        }
        if (i2 == 3) {
            return new h46();
        }
        if (i2 == 4) {
            return new x06(null);
        }
        if (i2 == 5) {
            return zzb;
        }
        this.zzA = obj == null ? (byte) 0 : (byte) 1;
        return null;
    }

    public final int F() {
        int iA = ug6.a(this.zzi);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }

    public final int G() {
        return this.zzt.size();
    }

    public final i66 H() {
        i66 i66Var = this.zzl;
        return i66Var == null ? i66.G() : i66Var;
    }

    public final x07 J() {
        x07 x07Var = this.zzq;
        return x07Var == null ? x07.I() : x07Var;
    }

    public final z37 K() {
        z37 z37Var = this.zzj;
        return z37Var == null ? z37.H() : z37Var;
    }

    public final s67 L() {
        s67 s67Var = this.zzr;
        return s67Var == null ? s67.G() : s67Var;
    }

    public final sc7 M() {
        sc7 sc7Var = this.zzk;
        return sc7Var == null ? sc7.G() : sc7Var;
    }

    public final hh7 N() {
        hh7 hh7Var = this.zzp;
        return hh7Var == null ? hh7.I() : hh7Var;
    }

    public final xx5 O() {
        xx5 xx5Var = this.zzm;
        return xx5Var == null ? xx5.G() : xx5Var;
    }

    public final oy5 P() {
        oy5 oy5Var = this.zzo;
        return oy5Var == null ? oy5.G() : oy5Var;
    }

    public final iz5 Q() {
        iz5 iz5Var = this.zzn;
        return iz5Var == null ? iz5.G() : iz5Var;
    }

    public final r86 R() {
        return this.zzf;
    }

    public final String U() {
        return this.zzg;
    }

    public final List V() {
        return this.zzt;
    }

    public final boolean X() {
        return (this.zzd & ChannelUtils.MAX_BYTES_PER_GATHERING_WRITE_ATTEMPTED_LOW_THRESHOLD) != 0;
    }

    public final boolean Y() {
        return (this.zzd & 32) != 0;
    }

    public final boolean Z() {
        return (this.zzd & 8192) != 0;
    }

    public final boolean a0() {
        return (this.zzd & 64) != 0;
    }

    public final boolean b0() {
        return (this.zzd & 2048) != 0;
    }

    public final boolean c0() {
        return (this.zzd & bc.d) != 0;
    }

    public final boolean d0() {
        return (this.zzd & bc.e) != 0;
    }

    public final boolean e0() {
        return (this.zzd & Encrypter.BUFFER_SIZE) != 0;
    }

    public final boolean f0() {
        return (this.zzd & 512) != 0;
    }

    public final int g0() {
        int iA = db6.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
