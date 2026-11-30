package defpackage;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.WindowManager;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fl4 extends GLSurfaceView {
    public static final /* synthetic */ int m = 0;
    public final CopyOnWriteArrayList a;
    public final SensorManager b;
    public final Sensor c;
    public final do3 d;
    public final Handler e;
    public final u15 f;
    public final yc4 g;
    public SurfaceTexture h;
    public Surface i;
    public boolean j;
    public boolean k;
    public boolean l;

    public fl4(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new CopyOnWriteArrayList();
        this.e = new Handler(Looper.getMainLooper());
        SensorManager sensorManager = (SensorManager) fw3.n(context.getSystemService("sensor"));
        this.b = sensorManager;
        Sensor defaultSensor = sensorManager.getDefaultSensor(15);
        this.c = defaultSensor == null ? sensorManager.getDefaultSensor(11) : defaultSensor;
        yc4 yc4Var = new yc4();
        this.g = yc4Var;
        fl4$a fl4_a = new fl4$a(this, yc4Var);
        u15 u15Var = new u15(context, fl4_a, 25.0f);
        this.f = u15Var;
        this.d = new do3(((WindowManager) fw3.n((WindowManager) context.getSystemService("window"))).getDefaultDisplay(), u15Var, fl4_a);
        this.j = true;
        setEGLContextClientVersion(2);
        setRenderer(fl4_a);
        setOnTouchListener(u15Var);
    }

    public static /* synthetic */ void a(fl4 fl4Var) {
        Surface surface = fl4Var.i;
        if (surface != null) {
            Iterator it = fl4Var.a.iterator();
            while (it.hasNext()) {
                ((fl4$b) it.next()).E(surface);
            }
        }
        f(fl4Var.h, surface);
        fl4Var.h = null;
        fl4Var.i = null;
    }

    public static /* synthetic */ void b(fl4 fl4Var, SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2 = fl4Var.h;
        Surface surface = fl4Var.i;
        Surface surface2 = new Surface(surfaceTexture);
        fl4Var.h = surfaceTexture;
        fl4Var.i = surface2;
        Iterator it = fl4Var.a.iterator();
        while (it.hasNext()) {
            ((fl4$b) it.next()).G(surface2);
        }
        f(surfaceTexture2, surface);
    }

    public static /* synthetic */ void c(fl4 fl4Var, SurfaceTexture surfaceTexture) {
        fl4Var.e(surfaceTexture);
    }

    public static void f(SurfaceTexture surfaceTexture, Surface surface) {
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        if (surface != null) {
            surface.release();
        }
    }

    public void d(fl4$b fl4_b) {
        this.a.add(fl4_b);
    }

    public final void e(SurfaceTexture surfaceTexture) {
        this.e.post(new el4(this, surfaceTexture));
    }

    public void g(fl4$b fl4_b) {
        this.a.remove(fl4_b);
    }

    public j50 getCameraMotionListener() {
        return this.g;
    }

    public l95 getVideoFrameMetadataListener() {
        return this.g;
    }

    public Surface getVideoSurface() {
        return this.i;
    }

    public final void h() {
        boolean z = this.j && this.k;
        Sensor sensor = this.c;
        if (sensor == null || z == this.l) {
            return;
        }
        SensorManager sensorManager = this.b;
        if (z) {
            sensorManager.registerListener(this.d, sensor, 0);
        } else {
            sensorManager.unregisterListener(this.d);
        }
        this.l = z;
    }

    @Override // android.opengl.GLSurfaceView, android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.e.post(new dl4(this));
    }

    @Override // android.opengl.GLSurfaceView
    public void onPause() {
        this.k = false;
        h();
        super.onPause();
    }

    @Override // android.opengl.GLSurfaceView
    public void onResume() {
        super.onResume();
        this.k = true;
        h();
    }

    public void setDefaultStereoMode(int i) {
        this.g.f(i);
    }

    public void setUseSensorRotation(boolean z) {
        this.j = z;
        h();
    }

    public fl4(Context context) {
        this(context, null);
    }
}
