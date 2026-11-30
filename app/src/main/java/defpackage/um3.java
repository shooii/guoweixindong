package defpackage;

import android.graphics.Bitmap;
import android.graphics.Bitmap$Config;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLExt;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class um3 {
    public Thread c;
    public EGLConfig g;
    public Surface i;
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final Map b = new HashMap();
    public EGLDisplay d = EGL14.EGL_NO_DISPLAY;
    public EGLContext e = EGL14.EGL_NO_CONTEXT;
    public int[] f = xw1.a;
    public EGLSurface h = EGL14.EGL_NO_SURFACE;
    public Map j = Collections.EMPTY_MAP;
    public xw1$f k = null;
    public xw1$e l = xw1$e.UNKNOWN;
    public int m = -1;

    public final void a(int i) {
        GLES20.glActiveTexture(33984);
        xw1.g("glActiveTexture");
        GLES20.glBindTexture(36197, i);
        xw1.g("glBindTexture");
    }

    public final void b(l51 l51Var, sy1$a sy1_a) {
        EGLDisplay eGLDisplayEglGetDisplay = EGL14.eglGetDisplay(0);
        this.d = eGLDisplayEglGetDisplay;
        if (Objects.equals(eGLDisplayEglGetDisplay, EGL14.EGL_NO_DISPLAY)) {
            uk5.a("Unable to get EGL14 display");
            return;
        }
        int[] iArr = new int[2];
        if (!EGL14.eglInitialize(this.d, iArr, 0, iArr, 1)) {
            this.d = EGL14.EGL_NO_DISPLAY;
            uk5.a("Unable to initialize EGL14");
            return;
        }
        if (sy1_a != null) {
            sy1_a.c(iArr[0] + "." + iArr[1]);
        }
        int i = l51Var.d() ? 10 : 8;
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        if (!EGL14.eglChooseConfig(this.d, new int[]{12324, i, 12323, i, 12322, i, 12321, l51Var.d() ? 2 : 8, 12325, 0, 12326, 0, 12352, l51Var.d() ? 64 : 4, 12610, l51Var.d() ? -1 : 1, 12339, 5, 12344}, 0, eGLConfigArr, 0, 1, new int[1], 0)) {
            uk5.a("Unable to find a suitable EGLConfig");
            return;
        }
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = EGL14.eglCreateContext(this.d, eGLConfig, EGL14.EGL_NO_CONTEXT, new int[]{12440, l51Var.d() ? 3 : 2, 12344}, 0);
        xw1.f("eglCreateContext");
        this.g = eGLConfig;
        this.e = eGLContextEglCreateContext;
        EGL14.eglQueryContext(this.d, eGLContextEglCreateContext, 12440, new int[1], 0);
    }

    public mo3 c(Surface surface) {
        try {
            EGLDisplay eGLDisplay = this.d;
            EGLConfig eGLConfig = this.g;
            Objects.requireNonNull(eGLConfig);
            EGLSurface eGLSurfaceQ = xw1.q(eGLDisplay, eGLConfig, surface, this.f);
            Size sizeX = xw1.x(this.d, eGLSurfaceQ);
            return mo3.d(eGLSurfaceQ, sizeX.getWidth(), sizeX.getHeight());
        } catch (IllegalArgumentException | IllegalStateException e) {
            wn2.m("OpenGlRenderer", "Failed to create EGL surface: " + e.getMessage(), e);
            return null;
        }
    }

    public final void d() {
        EGLDisplay eGLDisplay = this.d;
        EGLConfig eGLConfig = this.g;
        Objects.requireNonNull(eGLConfig);
        this.h = xw1.n(eGLDisplay, eGLConfig, 1, 1);
    }

    public final fp3 e(l51 l51Var) {
        xw1.i(this.a, false);
        try {
            b(l51Var, null);
            d();
            i(this.h);
            String strGlGetString = GLES20.glGetString(7939);
            String strEglQueryString = EGL14.eglQueryString(this.d, 12373);
            if (strGlGetString == null) {
                strGlGetString = "";
            }
            if (strEglQueryString == null) {
                strEglQueryString = "";
            }
            return new fp3(strGlGetString, strEglQueryString);
        } catch (IllegalStateException e) {
            wn2.m("OpenGlRenderer", "Failed to get GL or EGL extensions: " + e.getMessage(), e);
            return new fp3("", "");
        } finally {
            l();
        }
    }

    public mo3 f(Surface surface) {
        hw3.j(this.b.containsKey(surface), "The surface is not registered.");
        mo3 mo3Var = (mo3) this.b.get(surface);
        Objects.requireNonNull(mo3Var);
        return mo3Var;
    }

    public int g() {
        xw1.i(this.a, true);
        xw1.h(this.c);
        return this.m;
    }

    public sy1 h(l51 l51Var, Map map) {
        xw1.i(this.a, false);
        sy1$a sy1_aA = sy1.a();
        try {
            if (l51Var.d()) {
                fp3 fp3VarE = e(l51Var);
                String str = (String) hw3.g((String) fp3VarE.a);
                String str2 = (String) hw3.g((String) fp3VarE.b);
                if (!str.contains("GL_EXT_YUV_target")) {
                    wn2.l("OpenGlRenderer", "Device does not support GL_EXT_YUV_target. Fallback to SDR.");
                    l51Var = l51.d;
                }
                this.f = xw1.k(str2, l51Var);
                sy1_aA.d(str);
                sy1_aA.b(str2);
            }
            b(l51Var, sy1_aA);
            d();
            i(this.h);
            sy1_aA.e(xw1.w());
            this.j = xw1.o(l51Var, map);
            int iP = xw1.p();
            this.m = iP;
            s(iP);
            this.c = Thread.currentThread();
            this.a.set(true);
            return sy1_aA.a();
        } catch (IllegalArgumentException | IllegalStateException e) {
            l();
            throw e;
        }
    }

    public void i(EGLSurface eGLSurface) {
        hw3.g(this.d);
        hw3.g(this.e);
        if (EGL14.eglMakeCurrent(this.d, eGLSurface, eGLSurface, this.e)) {
            return;
        }
        uk5.a("eglMakeCurrent failed");
    }

    public void j(Surface surface) {
        xw1.i(this.a, true);
        xw1.h(this.c);
        if (this.b.containsKey(surface)) {
            return;
        }
        this.b.put(surface, xw1.l);
    }

    public void k() {
        if (this.a.getAndSet(false)) {
            xw1.h(this.c);
            l();
        }
    }

    public final void l() {
        Iterator it = this.j.values().iterator();
        while (it.hasNext()) {
            ((xw1$f) it.next()).b();
        }
        this.j = Collections.EMPTY_MAP;
        this.k = null;
        if (!Objects.equals(this.d, EGL14.EGL_NO_DISPLAY)) {
            EGLDisplay eGLDisplay = this.d;
            EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
            EGL14.eglMakeCurrent(eGLDisplay, eGLSurface, eGLSurface, EGL14.EGL_NO_CONTEXT);
            for (mo3 mo3Var : this.b.values()) {
                if (!Objects.equals(mo3Var.a(), EGL14.EGL_NO_SURFACE) && !EGL14.eglDestroySurface(this.d, mo3Var.a())) {
                    xw1.e("eglDestroySurface");
                }
            }
            this.b.clear();
            if (!Objects.equals(this.h, EGL14.EGL_NO_SURFACE)) {
                EGL14.eglDestroySurface(this.d, this.h);
                this.h = EGL14.EGL_NO_SURFACE;
            }
            if (!Objects.equals(this.e, EGL14.EGL_NO_CONTEXT)) {
                EGL14.eglDestroyContext(this.d, this.e);
                this.e = EGL14.EGL_NO_CONTEXT;
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(this.d);
            this.d = EGL14.EGL_NO_DISPLAY;
        }
        this.g = null;
        this.m = -1;
        this.l = xw1$e.UNKNOWN;
        this.i = null;
        this.c = null;
    }

    public void m(Surface surface, boolean z) {
        if (this.i == surface) {
            this.i = null;
            i(this.h);
        }
        Map map = this.b;
        mo3 mo3Var = z ? (mo3) map.remove(surface) : (mo3) map.put(surface, xw1.l);
        if (mo3Var == null || mo3Var == xw1.l) {
            return;
        }
        try {
            EGL14.eglDestroySurface(this.d, mo3Var.a());
        } catch (RuntimeException e) {
            wn2.m("OpenGlRenderer", "Failed to destroy EGL surface: " + e.getMessage(), e);
        }
    }

    public void n(long j, float[] fArr, Surface surface) {
        xw1.i(this.a, true);
        xw1.h(this.c);
        mo3 mo3VarF = f(surface);
        if (mo3VarF == xw1.l) {
            mo3VarF = c(surface);
            if (mo3VarF == null) {
                return;
            } else {
                this.b.put(surface, mo3VarF);
            }
        }
        if (surface != this.i) {
            i(mo3VarF.a());
            this.i = surface;
            GLES20.glViewport(0, 0, mo3VarF.c(), mo3VarF.b());
            GLES20.glScissor(0, 0, mo3VarF.c(), mo3VarF.b());
        }
        xw1$f xw1_f = (xw1$f) hw3.g(this.k);
        if (xw1_f instanceof xw1$g) {
            ((xw1$g) xw1_f).h(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        xw1.g("glDrawArrays");
        EGLExt.eglPresentationTimeANDROID(this.d, mo3VarF.a(), j);
        if (EGL14.eglSwapBuffers(this.d, mo3VarF.a())) {
            return;
        }
        wn2.l("OpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        m(surface, false);
    }

    public void o(xw1$e xw1_e) {
        xw1.i(this.a, true);
        xw1.h(this.c);
        if (this.l != xw1_e) {
            this.l = xw1_e;
            s(this.m);
        }
    }

    public Bitmap p(Size size, float[] fArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(size.getWidth() * size.getHeight() * 4);
        q(byteBufferAllocateDirect, size, fArr);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(size.getWidth(), size.getHeight(), Bitmap$Config.ARGB_8888);
        byteBufferAllocateDirect.rewind();
        ImageProcessingUtil.g(bitmapCreateBitmap, byteBufferAllocateDirect, size.getWidth() * 4);
        return bitmapCreateBitmap;
    }

    public final void q(ByteBuffer byteBuffer, Size size, float[] fArr) {
        hw3.b(byteBuffer.capacity() == (size.getWidth() * size.getHeight()) * 4, "ByteBuffer capacity is not equal to width * height * 4.");
        hw3.b(byteBuffer.isDirect(), "ByteBuffer is not direct.");
        int iU = xw1.u();
        GLES20.glActiveTexture(33985);
        xw1.g("glActiveTexture");
        GLES20.glBindTexture(3553, iU);
        xw1.g("glBindTexture");
        GLES20.glTexImage2D(3553, 0, 6407, size.getWidth(), size.getHeight(), 0, 6407, 5121, null);
        xw1.g("glTexImage2D");
        GLES20.glTexParameteri(3553, 10240, 9729);
        GLES20.glTexParameteri(3553, 10241, 9729);
        int iT = xw1.t();
        GLES20.glBindFramebuffer(36160, iT);
        xw1.g("glBindFramebuffer");
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, iU, 0);
        xw1.g("glFramebufferTexture2D");
        GLES20.glActiveTexture(33984);
        xw1.g("glActiveTexture");
        GLES20.glBindTexture(36197, this.m);
        xw1.g("glBindTexture");
        this.i = null;
        GLES20.glViewport(0, 0, size.getWidth(), size.getHeight());
        GLES20.glScissor(0, 0, size.getWidth(), size.getHeight());
        xw1$f xw1_f = (xw1$f) hw3.g(this.k);
        if (xw1_f instanceof xw1$g) {
            ((xw1$g) xw1_f).h(fArr);
        }
        GLES20.glDrawArrays(5, 0, 4);
        xw1.g("glDrawArrays");
        GLES20.glReadPixels(0, 0, size.getWidth(), size.getHeight(), 6408, 5121, byteBuffer);
        xw1.g("glReadPixels");
        GLES20.glBindFramebuffer(36160, 0);
        xw1.s(iU);
        xw1.r(iT);
        a(this.m);
    }

    public void r(Surface surface) {
        xw1.i(this.a, true);
        xw1.h(this.c);
        m(surface, true);
    }

    public void s(int i) {
        xw1$f xw1_f = (xw1$f) this.j.get(this.l);
        if (xw1_f == null) {
            ik5.a("Unable to configure program for input format: ", this.l);
            return;
        }
        if (this.k != xw1_f) {
            this.k = xw1_f;
            xw1_f.f();
            Objects.toString(this.l);
            Objects.toString(this.k);
        }
        a(i);
    }
}
