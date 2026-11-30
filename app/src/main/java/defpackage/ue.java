package defpackage;

import android.media.MediaCodec;
import android.media.MediaCodec$OnFrameRenderedListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ue implements MediaCodec$OnFrameRenderedListener {
    public final /* synthetic */ we a;
    public final /* synthetic */ jt2$d b;

    public /* synthetic */ ue(we weVar, jt2$d jt2_d) {
        this.a = weVar;
        this.b = jt2_d;
    }

    @Override // android.media.MediaCodec$OnFrameRenderedListener
    public final void onFrameRendered(MediaCodec mediaCodec, long j, long j2) {
        we.t(this.a, this.b, mediaCodec, j, j2);
    }
}
