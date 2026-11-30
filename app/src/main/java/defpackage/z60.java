package defpackage;

import android.content.ComponentCallbacks2;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager$NameNotFoundException;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.camera.core.impl.MetadataHolderService;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class z60 {
    public static final Object s = new Object();
    public static final SparseArray t = new SparseArray();
    public final y50 a;
    public final Object b;
    public final a70 c;
    public final Executor d;
    public final Handler e;
    public final HandlerThread f;
    public r40 g;
    public m40 h;
    public k75 i;
    public pn4 j;
    public r60 k;
    public final d84 l;
    public final yl2 m;
    public final r50 n;
    public z60$a o;
    public yl2 p;
    public final Integer q;
    public final int r;

    public z60(Context context, a70$b a70_b, dw1 dw1Var) {
        a70 cameraXConfig;
        this.a = new y50();
        this.b = new Object();
        this.o = z60$a.UNINITIALIZED;
        this.p = vw1.p(null);
        if (a70_b != null) {
            cameraXConfig = a70_b.getCameraXConfig();
            this.c = cameraXConfig;
        } else {
            a70$b a70_bK = k(context);
            if (a70_bK == null) {
                uk5.a("CameraX is not configured properly. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
                throw null;
            }
            cameraXConfig = a70_bK.getCameraXConfig();
            this.c = cameraXConfig;
        }
        u(context, cameraXConfig.l0(), dw1Var);
        this.r = cameraXConfig.j0();
        Executor executorF0 = cameraXConfig.f0(null);
        Handler handlerM0 = cameraXConfig.m0(null);
        executorF0 = executorF0 == null ? new q40() : executorF0;
        this.d = executorF0;
        if (handlerM0 == null) {
            HandlerThread handlerThread = new HandlerThread("CameraX-scheduler", 10);
            this.f = handlerThread;
            handlerThread.start();
            this.e = jz1.a(handlerThread.getLooper());
        } else {
            this.f = null;
            this.e = handlerM0;
        }
        Integer num = (Integer) cameraXConfig.b(a70.U, null);
        this.q = num;
        m(num);
        this.l = new d84$a(cameraXConfig.i0()).a();
        this.n = new r50(executorF0);
        this.m = o(context);
    }

    public static /* synthetic */ void a(z60 z60Var, Context context, Executor executor, int i, iy$a iy_a, long j) {
        z60Var.getClass();
        v15.a("CX:initAndRetryRecursively");
        Context contextA = pk0.a(context);
        try {
            try {
                r40$a r40_aG0 = z60Var.c.g0(null);
                if (r40_aG0 == null) {
                    throw new c92(new IllegalArgumentException("Invalid app configuration provided. Missing CameraFactory."));
                }
                k60 k60VarA = k60.a(z60Var.d, z60Var.e);
                b60 b60VarE0 = z60Var.c.e0(null);
                long jH0 = z60Var.c.h0();
                k75$c k75_cN0 = z60Var.c.n0(null);
                if (k75_cN0 == null) {
                    throw new c92(new IllegalArgumentException("Invalid app configuration provided. Missing UseCaseConfigFactory."));
                }
                z60Var.i = k75_cN0.a(contextA);
                qn4 qn4Var = new qn4(z60Var.i, null);
                z60Var.j = qn4Var;
                z60Var.g = r40_aG0.a(contextA, k60VarA, b60VarE0, jH0, z60Var.c, qn4Var);
                m40$a m40_aK0 = z60Var.c.k0(null);
                if (m40_aK0 == null) {
                    throw new c92(new IllegalArgumentException("Invalid app configuration provided. Missing CameraDeviceSurfaceManager."));
                }
                m40 m40VarA = m40_aK0.a(contextA, z60Var.g.a(), z60Var.g.d());
                z60Var.h = m40VarA;
                z60Var.j.a(m40VarA);
                if (executor instanceof q40) {
                    ((q40) executor).e(z60Var.g);
                }
                z60Var.a.n(z60Var.g);
                c40 c40VarF = z60Var.g.f();
                c40VarF.c(z60Var.a);
                z60Var.k = new s60(z60Var.a, c40VarF, z60Var.i, z60Var.j);
                Iterator it = z60Var.a.m().iterator();
                while (it.hasNext()) {
                    ((b50) it.next()).l().x(z60Var.k);
                }
                z60Var.n.s(z60Var.g, z60Var.a);
                z60Var.n.i(z60Var.h);
                z60Var.n.i(z60Var.g.f());
                t60.a(contextA, z60Var.a, b60VarE0);
                if (i > 1) {
                    z60Var.s(null);
                }
                z60Var.p();
                iy_a.c(null);
                v15.b();
            } catch (c92 | RuntimeException | t60$b e) {
                t50 t50Var = new t50(j, i, e);
                d84$c d84_cB = z60Var.l.b(t50Var);
                z60Var.s(t50Var);
                z60Var.n.r();
                if (!d84_cB.d() || i >= Integer.MAX_VALUE) {
                    synchronized (z60Var.b) {
                        z60Var.o = z60$a.INITIALIZING_ERROR;
                        if (d84_cB.c()) {
                            z60Var.p();
                            iy_a.c(null);
                        } else if (e instanceof t60$b) {
                            String str = "Device reporting less cameras than anticipated. On real devices: Retrying initialization might resolve temporary camera errors. On emulators: Ensure virtual camera configuration matches supported camera features as reported by PackageManager#hasSystemFeature. Available cameras: " + ((t60$b) e).getAvailableCameraCount();
                            wn2.d("CameraX", str, e);
                            iy_a.f(new c92(new l60(3, str)));
                        } else if (e instanceof c92) {
                            iy_a.f(e);
                        } else {
                            iy_a.f(new c92(e));
                        }
                    }
                } else {
                    wn2.m("CameraX", "Retry init. Start time " + j + " current time " + SystemClock.elapsedRealtime(), e);
                    jz1.b(z60Var.e, new y60(z60Var, executor, j, i, contextA, iy_a), "retry_token", d84_cB.b());
                }
                v15.b();
            }
        } catch (Throwable th) {
            v15.b();
            throw th;
        }
    }

    public static /* synthetic */ void b(z60 z60Var, iy$a iy_a) {
        z60Var.g.shutdown();
        if (z60Var.f != null) {
            Executor executor = z60Var.d;
            if (executor instanceof q40) {
                ((q40) executor).d();
            }
            z60Var.f.quit();
        }
        iy_a.c(null);
    }

    public static /* synthetic */ Object c(z60 z60Var, Context context, iy$a iy_a) {
        z60Var.n(z60Var.d, SystemClock.elapsedRealtime(), 1, context, iy_a);
        return "CameraX initInternal";
    }

    public static /* synthetic */ Object d(z60 z60Var, iy$a iy_a) {
        z60Var.n.r();
        z60Var.a.k().a(new x60(z60Var, iy_a), z60Var.d);
        return "CameraX shutdownInternal";
    }

    public static /* synthetic */ void e(z60 z60Var, Executor executor, long j, int i, Context context, iy$a iy_a) {
        z60Var.n(executor, j, i + 1, context, iy_a);
    }

    public static void f(Integer num) {
        synchronized (s) {
            try {
                if (num == null) {
                    return;
                }
                SparseArray sparseArray = t;
                int iIntValue = ((Integer) sparseArray.get(num.intValue())).intValue() - 1;
                if (iIntValue == 0) {
                    sparseArray.remove(num.intValue());
                } else {
                    sparseArray.put(num.intValue(), Integer.valueOf(iIntValue));
                }
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static a70$b k(Context context) {
        ComponentCallbacks2 componentCallbacks2B = pk0.b(context);
        if (componentCallbacks2B instanceof a70$b) {
            return (a70$b) componentCallbacks2B;
        }
        try {
            Context contextA = pk0.a(context);
            Bundle bundle = contextA.getPackageManager().getServiceInfo(new ComponentName(contextA, (Class<?>) MetadataHolderService.class), 640).metaData;
            String string = bundle != null ? bundle.getString("androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER") : null;
            if (string != null) {
                return (a70$b) Class.forName(string).getDeclaredConstructor(null).newInstance(null);
            }
            wn2.c("CameraX", "No default CameraXConfig.Provider specified in meta-data. The most likely cause is you did not include a default implementation in your build such as 'camera-camera2'.");
            return null;
        } catch (PackageManager$NameNotFoundException | ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | NullPointerException | InvocationTargetException e) {
            wn2.d("CameraX", "Failed to retrieve default CameraXConfig.Provider from meta-data", e);
            return null;
        }
    }

    public static void m(Integer num) {
        synchronized (s) {
            try {
                if (num == null) {
                    return;
                }
                hw3.c(num.intValue(), 3, 6, "minLogLevel");
                SparseArray sparseArray = t;
                sparseArray.put(num.intValue(), Integer.valueOf(sparseArray.get(num.intValue()) != null ? 1 + ((Integer) sparseArray.get(num.intValue())).intValue() : 1));
                t();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void t() {
        SparseArray sparseArray = t;
        if (sparseArray.size() == 0) {
            wn2.i();
            return;
        }
        if (sparseArray.get(3) != null) {
            wn2.j(3);
            return;
        }
        if (sparseArray.get(4) != null) {
            wn2.j(4);
        } else if (sparseArray.get(5) != null) {
            wn2.j(5);
        } else if (sparseArray.get(6) != null) {
            wn2.j(6);
        }
    }

    public static void u(Context context, uz3 uz3Var, dw1 dw1Var) {
        if (uz3Var != null) {
            wn2.a("CameraX", "QuirkSettings from CameraXConfig: " + uz3Var);
        } else {
            uz3Var = (uz3) dw1Var.apply(context);
            wn2.a("CameraX", "QuirkSettings from app metadata: " + uz3Var);
        }
        if (uz3Var == null) {
            uz3Var = vz3.b;
            wn2.a("CameraX", "QuirkSettings by default: " + uz3Var);
        }
        vz3.b().d(uz3Var);
    }

    public r40 g() {
        r40 r40Var = this.g;
        if (r40Var != null) {
            return r40Var;
        }
        uk5.a("CameraX not initialized yet.");
        return null;
    }

    public y50 h() {
        return this.a;
    }

    public r60 i() {
        r60 r60Var = this.k;
        if (r60Var != null) {
            return r60Var;
        }
        uk5.a("CameraX not initialized yet.");
        return null;
    }

    public int j() {
        return this.r;
    }

    public yl2 l() {
        return this.m;
    }

    public final void n(Executor executor, long j, int i, Context context, iy$a iy_a) {
        executor.execute(new v60(this, context, executor, i, iy_a, j));
    }

    public final yl2 o(Context context) {
        yl2 yl2VarA;
        synchronized (this.b) {
            hw3.j(this.o == z60$a.UNINITIALIZED, "CameraX.initInternal() should only be called once per instance");
            this.o = z60$a.INITIALIZING;
            yl2VarA = iy.a(new u60(this, context));
        }
        return yl2VarA;
    }

    public final void p() {
        synchronized (this.b) {
            this.o = z60$a.INITIALIZED;
        }
    }

    public yl2 q() {
        return r();
    }

    public final yl2 r() {
        synchronized (this.b) {
            try {
                this.e.removeCallbacksAndMessages("retry_token");
                int iOrdinal = this.o.ordinal();
                if (iOrdinal == 0) {
                    this.o = z60$a.SHUTDOWN;
                    return vw1.p(null);
                }
                if (iOrdinal == 1) {
                    throw new IllegalStateException("CameraX could not be shutdown when it is initializing.");
                }
                if (iOrdinal == 2 || iOrdinal == 3) {
                    this.o = z60$a.SHUTDOWN;
                    f(this.q);
                    this.p = iy.a(new w60(this));
                }
                return this.p;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void s(d84$b d84_b) {
        if (v15.c()) {
            v15.d("CX:CameraProvider-RetryStatus", d84_b != null ? d84_b.getStatus() : -1);
        }
    }

    public z60(Context context, a70$b a70_b) {
        this(context, a70_b, new wz3());
    }
}
