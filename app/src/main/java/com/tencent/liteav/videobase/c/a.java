package com.tencent.liteav.videobase.c;

import android.opengl.GLES20;
import com.tencent.liteav.videobase.base.GLConstants$ColorRange;
import com.tencent.liteav.videobase.base.GLConstants$ColorSpace;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class a extends e {
    private static final float[] k = {1.1644f, 1.1644f, 1.1644f, 0.0f, -0.3918f, 2.0172f, 1.596f, -0.813f, 0.0f};
    private static final float[] l = {1.0f, 1.0f, 1.0f, 0.0f, -0.3441f, 1.772f, 1.402f, -0.7141f, 0.0f};
    private static final float[] m = {1.1644f, 1.1644f, 1.1644f, 0.0f, -0.2132f, 2.1124f, 1.7927f, -0.5329f, 0.0f};
    private static final float[] n = {1.0f, 1.0f, 1.0f, 0.0f, -0.1873f, 1.8556f, 1.5748f, -0.4681f, 0.0f};
    private static final float[] o = {-0.0627451f, -0.5019608f, -0.5019608f};
    private static final float[] p = {0.0f, -0.5019608f, -0.5019608f};
    private int q;
    private int r;

    public a(GLConstants$ColorRange gLConstants$ColorRange, GLConstants$ColorSpace gLConstants$ColorSpace) {
        super("attribute vec4 position;\nattribute vec4 inputTextureCoordinate;\nuniform mat4 textureTransform;\nvarying highp vec2 textureCoordinate;\nvoid main()\n{\n    gl_Position = position;\n    textureCoordinate = (textureTransform * inputTextureCoordinate).xy;\n}", "precision highp float;\nvarying vec2 textureCoordinate;\nuniform sampler2D inputImageTexture;\nuniform sampler2D uvTexture;\nuniform mat3 convertMatrix;\nuniform vec3 offset;\n\nvoid main()\n{\n    highp vec3 yuvColor;\n    highp vec3 rgbColor;\n\n    // Get the YUV values\n    yuvColor.x = texture2D(inputImageTexture, textureCoordinate).r;\n    yuvColor.y = texture2D(uvTexture, vec2(textureCoordinate.x, textureCoordinate.y * 0.5)).r;\n    yuvColor.z = texture2D(uvTexture, vec2(textureCoordinate.x, textureCoordinate.y * 0.5 + 0.5)).r;\n\n    // Do the color transform\n    yuvColor += offset;\n    rgbColor = convertMatrix * yuvColor;\n\n    gl_FragColor = vec4(rgbColor, 1.0);\n}", gLConstants$ColorRange, gLConstants$ColorSpace);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0054  */
    public static /* synthetic */ void a(a aVar) {
        float[] fArr;
        GLES20.glUseProgram(aVar.g);
        GLES20.glUniform3fv(aVar.r, 1, a$1.a[aVar.j.ordinal()] != 1 ? o : p, 0);
        int i = aVar.q;
        GLConstants$ColorSpace gLConstants$ColorSpace = aVar.i;
        if (gLConstants$ColorSpace == null || gLConstants$ColorSpace == GLConstants$ColorSpace.UNKNOWN) {
            gLConstants$ColorSpace = GLConstants$ColorSpace.BT601;
        }
        GLConstants$ColorRange gLConstants$ColorRange = aVar.j;
        if (gLConstants$ColorRange == null || gLConstants$ColorRange == GLConstants$ColorRange.UNKNOWN) {
            gLConstants$ColorRange = GLConstants$ColorRange.VIDEO_RANGE;
        }
        if (gLConstants$ColorSpace == GLConstants$ColorSpace.BT601) {
            if (gLConstants$ColorRange == GLConstants$ColorRange.VIDEO_RANGE || gLConstants$ColorRange != GLConstants$ColorRange.FULL_RANGE) {
                fArr = k;
            } else {
                fArr = l;
            }
        } else if (gLConstants$ColorSpace != GLConstants$ColorSpace.BT709) {
            fArr = k;
        } else if (gLConstants$ColorRange == GLConstants$ColorRange.VIDEO_RANGE) {
            fArr = m;
        } else if (gLConstants$ColorRange == GLConstants$ColorRange.FULL_RANGE) {
            fArr = n;
        } else {
            fArr = k;
        }
        GLES20.glUniformMatrix3fv(i, 1, false, fArr, 0);
    }

    @Override // com.tencent.liteav.videobase.c.e
    public final int e() {
        return 6409;
    }

    @Override // com.tencent.liteav.videobase.c.e, com.tencent.liteav.videobase.a.a
    public final void a(com.tencent.liteav.videobase.frame.e eVar) {
        super.a(eVar);
        this.q = GLES20.glGetUniformLocation(this.g, "convertMatrix");
        this.r = GLES20.glGetUniformLocation(this.g, "offset");
        Runnable runnableA = b.a(this);
        com.tencent.liteav.videobase.utils.a aVar = this.a;
        synchronized (aVar.a) {
            aVar.a.add(runnableA);
        }
    }
}
