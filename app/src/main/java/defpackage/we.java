package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodec$BufferInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build$VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class we implements jt2 {
    public final MediaCodec a;
    public final bf b;
    public final lt2 c;
    public final lp2 d;
    public boolean e;
    public int f;

    public we(MediaCodec mediaCodec, HandlerThread handlerThread, lt2 lt2Var, lp2 lp2Var) {
        this.a = mediaCodec;
        this.b = new bf(handlerThread);
        this.c = lt2Var;
        this.d = lp2Var;
        this.f = 0;
    }

    public static String A(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    public static /* synthetic */ void t(we weVar, jt2$d jt2_d, MediaCodec mediaCodec, long j, long j2) {
        weVar.getClass();
        jt2_d.a(weVar, j, j2);
    }

    public static /* synthetic */ void u(we weVar, Runnable runnable) {
        weVar.c.d();
        weVar.b.r(runnable);
    }

    public static /* synthetic */ void v(we weVar, MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        weVar.B(mediaFormat, surface, mediaCrypto, i);
    }

    public static /* synthetic */ String w(int i) {
        return z(i);
    }

    public static /* synthetic */ String x(int i) {
        return y(i);
    }

    public static String y(int i) {
        return A(i, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    public static String z(int i) {
        return A(i, "ExoPlayer:MediaCodecQueueingThread:");
    }

    public final void B(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        lp2 lp2Var;
        this.b.h(this.a);
        z15.a("configureCodec");
        this.a.configure(mediaFormat, surface, mediaCrypto, i);
        z15.b();
        this.c.start();
        z15.a("startCodec");
        this.a.start();
        z15.b();
        if (Build$VERSION.SDK_INT >= 35 && (lp2Var = this.d) != null) {
            lp2Var.b(this.a);
        }
        this.f = 1;
    }

    @Override // defpackage.jt2
    public void a(int i, int i2, ul0 ul0Var, long j, int i3) {
        this.c.a(i, i2, ul0Var, j, i3);
    }

    @Override // defpackage.jt2
    public void b(int i, int i2, int i3, long j, int i4) {
        this.c.b(i, i2, i3, j, i4);
    }

    @Override // defpackage.jt2
    public void c(Bundle bundle) {
        this.c.c(bundle);
    }

    @Override // defpackage.jt2
    public void d(List list) {
        this.a.subscribeToVendorParameters(list);
    }

    @Override // defpackage.jt2
    public MediaFormat e() {
        return this.b.g();
    }

    @Override // defpackage.jt2
    public void f() {
        this.a.detachOutputSurface();
    }

    @Override // defpackage.jt2
    public void flush() {
        this.c.flush();
        this.a.flush();
        this.b.e();
        this.a.start();
    }

    @Override // defpackage.jt2
    public void g(List list) {
        this.a.unsubscribeFromVendorParameters(list);
    }

    @Override // defpackage.jt2
    public void h(int i) {
        this.a.setVideoScalingMode(i);
    }

    @Override // defpackage.jt2
    public ByteBuffer i(int i) {
        return this.a.getInputBuffer(i);
    }

    @Override // defpackage.jt2
    public void j(Surface surface) {
        this.a.setOutputSurface(surface);
    }

    @Override // defpackage.jt2
    public boolean k(jt2$c jt2_c) {
        this.b.p(jt2_c);
        return true;
    }

    @Override // defpackage.jt2
    public boolean l() {
        return false;
    }

    @Override // defpackage.jt2
    public void m(Runnable runnable) {
        this.b.r(new ve(this, runnable));
    }

    @Override // defpackage.jt2
    public void n(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // defpackage.jt2
    public int o() {
        this.c.d();
        return this.b.c();
    }

    @Override // defpackage.jt2
    public int p(MediaCodec$BufferInfo mediaCodec$BufferInfo) {
        this.c.d();
        return this.b.d(mediaCodec$BufferInfo);
    }

    @Override // defpackage.jt2
    public void q(int i, boolean z) {
        this.a.releaseOutputBuffer(i, z);
    }

    @Override // defpackage.jt2
    public ByteBuffer r(int i) {
        return this.a.getOutputBuffer(i);
    }

    @Override // defpackage.jt2
    public void release() {
        lp2 lp2Var;
        lp2 lp2Var2;
        try {
            if (this.f == 1) {
                this.c.shutdown();
                this.b.q();
            }
            this.f = 2;
            if (this.e) {
                return;
            }
            try {
                int i = Build$VERSION.SDK_INT;
                if (i >= 30 && i < 33) {
                    this.a.stop();
                }
            } finally {
                if (Build$VERSION.SDK_INT >= 35 && (lp2Var2 = this.d) != null) {
                    lp2Var2.d(this.a);
                }
                this.a.release();
                this.e = true;
            }
        } catch (Throwable th) {
            if (!this.e) {
                try {
                    int i2 = Build$VERSION.SDK_INT;
                    if (i2 >= 30 && i2 < 33) {
                        this.a.stop();
                    }
                } finally {
                    if (Build$VERSION.SDK_INT >= 35 && (lp2Var = this.d) != null) {
                        lp2Var.d(this.a);
                    }
                    this.a.release();
                    this.e = true;
                }
            }
            throw th;
        }
    }

    @Override // defpackage.jt2
    public void s(jt2$d jt2_d, Handler handler) {
        this.a.setOnFrameRenderedListener(new ue(this, jt2_d), handler);
    }

    public /* synthetic */ we(MediaCodec mediaCodec, HandlerThread handlerThread, lt2 lt2Var, lp2 lp2Var, we$a we_a) {
        this(mediaCodec, handlerThread, lt2Var, lp2Var);
    }
}
