package defpackage;

import android.media.MediaCodec;
import android.os.Build$VERSION;
import android.os.HandlerThread;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class we$b implements jt2$b {
    public final mr4 b;
    public final mr4 c;
    public boolean d;

    public we$b(int i) {
        this(new xe(i), new ye(i));
    }

    public static /* synthetic */ HandlerThread c(int i) {
        return new HandlerThread(we.w(i));
    }

    public static /* synthetic */ HandlerThread d(int i) {
        return new HandlerThread(we.x(i));
    }

    public static boolean g() {
        return Build$VERSION.SDK_INT >= 36;
    }

    @Override // defpackage.jt2$b
    public /* bridge */ /* synthetic */ jt2 b(jt2$a jt2_a) {
        return e(jt2_a);
    }

    public we e(jt2$a jt2_a) throws Exception {
        Exception exc;
        MediaCodec mediaCodecCreateByCodecName;
        lt2 zeVar;
        int i;
        String str = jt2_a.a.a;
        we weVar = null;
        try {
            z15.a("createCodec:" + str);
            mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
            try {
                if (this.d && g()) {
                    zeVar = new cv4(mediaCodecCreateByCodecName);
                    i = 4;
                } else {
                    zeVar = new ze(mediaCodecCreateByCodecName, (HandlerThread) this.c.get());
                    i = 0;
                }
                we weVar2 = new we(mediaCodecCreateByCodecName, (HandlerThread) this.b.get(), zeVar, jt2_a.f, null);
                try {
                    z15.b();
                    Surface surface = jt2_a.d;
                    if (surface == null && jt2_a.a.k && Build$VERSION.SDK_INT >= 35) {
                        i |= 8;
                    }
                    we.v(weVar2, jt2_a.b, surface, jt2_a.e, i);
                    return weVar2;
                } catch (Exception e) {
                    exc = e;
                    weVar = weVar2;
                    if (weVar != null) {
                        weVar.release();
                        throw exc;
                    }
                    if (mediaCodecCreateByCodecName == null) {
                        throw exc;
                    }
                    mediaCodecCreateByCodecName.release();
                    throw exc;
                }
            } catch (Exception e2) {
                exc = e2;
            }
        } catch (Exception e3) {
            exc = e3;
            mediaCodecCreateByCodecName = null;
        }
    }

    public void f(boolean z) {
        this.d = z;
    }

    public we$b(mr4 mr4Var, mr4 mr4Var2) {
        this.b = mr4Var;
        this.c = mr4Var2;
        this.d = true;
    }
}
