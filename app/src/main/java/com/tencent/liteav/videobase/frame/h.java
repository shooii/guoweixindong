package com.tencent.liteav.videobase.frame;

import android.opengl.GLES20;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.l;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.base.GLConstants$ColorRange;
import com.tencent.liteav.videobase.base.GLConstants$ColorSpace;
import com.tencent.liteav.videobase.base.GLConstants$GLScaleType;
import com.tencent.liteav.videobase.base.GLConstants$PixelFormatType;
import com.tencent.liteav.videobase.base.GLConstants$a;
import com.tencent.liteav.videobase.utils.OpenGlUtils;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class h {
    private static final float[] a = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
    private static final float[] b = {0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};
    private static final float[] c = {1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f};
    private static final float[] d = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f};
    private int e;
    private int f;
    private final FloatBuffer g;
    private final FloatBuffer h;
    private GLConstants$GLScaleType j;
    private c n;
    private final com.tencent.liteav.videobase.a.a[] i = new com.tencent.liteav.videobase.a.a[GLConstants$PixelFormatType.values().length];
    private PixelFrame k = null;
    private com.tencent.liteav.videobase.b.a l = null;
    private com.tencent.liteav.videobase.a.a m = null;

    public h(int i, int i2) {
        this.e = i;
        this.f = i2;
        float[] fArr = GLConstants.d;
        this.g = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer().put(fArr);
        this.h = OpenGlUtils.createTextureCoordsBuffer(l.NORMAL, false, false);
    }

    private void b() {
        PixelFrame pixelFrame = this.k;
        if (pixelFrame == null) {
            return;
        }
        boolean z = pixelFrame.getRotation() == l.ROTATION_90 || this.k.getRotation() == l.ROTATION_270;
        float width = this.k.getWidth();
        float height = this.k.getHeight();
        float fMax = Math.max((this.e * 1.0f) / width, (this.f * 1.0f) / height);
        float fRound = (Math.round(width * fMax) * 1.0f) / this.e;
        float fRound2 = (Math.round(height * fMax) * 1.0f) / this.f;
        float[] fArr = GLConstants.d;
        float[] fArr2 = new float[8];
        GLConstants$a pixelBufferType = this.k.getPixelBufferType();
        GLConstants$a gLConstants$a = GLConstants$a.TEXTURE_OES;
        PixelFrame pixelFrame2 = this.k;
        if (pixelBufferType == gLConstants$a) {
            a(fArr2, pixelFrame2.getRotation(), this.k.isMirrorHorizontal(), this.k.isMirrorVertical());
        } else {
            OpenGlUtils.initTextureCoordsBuffer(fArr2, pixelFrame2.getRotation(), this.k.isMirrorHorizontal(), this.k.isMirrorVertical());
        }
        GLConstants$GLScaleType gLConstants$GLScaleType = this.j;
        if (gLConstants$GLScaleType == GLConstants$GLScaleType.CENTER_CROP) {
            float f = (1.0f - (z ? 1.0f / fRound2 : 1.0f / fRound)) / 2.0f;
            float f2 = (1.0f - (z ? 1.0f / fRound : 1.0f / fRound2)) / 2.0f;
            fArr2[0] = a(fArr2[0], f);
            fArr2[1] = a(fArr2[1], f2);
            fArr2[2] = a(fArr2[2], f);
            fArr2[3] = a(fArr2[3], f2);
            fArr2[4] = a(fArr2[4], f);
            fArr2[5] = a(fArr2[5], f2);
            fArr2[6] = a(fArr2[6], f);
            fArr2[7] = a(fArr2[7], f2);
        } else if (gLConstants$GLScaleType == GLConstants$GLScaleType.FIT_CENTER) {
            fArr = new float[]{fArr[0] / fRound2, fArr[1] / fRound, fArr[2] / fRound2, fArr[3] / fRound, fArr[4] / fRound2, fArr[5] / fRound, fArr[6] / fRound2, fArr[7] / fRound};
        }
        this.g.clear();
        this.g.put(fArr).position(0);
        this.h.clear();
        this.h.put(fArr2).position(0);
    }

    private void c() {
        if (this.m != null) {
            return;
        }
        com.tencent.liteav.videobase.a.a aVar = new com.tencent.liteav.videobase.a.a();
        this.m = aVar;
        aVar.a();
    }

    private void d() {
        com.tencent.liteav.videobase.b.a aVar = this.l;
        if (aVar != null) {
            aVar.c();
            this.l = null;
        }
        com.tencent.liteav.videobase.a.a aVar2 = this.m;
        if (aVar2 != null) {
            aVar2.c();
            this.m = null;
        }
        c cVar = this.n;
        if (cVar != null) {
            cVar.d();
            this.n = null;
        }
        int i = 0;
        while (true) {
            com.tencent.liteav.videobase.a.a[] aVarArr = this.i;
            if (i >= aVarArr.length) {
                LiteavLog.i("PixelFrameRenderer", "uninitialize GL components");
                return;
            }
            com.tencent.liteav.videobase.a.a aVar3 = aVarArr[i];
            if (aVar3 != null) {
                aVar3.c();
                this.i[i] = null;
            }
            i++;
        }
    }

    public final void a(PixelFrame pixelFrame, GLConstants$GLScaleType gLConstants$GLScaleType, d dVar) {
        if (pixelFrame == null || !pixelFrame.isFrameDataValid()) {
            LiteavLog.w("PixelFrameRenderer", "renderFrame: pixelFrame is not valid");
            return;
        }
        if (this.k == null || a(pixelFrame, gLConstants$GLScaleType)) {
            this.j = gLConstants$GLScaleType;
            this.k = new PixelFrame(pixelFrame);
            d();
            b();
        }
        if (gLConstants$GLScaleType == GLConstants$GLScaleType.FIT_CENTER) {
            a(dVar);
        }
        GLConstants$a pixelBufferType = this.k.getPixelBufferType();
        GLConstants$a gLConstants$a = GLConstants$a.BYTE_BUFFER;
        PixelFrame pixelFrame2 = this.k;
        if (pixelBufferType == gLConstants$a) {
            if (pixelFrame2.getPixelFormatType() != GLConstants$PixelFormatType.RGBA) {
                a(this.k.getPixelFormatType(), dVar, pixelFrame.getBuffer(), pixelFrame.getColorRange(), pixelFrame.getColorSpace());
                return;
            } else {
                a(dVar, pixelFrame.getBuffer());
                return;
            }
        }
        GLConstants$a pixelBufferType2 = pixelFrame2.getPixelBufferType();
        GLConstants$a gLConstants$a2 = GLConstants$a.BYTE_ARRAY;
        PixelFrame pixelFrame3 = this.k;
        if (pixelBufferType2 == gLConstants$a2) {
            if (pixelFrame3.getPixelFormatType() != GLConstants$PixelFormatType.RGBA) {
                a(this.k.getPixelFormatType(), dVar, ByteBuffer.wrap(pixelFrame.getData()), pixelFrame.getColorRange(), pixelFrame.getColorSpace());
                return;
            } else {
                a(dVar, ByteBuffer.wrap(pixelFrame.getData()));
                return;
            }
        }
        if (pixelFrame3.getPixelBufferType() == GLConstants$a.TEXTURE_OES) {
            a(dVar, pixelFrame.getTextureId(), pixelFrame.getMatrix());
        } else if (this.k.getPixelBufferType() == GLConstants$a.TEXTURE_2D) {
            a(dVar, pixelFrame.getTextureId());
        }
    }

    private static float a(float f, float f2) {
        return f == 0.0f ? f2 : 1.0f - f2;
    }

    private static float a(float f) {
        return f == 0.0f ? 1.0f : 0.0f;
    }

    public final void a() {
        this.k = null;
        d();
    }

    private boolean a(PixelFrame pixelFrame, GLConstants$GLScaleType gLConstants$GLScaleType) {
        return (gLConstants$GLScaleType == this.j && pixelFrame.getWidth() == this.k.getWidth() && pixelFrame.getHeight() == this.k.getHeight() && pixelFrame.getPixelBufferType() == this.k.getPixelBufferType() && pixelFrame.getPixelFormatType() == this.k.getPixelFormatType() && pixelFrame.isMirrorHorizontal() == this.k.isMirrorHorizontal() && pixelFrame.isMirrorVertical() == this.k.isMirrorVertical() && pixelFrame.getRotation() == this.k.getRotation()) ? false : true;
    }

    private void a(d dVar, Buffer buffer) {
        int iOrdinal = GLConstants$PixelFormatType.RGBA.ordinal();
        com.tencent.liteav.videobase.a.a[] aVarArr = this.i;
        if (aVarArr[iOrdinal] == null) {
            aVarArr[iOrdinal] = new com.tencent.liteav.videobase.b.b();
            this.i[iOrdinal].a();
        }
        com.tencent.liteav.videobase.b.b bVar = (com.tencent.liteav.videobase.b.b) this.i[iOrdinal];
        bVar.a(this.e, this.f);
        OpenGlUtils.glViewport(0, 0, this.e, this.f);
        if (this.k.getRotation() != l.ROTATION_90 && this.k.getRotation() != l.ROTATION_270) {
            bVar.a(buffer, this.k.getWidth(), this.k.getHeight());
        } else {
            bVar.a(buffer, this.k.getHeight(), this.k.getWidth());
        }
        bVar.a(-1, dVar, this.g, this.h);
    }

    private void a(GLConstants$PixelFormatType gLConstants$PixelFormatType, d dVar, ByteBuffer byteBuffer, GLConstants$ColorRange gLConstants$ColorRange, GLConstants$ColorSpace gLConstants$ColorSpace) {
        int iOrdinal = gLConstants$PixelFormatType.ordinal();
        com.tencent.liteav.videobase.a.a[] aVarArr = this.i;
        if (aVarArr[iOrdinal] == null) {
            if (gLConstants$PixelFormatType == GLConstants$PixelFormatType.I420) {
                aVarArr[iOrdinal] = new com.tencent.liteav.videobase.c.a(gLConstants$ColorRange, gLConstants$ColorSpace);
            } else if (gLConstants$PixelFormatType == GLConstants$PixelFormatType.NV21) {
                aVarArr[iOrdinal] = new com.tencent.liteav.videobase.c.d();
            } else {
                aVarArr[iOrdinal] = new com.tencent.liteav.videobase.c.c();
            }
            this.i[iOrdinal].a();
        }
        com.tencent.liteav.videobase.c.e eVar = (com.tencent.liteav.videobase.c.e) this.i[iOrdinal];
        eVar.a(this.e, this.f);
        OpenGlUtils.glViewport(0, 0, this.e, this.f);
        if (this.k.getRotation() != l.ROTATION_90 && this.k.getRotation() != l.ROTATION_270) {
            eVar.a(byteBuffer, this.k.getWidth(), this.k.getHeight());
        } else {
            eVar.a(byteBuffer, this.k.getHeight(), this.k.getWidth());
        }
        eVar.a(-1, dVar, this.g, this.h);
    }

    private void a(d dVar, int i, float[] fArr) {
        if (this.l == null) {
            com.tencent.liteav.videobase.b.a aVar = new com.tencent.liteav.videobase.b.a();
            this.l = aVar;
            aVar.a();
        }
        OpenGlUtils.glViewport(0, 0, this.e, this.f);
        com.tencent.liteav.videobase.b.a aVar2 = this.l;
        aVar2.h = fArr;
        aVar2.a(this.e, this.f);
        this.l.a(i, dVar, this.g, this.h);
    }

    private void a(d dVar, int i) {
        c();
        OpenGlUtils.glViewport(0, 0, this.e, this.f);
        this.m.a(this.e, this.f);
        this.m.a(i, dVar, this.g, this.h);
    }

    private void a(d dVar) {
        if (this.n == null) {
            c cVar = new c();
            this.n = cVar;
            cVar.a();
        }
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        if (dVar == null) {
            GLES20.glBindFramebuffer(36160, 0);
            GLES20.glClear(16640);
            return;
        }
        this.n.a(dVar.a());
        this.n.b();
        GLES20.glClear(16640);
        OpenGlUtils.bindFramebuffer(36160, 0);
        this.n.c();
    }

    private static void a(float[] fArr, l lVar, boolean z, boolean z2) {
        float[] fArr2 = a;
        if (lVar != null) {
            int i = h$1.a[lVar.ordinal()];
            if (i == 1) {
                fArr2 = b;
            } else if (i == 2) {
                fArr2 = d;
            } else if (i == 3) {
                fArr2 = c;
            }
        }
        System.arraycopy(fArr2, 0, fArr, 0, fArr2.length);
        if (z) {
            fArr[0] = a(fArr[0]);
            fArr[2] = a(fArr[2]);
            fArr[4] = a(fArr[4]);
            fArr[6] = a(fArr[6]);
        }
        if (z2) {
            fArr[1] = a(fArr[1]);
            fArr[3] = a(fArr[3]);
            fArr[5] = a(fArr[5]);
            fArr[7] = a(fArr[7]);
        }
    }
}
