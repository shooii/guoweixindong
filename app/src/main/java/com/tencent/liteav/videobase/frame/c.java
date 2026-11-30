package com.tencent.liteav.videobase.frame;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.utils.OpenGlUtils;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class c {
    private int a = -1;

    public final void a(int i) {
        int i2 = this.a;
        if (i2 == -1) {
            LiteavLog.d("GLFrameBuffer", "FrameBuffer is invalid");
        } else {
            OpenGlUtils.attachTextureToFrameBuffer(i, i2);
        }
    }

    public final void b() {
        OpenGlUtils.bindFramebuffer(36160, this.a);
    }

    public final void c() {
        int i = this.a;
        if (i == -1) {
            LiteavLog.d("GLFrameBuffer", "FrameBuffer is invalid");
        } else {
            OpenGlUtils.detachTextureFromFrameBuffer(i);
        }
    }

    public final void d() {
        int i = this.a;
        if (i != -1) {
            OpenGlUtils.deleteFrameBuffer(i);
            this.a = -1;
        }
    }

    public final void a() {
        if (this.a == -1) {
            this.a = OpenGlUtils.generateFrameBufferId();
        }
    }
}
