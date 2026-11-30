package com.tencent.liteav.videobase.frame;

import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.CommonUtil;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.Size;
import com.tencent.liteav.base.util.l;
import com.tencent.liteav.videobase.base.GLConstants$GLScaleType;
import com.tencent.liteav.videobase.base.GLConstants$PixelFormatType;
import com.tencent.liteav.videobase.base.GLConstants$a;
import com.tencent.liteav.videobase.egl.EGLCore;
import com.umeng.analytics.pro.bc;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
public class PixelFrameFactory {
    private EGLSurface mCallerEGLDrawSurface;
    private EGLSurface mCallerEGLReadSurface;
    private e mGLTexturePool;
    private final Size mLastFrameSize;
    private h mPixelFrameRenderer;
    private EGLCore mRenderEGLCore;
    private final com.tencent.liteav.base.b.b mThrottlers;
    private final String mTAG = "PixelFrameFactory_" + hashCode();
    private Object mSharedEGLContext = null;
    private EGLDisplay mCallerEGLDisplay = EGL14.EGL_NO_DISPLAY;
    private EGLContext mCallerEGLContext = EGL14.EGL_NO_CONTEXT;

    public PixelFrameFactory() {
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        this.mCallerEGLReadSurface = eGLSurface;
        this.mCallerEGLDrawSurface = eGLSurface;
        this.mLastFrameSize = new Size();
        this.mThrottlers = new com.tencent.liteav.base.b.b();
    }

    private PixelFrame copyTexture(PixelFrame pixelFrame) {
        e eVar = this.mGLTexturePool;
        if (eVar == null) {
            eVar = new e();
            this.mGLTexturePool = eVar;
        }
        d dVarA = eVar.a(pixelFrame.getWidth(), pixelFrame.getHeight());
        if (this.mLastFrameSize.width != pixelFrame.getWidth() || this.mLastFrameSize.height != pixelFrame.getHeight()) {
            h hVar = this.mPixelFrameRenderer;
            if (hVar != null) {
                hVar.a();
                this.mPixelFrameRenderer = null;
            }
            this.mLastFrameSize.width = pixelFrame.getWidth();
            this.mLastFrameSize.height = pixelFrame.getHeight();
        }
        h hVar2 = this.mPixelFrameRenderer;
        if (hVar2 == null) {
            hVar2 = new h(pixelFrame.getWidth(), pixelFrame.getHeight());
            this.mPixelFrameRenderer = hVar2;
        }
        hVar2.a(pixelFrame, GLConstants$GLScaleType.FILL, dVarA);
        PixelFrame pixelFrameA = dVarA.a(pixelFrame.getGLContext());
        dVarA.release();
        return pixelFrameA;
    }

    private PixelFrame deepCopyDataToPixelFrame(PixelFrame pixelFrame, Object obj) {
        if (obj instanceof byte[]) {
            byte[] bArrA = com.tencent.liteav.videobase.utils.d.a(((byte[]) obj).length);
            if (bArrA == null) {
                return null;
            }
            System.arraycopy(obj, 0, bArrA, 0, bArrA.length);
            pixelFrame.setData(bArrA);
        } else if (obj instanceof ByteBuffer) {
            ByteBuffer byteBuffer = (ByteBuffer) obj;
            ByteBuffer byteBufferB = com.tencent.liteav.videobase.utils.d.b(byteBuffer.capacity());
            if (byteBufferB == null) {
                return null;
            }
            byteBuffer.rewind();
            byteBufferB.put(byteBuffer);
            byteBufferB.rewind();
            pixelFrame.setBuffer(byteBufferB);
        }
        pixelFrame.retain();
        return pixelFrame;
    }

    private PixelFrame deepCopyTextureToPixelFrame(PixelFrame pixelFrame, Object obj) {
        saveCallerEGLContext();
        GLES20.glFinish();
        if (!CommonUtil.equals(this.mSharedEGLContext, obj)) {
            uninitOpenGLComponents();
            initRenderEGLContext(obj);
        }
        if (!makeCurrent()) {
            LiteavLog.e(this.mThrottlers.a("makeCurrent"), this.mTAG, "use origin texture when makeCurrent error", new Object[0]);
            pixelFrame.retain();
            return pixelFrame;
        }
        PixelFrame pixelFrameCopyTexture = copyTexture(pixelFrame);
        GLES20.glFinish();
        restoreCallerEGLContext();
        return pixelFrameCopyTexture;
    }

    private void initRenderEGLContext(Object obj) {
        if (this.mRenderEGLCore != null) {
            return;
        }
        LiteavLog.i(this.mTAG, "initRenderEGLContext");
        this.mSharedEGLContext = obj;
        EGLCore eGLCore = new EGLCore();
        this.mRenderEGLCore = eGLCore;
        try {
            eGLCore.initialize(obj, null, bc.d, bc.d);
        } catch (com.tencent.liteav.videobase.egl.d e) {
            this.mRenderEGLCore = null;
            LiteavLog.e(this.mThrottlers.a("initEGLCore"), this.mTAG, "create EGLCore failed.", e);
        }
    }

    private boolean makeCurrent() {
        EGLCore eGLCore = this.mRenderEGLCore;
        if (eGLCore == null) {
            LiteavLog.e(this.mThrottlers.a("makeCurrentNull"), this.mTAG, "makeCurrent on mEGLCore is null", new Object[0]);
            return false;
        }
        try {
            eGLCore.makeCurrent();
            return true;
        } catch (com.tencent.liteav.videobase.egl.d e) {
            LiteavLog.e(this.mThrottlers.a("makeCurrentError"), this.mTAG, "make current failed.", e);
            return false;
        }
    }

    private void restoreCallerEGLContext() {
        if (!CommonUtil.equals(this.mCallerEGLContext, EGL14.EGL_NO_CONTEXT)) {
            EGL14.eglMakeCurrent(this.mCallerEGLDisplay, this.mCallerEGLDrawSurface, this.mCallerEGLReadSurface, this.mCallerEGLContext);
            return;
        }
        EGLDisplay eGLDisplayEglGetCurrentDisplay = EGL14.eglGetCurrentDisplay();
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        EGL14.eglMakeCurrent(eGLDisplayEglGetCurrentDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
    }

    private void saveCallerEGLContext() {
        EGLContext eGLContextEglGetCurrentContext = EGL14.eglGetCurrentContext();
        if (CommonUtil.equals(this.mCallerEGLContext, EGL14.EGL_NO_CONTEXT) || !CommonUtil.equals(eGLContextEglGetCurrentContext, this.mCallerEGLContext)) {
            this.mCallerEGLContext = eGLContextEglGetCurrentContext;
            this.mCallerEGLDisplay = EGL14.eglGetCurrentDisplay();
            this.mCallerEGLReadSurface = EGL14.eglGetCurrentSurface(12378);
            this.mCallerEGLDrawSurface = EGL14.eglGetCurrentSurface(12377);
        }
    }

    private PixelFrame shallowCopyDataToPixelFrame(PixelFrame pixelFrame, Object obj) {
        if (obj instanceof byte[]) {
            pixelFrame.setData((byte[]) obj);
        } else if (obj instanceof ByteBuffer) {
            pixelFrame.setBuffer((ByteBuffer) obj);
        }
        pixelFrame.retain();
        return pixelFrame;
    }

    public synchronized PixelFrame create(int i, int i2, int i3, long j, int i4, int i5, int i6, Object obj, Object obj2, boolean z) {
        PixelFrame pixelFrameDeepCopyDataToPixelFrame;
        try {
            PixelFrame pixelFrame = new PixelFrame();
            pixelFrame.setWidth(i);
            pixelFrame.setHeight(i2);
            pixelFrame.setRotation(l.a(i3));
            pixelFrame.setTimestamp(j);
            pixelFrame.setGLContext(obj);
            pixelFrame.setTextureId(i6);
            pixelFrame.setPixelBufferType(GLConstants$a.a(i4));
            pixelFrame.setPixelFormatType(GLConstants$PixelFormatType.a(i5));
            if (pixelFrame.getPixelBufferType() == GLConstants$a.BYTE_ARRAY || pixelFrame.getPixelBufferType() == GLConstants$a.BYTE_BUFFER) {
                pixelFrameDeepCopyDataToPixelFrame = z ? deepCopyDataToPixelFrame(pixelFrame, obj2) : shallowCopyDataToPixelFrame(pixelFrame, obj2);
            } else {
                pixelFrameDeepCopyDataToPixelFrame = deepCopyTextureToPixelFrame(pixelFrame, obj);
            }
        } catch (Throwable th) {
            throw th;
        }
        return pixelFrameDeepCopyDataToPixelFrame;
    }

    public synchronized void release(PixelFrame pixelFrame) {
        if (pixelFrame != null) {
            pixelFrame.release();
        }
    }

    public synchronized void uninitOpenGLComponents() {
        try {
            if (this.mRenderEGLCore == null) {
                return;
            }
            LiteavLog.i(this.mTAG, "uninitOpenGLComponents");
            if (makeCurrent()) {
                e eVar = this.mGLTexturePool;
                if (eVar != null) {
                    eVar.a();
                    this.mGLTexturePool.b();
                    this.mGLTexturePool = null;
                }
                h hVar = this.mPixelFrameRenderer;
                if (hVar != null) {
                    hVar.a();
                    this.mPixelFrameRenderer = null;
                }
            }
            EGLCore.destroy(this.mRenderEGLCore);
            this.mRenderEGLCore = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}
