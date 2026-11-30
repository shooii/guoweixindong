package defpackage;

import android.graphics.Bitmap;
import android.graphics.Bitmap$CompressFormat;
import android.graphics.SurfaceTexture;
import android.graphics.SurfaceTexture$OnFrameAvailableListener;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Size;
import android.view.Surface;
import androidx.camera.core.ImageProcessingUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class uv0 implements ht4, SurfaceTexture$OnFrameAvailableListener {
    public final um3 a;
    public final HandlerThread b;
    public final Executor c;
    public final Handler d;
    public final AtomicBoolean e;
    public final float[] f;
    public final float[] g;
    public final Map h;
    public int i;
    public boolean j;
    public final List k;

    public uv0(l51 l51Var, Map map) {
        this.e = new AtomicBoolean(false);
        this.f = new float[16];
        this.g = new float[16];
        this.h = new LinkedHashMap();
        this.i = 0;
        this.j = false;
        this.k = new ArrayList();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.d = handler;
        this.c = b70.d(handler);
        this.a = new um3();
        try {
            v(l51Var, map);
        } catch (RuntimeException e) {
            release();
            throw e;
        }
    }

    public static /* synthetic */ void d(uv0 uv0Var, uv0$b uv0_b) {
        uv0Var.k.add(uv0_b);
    }

    public static /* synthetic */ void e(uv0 uv0Var, wt4 wt4Var, SurfaceTexture surfaceTexture, Surface surface, wt4$g wt4_g) {
        uv0Var.getClass();
        wt4Var.l();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        uv0Var.i--;
        uv0Var.q();
    }

    public static /* synthetic */ void f(uv0 uv0Var) {
        uv0Var.j = true;
        uv0Var.q();
    }

    public static /* synthetic */ void g(uv0 uv0Var, l51 l51Var, Map map, iy$a iy_a) {
        uv0Var.getClass();
        try {
            uv0Var.a.h(l51Var, map);
            iy_a.c(null);
        } catch (RuntimeException e) {
            iy_a.f(e);
        }
    }

    public static /* synthetic */ Object h(uv0 uv0Var, int i, int i2, iy$a iy_a) {
        uv0Var.getClass();
        uv0Var.s(new kv0(uv0Var, uv0$b.d(i, i2, iy_a)), new lv0(iy_a));
        return "DefaultSurfaceProcessor#snapshot";
    }

    public static /* synthetic */ void i(uv0 uv0Var, wt4 wt4Var, wt4$h wt4_h) {
        uv0Var.getClass();
        xw1$e xw1_e = xw1$e.DEFAULT;
        if (wt4Var.o().d() && wt4_h.e()) {
            xw1_e = xw1$e.YUV;
        }
        uv0Var.a.o(xw1_e);
    }

    public static /* synthetic */ void j(uv0 uv0Var, ct4 ct4Var) {
        Surface surfaceH = ct4Var.h(uv0Var.c, new sv0(uv0Var, ct4Var));
        uv0Var.a.j(surfaceH);
        uv0Var.h.put(ct4Var, surfaceH);
    }

    public static /* synthetic */ void k(uv0 uv0Var, ct4 ct4Var, ct4$b ct4_b) {
        uv0Var.getClass();
        ct4Var.close();
        Surface surface = (Surface) uv0Var.h.remove(ct4Var);
        if (surface != null) {
            uv0Var.a.r(surface);
        }
    }

    public static /* synthetic */ Object l(uv0 uv0Var, l51 l51Var, Map map, iy$a iy_a) {
        uv0Var.getClass();
        uv0Var.r(new hv0(uv0Var, l51Var, map, iy_a));
        return "Init GlRenderer";
    }

    public static /* synthetic */ void n(iy$a iy_a) {
        iy_a.f(new Exception("Failed to snapshot: OpenGLRenderer not ready."));
    }

    public static /* synthetic */ void o(uv0 uv0Var, wt4 wt4Var) {
        uv0Var.i++;
        SurfaceTexture surfaceTexture = new SurfaceTexture(uv0Var.a.g());
        surfaceTexture.setDefaultBufferSize(wt4Var.p().getWidth(), wt4Var.p().getHeight());
        Surface surface = new Surface(surfaceTexture);
        wt4Var.u(uv0Var.c, new fv0(uv0Var, wt4Var));
        wt4Var.t(surface, uv0Var.c, new gv0(uv0Var, wt4Var, surfaceTexture, surface));
        surfaceTexture.setOnFrameAvailableListener(uv0Var, uv0Var.d);
    }

    public static /* synthetic */ void p(uv0 uv0Var, Runnable runnable, Runnable runnable2) {
        if (uv0Var.j) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    @Override // defpackage.gt4
    public void a(ct4 ct4Var) {
        if (this.e.get()) {
            ct4Var.close();
            return;
        }
        nv0 nv0Var = new nv0(this, ct4Var);
        Objects.requireNonNull(ct4Var);
        s(nv0Var, new ov0(ct4Var));
    }

    @Override // defpackage.ht4
    public yl2 b(int i, int i2) {
        return vw1.s(iy.a(new ev0(this, i, i2)));
    }

    @Override // defpackage.gt4
    public void c(wt4 wt4Var) {
        if (this.e.get()) {
            wt4Var.w();
            return;
        }
        pv0 pv0Var = new pv0(this, wt4Var);
        Objects.requireNonNull(wt4Var);
        s(pv0Var, new qv0(wt4Var));
    }

    @Override // android.graphics.SurfaceTexture$OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        if (this.e.get()) {
            return;
        }
        surfaceTexture.updateTexImage();
        surfaceTexture.getTransformMatrix(this.f);
        c45 c45Var = null;
        for (Map$Entry map$Entry : this.h.entrySet()) {
            Surface surface = (Surface) map$Entry.getValue();
            ct4 ct4Var = (ct4) map$Entry.getKey();
            ct4Var.E(this.g, this.f);
            if (ct4Var.getFormat() == 34) {
                try {
                    this.a.n(surfaceTexture.getTimestamp(), this.g, surface);
                } catch (RuntimeException e) {
                    wn2.d("DefaultSurfaceProcessor", "Failed to render with OpenGL.", e);
                }
            } else {
                hw3.j(ct4Var.getFormat() == 256, "Unsupported format: " + ct4Var.getFormat());
                hw3.j(c45Var == null, "Only one JPEG output is supported.");
                c45Var = new c45(surface, ct4Var.m(), (float[]) this.g.clone());
            }
        }
        try {
            w(c45Var);
        } catch (RuntimeException e2) {
            t(e2);
        }
    }

    public final void q() {
        if (this.j && this.i == 0) {
            Iterator it = this.h.keySet().iterator();
            while (it.hasNext()) {
                ((ct4) it.next()).close();
            }
            Iterator it2 = this.k.iterator();
            while (it2.hasNext()) {
                ((uv0$b) it2.next()).a().f(new Exception("Failed to snapshot: DefaultSurfaceProcessor is released."));
            }
            this.h.clear();
            this.a.k();
            this.b.quit();
        }
    }

    public final void r(Runnable runnable) {
        s(runnable, new iv0());
    }

    @Override // defpackage.ht4
    public void release() {
        if (this.e.getAndSet(true)) {
            return;
        }
        r(new rv0(this));
    }

    public final void s(Runnable runnable, Runnable runnable2) {
        try {
            this.c.execute(new jv0(this, runnable2, runnable));
        } catch (RejectedExecutionException e) {
            wn2.m("DefaultSurfaceProcessor", "Unable to executor runnable", e);
            runnable2.run();
        }
    }

    public final void t(Throwable th) {
        Iterator it = this.k.iterator();
        while (it.hasNext()) {
            ((uv0$b) it.next()).a().f(th);
        }
        this.k.clear();
    }

    public final Bitmap u(Size size, float[] fArr, int i) {
        float[] fArr2 = (float[]) fArr.clone();
        at2.c(fArr2, i, 0.5f, 0.5f);
        at2.d(fArr2, 0.5f);
        return this.a.p(t25.o(size, i), fArr2);
    }

    public final void v(l51 l51Var, Map map) {
        try {
            iy.a(new mv0(this, l51Var, map)).get();
        } catch (InterruptedException | ExecutionException e) {
            e = e;
            if (e instanceof ExecutionException) {
                e = e.getCause();
            }
            if (e instanceof RuntimeException) {
                throw ((RuntimeException) e);
            }
            wk0.a("Failed to create DefaultSurfaceProcessor", e);
        }
    }

    public final void w(c45 c45Var) {
        if (this.k.isEmpty()) {
            return;
        }
        if (c45Var == null) {
            t(new Exception("Failed to snapshot: no JPEG Surface."));
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                Iterator it = this.k.iterator();
                int iC = -1;
                int iB = -1;
                Bitmap bitmapU = null;
                byte[] byteArray = null;
                while (it.hasNext()) {
                    uv0$b uv0_b = (uv0$b) it.next();
                    if (iC != uv0_b.c() || bitmapU == null) {
                        iC = uv0_b.c();
                        if (bitmapU != null) {
                            bitmapU.recycle();
                        }
                        bitmapU = u((Size) c45Var.getSecond(), (float[]) c45Var.getThird(), iC);
                        iB = -1;
                    }
                    if (iB != uv0_b.b()) {
                        byteArrayOutputStream.reset();
                        iB = uv0_b.b();
                        bitmapU.compress(Bitmap$CompressFormat.JPEG, iB, byteArrayOutputStream);
                        byteArray = byteArrayOutputStream.toByteArray();
                    }
                    Surface surface = (Surface) c45Var.getFirst();
                    Objects.requireNonNull(byteArray);
                    ImageProcessingUtil.j(surface, byteArray);
                    uv0_b.a().c(null);
                    it.remove();
                }
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            t(e);
        }
    }

    public static /* synthetic */ void m() {
    }

    public uv0(l51 l51Var) {
        this(l51Var, Collections.EMPTY_MAP);
    }
}
