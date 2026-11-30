package defpackage;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cj extends k60 {
    public final Executor a;
    public final Handler b;

    public cj(Executor executor, Handler handler) {
        if (executor == null) {
            lj5.a("Null cameraExecutor");
            throw null;
        }
        this.a = executor;
        if (handler != null) {
            this.b = handler;
        } else {
            lj5.a("Null schedulerHandler");
            throw null;
        }
    }

    @Override // defpackage.k60
    public Executor b() {
        return this.a;
    }

    @Override // defpackage.k60
    public Handler c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof k60) {
            k60 k60Var = (k60) obj;
            if (this.a.equals(k60Var.b()) && this.b.equals(k60Var.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public String toString() {
        return "CameraThreadConfig{cameraExecutor=" + this.a + ", schedulerHandler=" + this.b + "}";
    }
}
