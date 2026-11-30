package defpackage;

import android.content.Context;
import android.opengl.GLSurfaceView;
import android.util.AttributeSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class i95 extends GLSurfaceView implements k95 {
    public static final /* synthetic */ int b = 0;
    public final i95$a a;

    public i95(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        i95$a i95_a = new i95$a(this);
        this.a = i95_a;
        setPreserveEGLContextOnPause(true);
        setEGLContextClientVersion(2);
        setRenderer(i95_a);
        setRenderMode(0);
    }

    public void setOutputBuffer(j95 j95Var) {
        this.a.a(j95Var);
    }

    @Deprecated
    public k95 getVideoDecoderOutputBufferRenderer() {
        return this;
    }

    public i95(Context context) {
        this(context, null);
    }
}
