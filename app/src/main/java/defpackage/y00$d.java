package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;
import androidx.camera.core.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class y00$d {
    public static final long j = 1000000000;
    public static final long k = 5000000000L;
    public final int a;
    public final Executor b;
    public final ScheduledExecutorService c;
    public final mz d;
    public final po3 e;
    public final boolean f;
    public long g = j;
    public final List h = new ArrayList();
    public final y00$e i = new y00$d$a(this);

    public y00$d(int i, Executor executor, ScheduledExecutorService scheduledExecutorService, mz mzVar, boolean z, po3 po3Var) {
        this.a = i;
        this.b = executor;
        this.c = scheduledExecutorService;
        this.d = mzVar;
        this.f = z;
        this.e = po3Var;
    }

    public static /* synthetic */ yl2 a(y00$d y00_d, int i, TotalCaptureResult totalCaptureResult) {
        if (!y00_d.d.d0() && y00.e(i, totalCaptureResult)) {
            y00_d.l(k);
        }
        return y00_d.i.a(totalCaptureResult);
    }

    public static /* synthetic */ yl2 b(y00$d y00_d, List list, int i, TotalCaptureResult totalCaptureResult) {
        return y00_d.m(list, i);
    }

    public static /* synthetic */ boolean c(TotalCaptureResult totalCaptureResult) {
        return y00.d(totalCaptureResult, false);
    }

    public static /* synthetic */ yl2 d(y00$d y00_d, Boolean bool) {
        y00_d.getClass();
        return Boolean.TRUE.equals(bool) ? y00.i(y00_d.g, y00_d.c, y00_d.d, new g10()) : vw1.p(null);
    }

    public static /* synthetic */ Object e(y00$d y00_d, o70$a o70_a, iy$a iy_a) {
        y00_d.getClass();
        o70_a.c(new y00$d$b(y00_d, iy_a));
        return "submitStillCapture";
    }

    public void f(y00$e y00_e) {
        this.h.add(y00_e);
    }

    public final void g(o70$a o70_a) {
        k20$a k20_a = new k20$a();
        k20_a.f(CaptureRequest.CONTROL_AE_MODE, 3);
        o70_a.e(k20_a.c());
    }

    public final void h(o70$a o70_a, o70 o70Var) {
        int i;
        if (this.a != 3 || this.f) {
            i = (o70Var.k() == -1 || o70Var.k() == 5) ? 2 : -1;
        } else {
            i = 4;
        }
        if (i != -1) {
            o70_a.t(i);
        }
        wn2.a("Camera2CapturePipeline", "applyStillCaptureTemplate: templateToModify = " + i);
    }

    public yl2 i(List list, int i) {
        lw1 lw1VarF = lw1.b(k(i)).f(new b10(this, list, i), this.b);
        lw1VarF.a(new c10(this), this.b);
        return lw1VarF;
    }

    public void j() {
        this.i.c();
    }

    public yl2 k(int i) {
        yl2 yl2VarP = vw1.p(null);
        if (this.h.isEmpty()) {
            return yl2VarP;
        }
        return lw1.b(this.i.b() ? y00.j(this.d, null) : vw1.p(null)).f(new e10(this, i), this.b).f(new f10(this), this.b);
    }

    public final void l(long j2) {
        this.g = j2;
    }

    public yl2 m(List list, int i) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            o70 o70Var = (o70) it.next();
            o70$a o70_aJ = o70$a.j(o70Var);
            f30 f30VarA = null;
            if (o70Var.k() == 5 && !this.d.Z().h() && !this.d.Z().b()) {
                c cVarF = this.d.Z().f();
                if (cVarF != null) {
                    if (this.d.Z().g(cVarF)) {
                        f30VarA = h30.a(cVarF.L());
                    } else {
                        wn2.c("Camera2CapturePipeline", "Failed to enqueue image to image writer");
                    }
                    if (f30VarA == null) {
                        cVarF.close();
                    }
                } else {
                    wn2.a("Camera2CapturePipeline", "ZSL capture skipped due to no valid buffer image");
                }
            }
            if (f30VarA != null) {
                o70_aJ.n(f30VarA);
            } else {
                h(o70_aJ, o70Var);
            }
            if (this.e.c(i)) {
                g(o70_aJ);
            }
            arrayList.add(iy.a(new d10(this, o70_aJ)));
            arrayList2.add(o70_aJ.h());
        }
        this.d.s0(arrayList2);
        return vw1.k(arrayList);
    }
}
