package defpackage;

import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class jt2$a {
    public final nt2 a;
    public final MediaFormat b;
    public final zr1 c;
    public final Surface d;
    public final MediaCrypto e;
    public final lp2 f;

    public jt2$a(nt2 nt2Var, MediaFormat mediaFormat, zr1 zr1Var, Surface surface, MediaCrypto mediaCrypto, lp2 lp2Var) {
        this.a = nt2Var;
        this.b = mediaFormat;
        this.c = zr1Var;
        this.d = surface;
        this.e = mediaCrypto;
        this.f = lp2Var;
    }

    public static jt2$a a(nt2 nt2Var, MediaFormat mediaFormat, zr1 zr1Var, MediaCrypto mediaCrypto, lp2 lp2Var) {
        return new jt2$a(nt2Var, mediaFormat, zr1Var, null, mediaCrypto, lp2Var);
    }

    public static jt2$a b(nt2 nt2Var, MediaFormat mediaFormat, zr1 zr1Var, Surface surface, MediaCrypto mediaCrypto) {
        return new jt2$a(nt2Var, mediaFormat, zr1Var, surface, mediaCrypto, null);
    }
}
