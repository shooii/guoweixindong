package defpackage;

import android.util.ArrayMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mz$a extends u20 {
    public Set a = new HashSet();
    public Map b = new ArrayMap();

    public static /* synthetic */ void e(u20 u20Var, int i, w20 w20Var) {
        u20Var.c(i, w20Var);
    }

    public static /* synthetic */ void f(u20 u20Var, int i, f30 f30Var) {
        u20Var.b(i, f30Var);
    }

    public static /* synthetic */ void g(u20 u20Var, int i) {
        u20Var.a(i);
    }

    @Override // defpackage.u20
    public void a(int i) {
        for (u20 u20Var : this.a) {
            try {
                ((Executor) this.b.get(u20Var)).execute(new lz(u20Var, i));
            } catch (RejectedExecutionException e) {
                wn2.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCancelled.", e);
            }
        }
    }

    @Override // defpackage.u20
    public void b(int i, f30 f30Var) {
        for (u20 u20Var : this.a) {
            try {
                ((Executor) this.b.get(u20Var)).execute(new kz(u20Var, i, f30Var));
            } catch (RejectedExecutionException e) {
                wn2.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureCompleted.", e);
            }
        }
    }

    @Override // defpackage.u20
    public void c(int i, w20 w20Var) {
        for (u20 u20Var : this.a) {
            try {
                ((Executor) this.b.get(u20Var)).execute(new jz(u20Var, i, w20Var));
            } catch (RejectedExecutionException e) {
                wn2.d("Camera2CameraControlImp", "Executor rejected to invoke onCaptureFailed.", e);
            }
        }
    }

    public void h(Executor executor, u20 u20Var) {
        this.a.add(u20Var);
        this.b.put(u20Var, executor);
    }

    public void i(u20 u20Var) {
        this.a.remove(u20Var);
        this.b.remove(u20Var);
    }
}
