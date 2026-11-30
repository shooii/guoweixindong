package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodec$BufferInfo;
import android.media.MediaFormat;
import android.os.Build$VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class bv4 implements jt2 {
    public final MediaCodec a;
    public final lp2 b;

    public bv4(MediaCodec mediaCodec, lp2 lp2Var) {
        this.a = mediaCodec;
        this.b = lp2Var;
        if (Build$VERSION.SDK_INT < 35 || lp2Var == null) {
            return;
        }
        lp2Var.b(mediaCodec);
    }

    public static /* synthetic */ void t(bv4 bv4Var, jt2$d jt2_d, MediaCodec mediaCodec, long j, long j2) {
        bv4Var.getClass();
        jt2_d.a(bv4Var, j, j2);
    }

    @Override // defpackage.jt2
    public void a(int i, int i2, ul0 ul0Var, long j, int i3) {
        this.a.queueSecureInputBuffer(i, i2, ul0Var.a(), j, i3);
    }

    @Override // defpackage.jt2
    public void b(int i, int i2, int i3, long j, int i4) {
        this.a.queueInputBuffer(i, i2, i3, j, i4);
    }

    @Override // defpackage.jt2
    public void c(Bundle bundle) {
        this.a.setParameters(bundle);
    }

    @Override // defpackage.jt2
    public void d(List list) {
        this.a.subscribeToVendorParameters(list);
    }

    @Override // defpackage.jt2
    public MediaFormat e() {
        return this.a.getOutputFormat();
    }

    @Override // defpackage.jt2
    public void f() {
        this.a.detachOutputSurface();
    }

    @Override // defpackage.jt2
    public void flush() {
        this.a.flush();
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
    public boolean l() {
        return false;
    }

    @Override // defpackage.jt2
    public void n(int i, long j) {
        this.a.releaseOutputBuffer(i, j);
    }

    @Override // defpackage.jt2
    public int o() {
        return this.a.dequeueInputBuffer(0L);
    }

    @Override // defpackage.jt2
    public int p(MediaCodec$BufferInfo mediaCodec$BufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.a.dequeueOutputBuffer(mediaCodec$BufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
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
        try {
            int i = Build$VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                this.a.stop();
            }
        } finally {
            if (Build$VERSION.SDK_INT >= 35 && (lp2Var = this.b) != null) {
                lp2Var.d(this.a);
            }
            this.a.release();
        }
    }

    @Override // defpackage.jt2
    public void s(jt2$d jt2_d, Handler handler) {
        this.a.setOnFrameRenderedListener(new av4(this, jt2_d), handler);
    }

    public /* synthetic */ bv4(MediaCodec mediaCodec, lp2 lp2Var, bv4$a bv4_a) {
        this(mediaCodec, lp2Var);
    }
}
