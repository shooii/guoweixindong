package defpackage;

import android.graphics.PointF;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView$Renderer;
import android.opengl.Matrix;
import android.view.MotionEvent;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fl4$a implements GLSurfaceView$Renderer, u15$a, do3$a {
    public final yc4 a;
    public final float[] d;
    public final float[] e;
    public final float[] f;
    public float g;
    public float h;
    public final /* synthetic */ fl4 k;
    public final float[] b = new float[16];
    public final float[] c = new float[16];
    public final float[] i = new float[16];
    public final float[] j = new float[16];

    public fl4$a(fl4 fl4Var, yc4 yc4Var) {
        this.k = fl4Var;
        float[] fArr = new float[16];
        this.d = fArr;
        float[] fArr2 = new float[16];
        this.e = fArr2;
        float[] fArr3 = new float[16];
        this.f = fArr3;
        this.a = yc4Var;
        xx1.o(fArr);
        xx1.o(fArr2);
        xx1.o(fArr3);
        this.h = 3.1415927f;
    }

    @Override // defpackage.do3$a
    public synchronized void a(float[] fArr, float f) {
        float[] fArr2 = this.d;
        System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
        this.h = -f;
        d();
    }

    @Override // defpackage.u15$a
    public synchronized void b(PointF pointF) {
        this.g = pointF.y;
        d();
        Matrix.setRotateM(this.f, 0, -pointF.x, BitmapDescriptorFactory.HUE_RED, 1.0f, BitmapDescriptorFactory.HUE_RED);
    }

    public final float c(float f) {
        if (f > 1.0f) {
            return (float) (Math.toDegrees(Math.atan(Math.tan(Math.toRadians(45.0d)) / ((double) f))) * 2.0d);
        }
        return 90.0f;
    }

    public final void d() {
        Matrix.setRotateM(this.e, 0, -this.g, (float) Math.cos(this.h), (float) Math.sin(this.h), BitmapDescriptorFactory.HUE_RED);
    }

    @Override // android.opengl.GLSurfaceView$Renderer
    public void onDrawFrame(GL10 gl10) {
        synchronized (this) {
            Matrix.multiplyMM(this.j, 0, this.d, 0, this.f, 0);
            Matrix.multiplyMM(this.i, 0, this.e, 0, this.j, 0);
        }
        Matrix.multiplyMM(this.c, 0, this.b, 0, this.i, 0);
        this.a.d(this.c, false);
    }

    @Override // defpackage.u15$a
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.k.performClick();
    }

    @Override // android.opengl.GLSurfaceView$Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        GLES20.glViewport(0, 0, i, i2);
        float f = i / i2;
        Matrix.perspectiveM(this.b, 0, c(f), f, 0.1f, 100.0f);
    }

    @Override // android.opengl.GLSurfaceView$Renderer
    public synchronized void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        fl4.c(this.k, this.a.e());
    }
}
