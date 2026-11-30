package defpackage;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.util.Size;
import android.view.Surface;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ft4 implements ct4 {
    public final Surface b;
    public final int c;
    public final int d;
    public final Size e;
    public final ct4$a f;
    public final ct4$a g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public final float[] k;
    public yj0 l;
    public Executor m;
    public final yl2 p;
    public iy$a q;
    public Matrix r;
    public final Object a = new Object();
    public boolean n = false;
    public boolean o = false;

    public ft4(Surface surface, int i, int i2, Size size, ct4$a ct4_a, ct4$a ct4_a2, Matrix matrix) {
        float[] fArr = new float[16];
        this.h = fArr;
        float[] fArr2 = new float[16];
        this.i = fArr2;
        float[] fArr3 = new float[16];
        this.j = fArr3;
        float[] fArr4 = new float[16];
        this.k = fArr4;
        this.b = surface;
        this.c = i;
        this.d = i2;
        this.e = size;
        this.f = ct4_a;
        this.g = ct4_a2;
        this.r = matrix;
        e(fArr, fArr3, ct4_a);
        e(fArr2, fArr4, ct4_a2);
        this.p = iy.a(new dt4(this));
    }

    public static /* synthetic */ Object a(ft4 ft4Var, iy$a iy_a) {
        ft4Var.q = iy_a;
        return "SurfaceOutputImpl close future complete";
    }

    public static /* synthetic */ void b(ft4 ft4Var, AtomicReference atomicReference) {
        ft4Var.getClass();
        ((yj0) atomicReference.get()).accept(ct4$b.c(0, ft4Var));
    }

    public static void e(float[] fArr, float[] fArr2, ct4$a ct4_a) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        if (ct4_a == null) {
            return;
        }
        at2.d(fArr, 0.5f);
        at2.c(fArr, ct4_a.e(), 0.5f, 0.5f);
        if (ct4_a.d()) {
            android.opengl.Matrix.translateM(fArr, 0, 1.0f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
            android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size sizeO = t25.o(ct4_a.c(), ct4_a.e());
        Matrix matrixE = t25.e(t25.r(ct4_a.c()), t25.r(sizeO), ct4_a.e(), ct4_a.d());
        RectF rectF = new RectF(ct4_a.b());
        matrixE.mapRect(rectF);
        float width = rectF.left / sizeO.getWidth();
        float height = ((sizeO.getHeight() - rectF.height()) - rectF.top) / sizeO.getHeight();
        float fWidth = rectF.width() / sizeO.getWidth();
        float fHeight = rectF.height() / sizeO.getHeight();
        android.opengl.Matrix.translateM(fArr, 0, width, height, BitmapDescriptorFactory.HUE_RED);
        android.opengl.Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        i(fArr2, ct4_a.a());
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    public static void i(float[] fArr, b50 b50Var) {
        android.opengl.Matrix.setIdentityM(fArr, 0);
        at2.d(fArr, 0.5f);
        if (b50Var != null) {
            hw3.j(b50Var.p(), "Camera has no transform.");
            at2.c(fArr, b50Var.b().f(), 0.5f, 0.5f);
            if (b50Var.m()) {
                android.opengl.Matrix.translateM(fArr, 0, 1.0f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED);
                android.opengl.Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        android.opengl.Matrix.invertM(fArr, 0, fArr, 0);
    }

    @Override // defpackage.ct4
    public void E(float[] fArr, float[] fArr2) {
        c(fArr, fArr2, true);
    }

    @Override // defpackage.ct4
    public void c(float[] fArr, float[] fArr2, boolean z) {
        android.opengl.Matrix.multiplyMM(fArr, 0, fArr2, 0, z ? this.h : this.i, 0);
    }

    @Override // defpackage.ct4, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.a) {
            try {
                if (!this.o) {
                    this.o = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.q.c(null);
    }

    @Override // defpackage.ct4
    public int getFormat() {
        return this.d;
    }

    @Override // defpackage.ct4
    public Surface h(Executor executor, yj0 yj0Var) {
        boolean z;
        synchronized (this.a) {
            this.m = executor;
            this.l = yj0Var;
            z = this.n;
        }
        if (z) {
            k();
        }
        return this.b;
    }

    public yl2 j() {
        return this.p;
    }

    public void k() {
        Executor executor;
        yj0 yj0Var;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.a) {
            try {
                if (this.m == null || (yj0Var = this.l) == null) {
                    this.n = true;
                } else if (!this.o) {
                    atomicReference.set(yj0Var);
                    executor = this.m;
                    this.n = false;
                }
                executor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new et4(this, atomicReference));
            } catch (RejectedExecutionException e) {
                wn2.b("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e);
            }
        }
    }

    @Override // defpackage.ct4
    public Size m() {
        return this.e;
    }
}
