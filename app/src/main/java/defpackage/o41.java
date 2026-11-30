package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLExt;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.util.Size;
import android.view.Surface;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o41 extends um3 {
    public int n = -1;
    public int o = -1;
    public final uh0 p;
    public final uh0 q;

    public o41(uh0 uh0Var, uh0 uh0Var2) {
        this.p = uh0Var;
        this.q = uh0Var2;
    }

    public static float[] u(Size size, Size size2, uh0 uh0Var) {
        float[] fArrL = xw1.l();
        float[] fArrL2 = xw1.l();
        float[] fArrL3 = xw1.l();
        Matrix.scaleM(fArrL, 0, size.getWidth() / size2.getWidth(), size.getHeight() / size2.getHeight(), 1.0f);
        if (((Float) uh0Var.c().a).floatValue() != BitmapDescriptorFactory.HUE_RED || ((Float) uh0Var.c().b).floatValue() != BitmapDescriptorFactory.HUE_RED) {
            Matrix.translateM(fArrL2, 0, ((Float) uh0Var.b().a).floatValue() / ((Float) uh0Var.c().a).floatValue(), ((Float) uh0Var.b().b).floatValue() / ((Float) uh0Var.c().b).floatValue(), BitmapDescriptorFactory.HUE_RED);
        }
        Matrix.multiplyMM(fArrL3, 0, fArrL, 0, fArrL2, 0);
        return fArrL3;
    }

    @Override // defpackage.um3
    public sy1 h(l51 l51Var, Map map) {
        sy1 sy1VarH = super.h(l51Var, map);
        this.n = xw1.p();
        this.o = xw1.p();
        return sy1VarH;
    }

    @Override // defpackage.um3
    public void k() {
        super.k();
        this.n = -1;
        this.o = -1;
    }

    public int t(boolean z) {
        xw1.i(this.a, true);
        xw1.h(this.c);
        return z ? this.n : this.o;
    }

    public void v(long j, Surface surface, ct4 ct4Var, SurfaceTexture surfaceTexture, SurfaceTexture surfaceTexture2) {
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
        mo3 mo3Var = mo3VarF;
        if (surface != this.i) {
            i(mo3Var.a());
            this.i = surface;
        }
        GLES20.glClearColor(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 1.0f);
        GLES20.glClear(16384);
        w(mo3Var, ct4Var, surfaceTexture, this.p, this.n, true);
        w(mo3Var, ct4Var, surfaceTexture2, this.q, this.o, true);
        EGLExt.eglPresentationTimeANDROID(this.d, mo3Var.a(), j);
        if (EGL14.eglSwapBuffers(this.d, mo3Var.a())) {
            return;
        }
        wn2.l("DualOpenGlRenderer", "Failed to swap buffers with EGL error: 0x" + Integer.toHexString(EGL14.eglGetError()));
        m(surface, false);
    }

    public final void w(mo3 mo3Var, ct4 ct4Var, SurfaceTexture surfaceTexture, uh0 uh0Var, int i, boolean z) {
        s(i);
        GLES20.glViewport(0, 0, mo3Var.c(), mo3Var.b());
        GLES20.glScissor(0, 0, mo3Var.c(), mo3Var.b());
        float[] fArr = new float[16];
        surfaceTexture.getTransformMatrix(fArr);
        float[] fArr2 = new float[16];
        ct4Var.c(fArr2, fArr, z);
        xw1$f xw1_f = (xw1$f) hw3.g(this.k);
        if (xw1_f instanceof xw1$g) {
            ((xw1$g) xw1_f).h(fArr2);
        }
        xw1_f.e(u(new Size((int) (mo3Var.c() * ((Float) uh0Var.c().a).floatValue()), (int) (mo3Var.b() * ((Float) uh0Var.c().b).floatValue())), new Size(mo3Var.c(), mo3Var.b()), uh0Var));
        xw1_f.d(uh0Var.a());
        GLES20.glEnable(3042);
        GLES20.glBlendFuncSeparate(770, 771, 1, 771);
        GLES20.glDrawArrays(5, 0, 4);
        xw1.g("glDrawArrays");
        GLES20.glDisable(3042);
    }
}
