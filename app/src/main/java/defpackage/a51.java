package defpackage;

import android.graphics.SurfaceTexture;
import android.graphics.SurfaceTexture$OnFrameAvailableListener;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a51 implements ht4, SurfaceTexture$OnFrameAvailableListener {
    public final o41 a;
    public final HandlerThread b;
    public final Executor c;
    public final Handler d;
    public int e;
    public boolean f;
    public final AtomicBoolean g;
    public final Map h;
    public SurfaceTexture i;
    public SurfaceTexture j;

    public a51(l51 l51Var, Map map, uh0 uh0Var, uh0 uh0Var2) {
        this.e = 0;
        this.f = false;
        this.g = new AtomicBoolean(false);
        this.h = new LinkedHashMap();
        HandlerThread handlerThread = new HandlerThread("CameraX-GL Thread");
        this.b = handlerThread;
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.d = handler;
        this.c = b70.d(handler);
        this.a = new o41(uh0Var, uh0Var2);
        try {
            p(l51Var, map);
        } catch (RuntimeException e) {
            release();
            throw e;
        }
    }

    public static /* synthetic */ void d(a51 a51Var, Runnable runnable, Runnable runnable2) {
        if (a51Var.f) {
            runnable.run();
        } else {
            runnable2.run();
        }
    }

    public static /* synthetic */ void f(a51 a51Var, SurfaceTexture surfaceTexture, Surface surface, wt4$g wt4_g) {
        a51Var.getClass();
        surfaceTexture.setOnFrameAvailableListener(null);
        surfaceTexture.release();
        surface.release();
        a51Var.e--;
        a51Var.m();
    }

    public static /* synthetic */ void g(a51 a51Var) {
        a51Var.f = true;
        a51Var.m();
    }

    public static /* synthetic */ void h(a51 a51Var, ct4 ct4Var, ct4$b ct4_b) {
        a51Var.getClass();
        ct4Var.close();
        Surface surface = (Surface) a51Var.h.remove(ct4Var);
        if (surface != null) {
            a51Var.a.r(surface);
        }
    }

    public static /* synthetic */ void i(a51 a51Var, ct4 ct4Var) {
        Surface surfaceH = ct4Var.h(a51Var.c, new v41(a51Var, ct4Var));
        a51Var.a.j(surfaceH);
        a51Var.h.put(ct4Var, surfaceH);
    }

    public static /* synthetic */ void j(a51 a51Var, wt4 wt4Var) {
        a51Var.e++;
        SurfaceTexture surfaceTexture = new SurfaceTexture(a51Var.a.t(wt4Var.s()));
        surfaceTexture.setDefaultBufferSize(wt4Var.p().getWidth(), wt4Var.p().getHeight());
        Surface surface = new Surface(surfaceTexture);
        wt4Var.t(surface, a51Var.c, new y41(a51Var, surfaceTexture, surface));
        if (wt4Var.s()) {
            a51Var.i = surfaceTexture;
        } else {
            a51Var.j = surfaceTexture;
            surfaceTexture.setOnFrameAvailableListener(a51Var, a51Var.d);
        }
    }

    public static /* synthetic */ void k(a51 a51Var, l51 l51Var, Map map, iy$a iy_a) {
        a51Var.getClass();
        try {
            a51Var.a.h(l51Var, map);
            iy_a.c(null);
        } catch (RuntimeException e) {
            iy_a.f(e);
        }
    }

    public static /* synthetic */ Object l(a51 a51Var, l51 l51Var, Map map, iy$a iy_a) {
        a51Var.getClass();
        a51Var.n(new u41(a51Var, l51Var, map, iy_a));
        return "Init GlRenderer";
    }

    private void m() {
        if (this.f && this.e == 0) {
            Iterator it = this.h.keySet().iterator();
            while (it.hasNext()) {
                ((ct4) it.next()).close();
            }
            this.h.clear();
            this.a.k();
            this.b.quit();
        }
    }

    private void n(Runnable runnable) {
        o(runnable, new x41());
    }

    private void o(Runnable runnable, Runnable runnable2) {
        try {
            this.c.execute(new w41(this, runnable2, runnable));
        } catch (RejectedExecutionException e) {
            wn2.m("DualSurfaceProcessor", "Unable to executor runnable", e);
            runnable2.run();
        }
    }

    private void p(l51 l51Var, Map map) {
        try {
            iy.a(new s41(this, l51Var, map)).get();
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

    @Override // defpackage.gt4
    public void a(ct4 ct4Var) {
        if (this.g.get()) {
            ct4Var.close();
            return;
        }
        t41 t41Var = new t41(this, ct4Var);
        Objects.requireNonNull(ct4Var);
        o(t41Var, new ov0(ct4Var));
    }

    @Override // defpackage.gt4
    public void c(wt4 wt4Var) {
        if (this.g.get()) {
            wt4Var.w();
            return;
        }
        r41 r41Var = new r41(this, wt4Var);
        Objects.requireNonNull(wt4Var);
        o(r41Var, new qv0(wt4Var));
    }

    @Override // android.graphics.SurfaceTexture$OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        if (this.g.get() || (surfaceTexture2 = this.i) == null || this.j == null) {
            return;
        }
        surfaceTexture2.updateTexImage();
        this.j.updateTexImage();
        for (Map$Entry map$Entry : this.h.entrySet()) {
            Surface surface = (Surface) map$Entry.getValue();
            ct4 ct4Var = (ct4) map$Entry.getKey();
            if (ct4Var.getFormat() == 34) {
                try {
                    this.a.v(surfaceTexture.getTimestamp(), surface, ct4Var, this.i, this.j);
                } catch (RuntimeException e) {
                    wn2.d("DualSurfaceProcessor", "Failed to render with OpenGL.", e);
                }
            }
        }
    }

    @Override // defpackage.ht4
    public void release() {
        if (this.g.getAndSet(true)) {
            return;
        }
        n(new q41(this));
    }

    public static /* synthetic */ void e() {
    }

    public a51(l51 l51Var, uh0 uh0Var, uh0 uh0Var2) {
        this(l51Var, Collections.EMPTY_MAP, uh0Var, uh0Var2);
    }
}
