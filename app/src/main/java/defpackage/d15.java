package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.TotalCaptureResult;
import android.os.Build$VERSION;
import androidx.lifecycle.l;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class d15 {
    public final mz a;
    public final f33 b;
    public final f33 c;
    public final boolean d;
    public final Executor e;
    public boolean f;
    public boolean g;
    public int h;
    public int i;
    public iy$a j;
    public iy$a k;
    public boolean l;

    public d15(mz mzVar, r30 r30Var, Executor executor) {
        this.a = mzVar;
        this.e = executor;
        Objects.requireNonNull(r30Var);
        boolean zA = oq1.a(new r00(r30Var));
        this.d = zA;
        boolean zH = r30Var.h();
        this.g = zH;
        int iC = (zA && zH) ? r30Var.c() : 0;
        this.h = iC;
        this.i = iC;
        this.b = new f33(0);
        this.c = new f33(Integer.valueOf(this.h));
        mzVar.B(new b15(this));
    }

    public static /* synthetic */ void a(d15 d15Var, iy$a iy_a, int i) {
        d15Var.e(iy_a, i);
    }

    public static /* synthetic */ boolean b(d15 d15Var, TotalCaptureResult totalCaptureResult) {
        Integer num;
        if (d15Var.k != null) {
            Integer num2 = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
            if ((num2 != null && num2.intValue() == 2) == d15Var.l) {
                d15Var.k.c(null);
                d15Var.k = null;
            }
        }
        if (d15Var.g && Build$VERSION.SDK_INT >= 35 && d15Var.j != null && (num = (Integer) totalCaptureResult.get(CaptureResult.FLASH_STRENGTH_LEVEL)) != null && num.intValue() == d15Var.i) {
            d15Var.j.c(null);
            d15Var.j = null;
        }
        return false;
    }

    public static /* synthetic */ Object c(d15 d15Var, int i, boolean z, iy$a iy_a) {
        d15Var.e.execute(new c15(d15Var, iy_a, i));
        return "enableTorch: " + z;
    }

    public yl2 d(boolean z) {
        if (this.d) {
            k(z ? 1 : 0);
            return iy.a(new a15(this, z ? 1 : 0, z));
        }
        wn2.a("TorchControl", "Unable to enableTorch due to there is no flash unit.");
        return vw1.n(new IllegalStateException("No flash unit"));
    }

    public void e(iy$a iy_a, int i) {
        if (!this.d) {
            if (iy_a != null) {
                iy_a.f(new IllegalStateException("No flash unit"));
                return;
            }
            return;
        }
        if (!this.f) {
            k(0);
            if (iy_a != null) {
                iy_a.f(new z30$a("Camera is not active."));
                return;
            }
            return;
        }
        if (this.a.d0()) {
            if (iy_a != null) {
                iy_a.f(new IllegalStateException("Torch can not be enabled when low-light boost is on!"));
                return;
            }
            return;
        }
        this.l = i != 0;
        this.a.F(i);
        k(i);
        iy$a iy_a2 = this.k;
        if (iy_a2 != null) {
            iy_a2.f(new z30$a("There is a new enableTorch being set"));
        }
        this.k = iy_a;
    }

    public void f() {
        if (this.l) {
            this.l = false;
            k(0);
        }
    }

    public l g() {
        return this.b;
    }

    public l h() {
        return this.c;
    }

    public void i(boolean z) {
        if (this.f == z) {
            return;
        }
        this.f = z;
        if (z) {
            return;
        }
        if (this.l) {
            this.l = false;
            this.i = this.h;
            this.a.F(0);
            k(0);
            j(this.c, Integer.valueOf(this.h));
        }
        iy$a iy_a = this.k;
        if (iy_a != null) {
            iy_a.f(new z30$a("Camera is not active."));
            this.k = null;
        }
        iy$a iy_a2 = this.j;
        if (iy_a2 != null) {
            iy_a2.f(new z30$a("Camera is not active."));
            this.j = null;
        }
    }

    public final void j(f33 f33Var, Object obj) {
        if (wy4.d()) {
            f33Var.n(obj);
        } else {
            f33Var.l(obj);
        }
    }

    public final void k(int i) {
        j(this.b, Integer.valueOf(i != 1 ? 0 : 1));
    }
}
