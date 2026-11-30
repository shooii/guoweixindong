package defpackage;

import android.graphics.Bitmap;
import android.hardware.camera2.CameraCharacteristics;
import androidx.camera.core.c;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import androidx.camera.core.internal.compat.quirk.LowMemoryQuirk;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class gy3 {
    public final Executor a;
    public final la2 b;
    public final CameraCharacteristics c;
    public gy3$a d;
    public wm3 e;
    public wm3 f;
    public wm3 g;
    public wm3 h;
    public wm3 i;
    public wm3 j;
    public wm3 k;
    public wm3 l;
    public wm3 m;
    public final xz3 n;
    public final boolean o;

    public gy3(Executor executor, CameraCharacteristics cameraCharacteristics, la2 la2Var, xz3 xz3Var) {
        if (a11.b(LowMemoryQuirk.class) != null) {
            this.a = b70.e(executor);
        } else {
            this.a = executor;
        }
        this.b = la2Var;
        this.c = cameraCharacteristics;
        this.n = xz3Var;
        this.o = xz3Var.a(IncorrectJpegMetadataQuirk.class);
    }

    public static /* synthetic */ void a(hy3 hy3Var, i62$h i62_h) {
        hy3Var.q(i62_h);
    }

    public static /* synthetic */ void b(gy3 gy3Var, gy3$b gy3_b) {
        gy3Var.getClass();
        if (gy3_b.b().l()) {
            gy3_b.a().close();
        } else {
            gy3Var.a.execute(new fy3(gy3Var, gy3_b));
        }
    }

    public static /* synthetic */ void c(hy3 hy3Var, c cVar) {
        hy3Var.r(cVar);
    }

    public static /* synthetic */ void d(gy3 gy3Var, gy3$b gy3_b) {
        gy3Var.getClass();
        if (!gy3_b.b().l()) {
            gy3Var.a.execute(new ey3(gy3Var, gy3_b));
        } else {
            wn2.l("ProcessingNode", "The postview image is closed due to request aborted");
            gy3_b.a().close();
        }
    }

    public static /* synthetic */ void e(gy3 gy3Var, gy3$b gy3_b) {
        gy3Var.m(gy3_b);
    }

    public static /* synthetic */ void f(hy3 hy3Var, Bitmap bitmap) {
        hy3Var.t(bitmap);
    }

    public static /* synthetic */ void g(hy3 hy3Var, m62 m62Var) {
        hy3Var.u(m62Var);
    }

    public static /* synthetic */ void h(gy3 gy3Var, gy3$b gy3_b) {
        gy3Var.k(gy3_b);
    }

    public final ap3 i(ap3 ap3Var, int i) {
        hw3.i(t72.i(ap3Var.e()));
        ap3 ap3Var2 = (ap3) this.i.apply(ap3Var);
        wm3 wm3Var = this.m;
        if (wm3Var != null) {
            ap3Var2 = (ap3) wm3Var.apply(ap3Var2);
        }
        return (ap3) this.g.apply(sq$b.c(ap3Var2, i));
    }

    public c j(gy3$b gy3_b) {
        hy3 hy3VarB = gy3_b.b();
        ap3 ap3Var = (ap3) this.e.apply(gy3_b);
        List listC = this.d.c();
        hw3.a(!listC.isEmpty());
        int iIntValue = ((Integer) listC.get(0)).intValue();
        if ((ap3Var.e() == 35 || this.m != null || this.o) && iIntValue == 256) {
            ap3 ap3VarI = (ap3) this.f.apply(z52$a.c(ap3Var, hy3VarB.c()));
            if (this.m != null) {
                ap3VarI = i(ap3VarI, hy3VarB.c());
            }
            ap3Var = (ap3) this.k.apply(ap3VarI);
        }
        c cVar = (c) this.j.apply(ap3Var);
        if (listC.size() > 1) {
            hy3VarB.k().u(cVar.getFormat(), true);
        }
        return cVar;
    }

    public void k(gy3$b gy3_b) {
        hy3 hy3VarB = gy3_b.b();
        try {
            boolean z = true;
            if (this.d.c().size() <= 1) {
                z = false;
            }
            if (gy3_b.b().m()) {
                b70.c().execute(new yx3(hy3VarB, j(gy3_b)));
                return;
            }
            i62$h i62_hL = l(gy3_b);
            if (z && !hy3VarB.k().s()) {
                return;
            }
            b70.c().execute(new zx3(hy3VarB, i62_hL));
        } catch (OutOfMemoryError e) {
            o(hy3VarB, new m62(0, "Processing failed due to low memory.", e));
        } catch (RuntimeException e2) {
            o(hy3VarB, new m62(0, "Processing failed.", e2));
        } catch (m62 e3) {
            o(hy3VarB, e3);
        }
    }

    public i62$h l(gy3$b gy3_b) {
        List listC = this.d.c();
        hw3.a(!listC.isEmpty());
        Integer num = (Integer) listC.get(0);
        int iIntValue = num.intValue();
        hw3.b(t72.i(iIntValue) || t72.j(iIntValue), String.format("On-disk capture only support JPEG and JPEG/R and RAW output formats. Output format: %s", num));
        hy3 hy3VarB = gy3_b.b();
        hy3VarB.d();
        hw3.b(false, "OutputFileOptions cannot be empty");
        ap3 ap3Var = (ap3) this.e.apply(gy3_b);
        if (listC.size() <= 1) {
            if (iIntValue != 32) {
                hy3VarB.d();
                throw null;
            }
            hy3VarB.d();
            throw null;
        }
        hy3VarB.d();
        hw3.b(false, "The number of OutputFileOptions for simultaneous capture should be at least two");
        if (ap3Var.e() != 32) {
            hy3VarB.g();
            throw null;
        }
        hy3VarB.d();
        throw null;
    }

    public void m(gy3$b gy3_b) {
        hy3 hy3VarB = gy3_b.b();
        try {
            ap3 ap3Var = (ap3) this.e.apply(gy3_b);
            int iE = ap3Var.e();
            hw3.b(iE == 35 || iE == 256 || iE == 4101, String.format("Postview only supports to convert YUV, JPEG and JPEG_R format image to the postview output bitmap. Image format: %s", Integer.valueOf(iE)));
            b70.c().execute(new ay3(hy3VarB, (Bitmap) this.l.apply(ap3Var)));
        } catch (Exception e) {
            gy3_b.a().close();
            wn2.d("ProcessingNode", "process postview input packet failed.", e);
        }
    }

    public final void o(hy3 hy3Var, m62 m62Var) {
        b70.c().execute(new by3(hy3Var, m62Var));
    }

    public Void p(gy3$a gy3_a) {
        this.d = gy3_a;
        gy3_a.a().a(new cy3(this));
        gy3_a.d().a(new dy3(this));
        this.e = new xx3();
        this.f = new z52(this.n);
        this.i = new bh2();
        this.g = new sq();
        this.h = new ch2();
        this.j = new fh2();
        this.l = new y52();
        if (gy3_a.b() != 35 && !this.o) {
            return null;
        }
        this.k = new dh2();
        return null;
    }

    public void n() {
    }

    public gy3(Executor executor, CameraCharacteristics cameraCharacteristics, la2 la2Var) {
        this(executor, cameraCharacteristics, la2Var, a11.c());
    }
}
