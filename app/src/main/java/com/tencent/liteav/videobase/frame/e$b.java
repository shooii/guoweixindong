package com.tencent.liteav.videobase.frame;

import com.tencent.liteav.videobase.base.GLConstants$PixelFormatType;
import com.tencent.liteav.videobase.base.GLConstants$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class e$b extends PixelFrame {
    private static final g<e$b> b = f.a();
    private final d a;

    private e$b(d dVar, Object obj) {
        super(b);
        dVar.retain();
        this.mWidth = dVar.b();
        this.mHeight = dVar.c();
        this.a = dVar;
        this.mTextureId = dVar.a();
        this.mGLContext = obj;
        this.mPixelBufferType = GLConstants$a.TEXTURE_2D;
        this.mPixelFormatType = GLConstants$PixelFormatType.RGBA;
        this.mMetaData = dVar.d();
    }

    public static /* synthetic */ void a(e$b e_b) {
        e_b.a.release();
    }

    @Override // com.tencent.liteav.videobase.frame.PixelFrame
    public final void setTextureId(int i) {
        throw new UnsupportedOperationException("Object is allocated by pool, can't change its Buffer");
    }

    public /* synthetic */ e$b(d dVar, Object obj, byte b2) {
        this(dVar, obj);
    }
}
