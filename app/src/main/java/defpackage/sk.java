package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sk extends cw4 {
    public final Executor c;
    public final i62$e d;
    public final Rect e;
    public final Matrix f;
    public final int g;
    public final int h;
    public final int i;
    public final boolean j;
    public final List k;

    public sk(Executor executor, i62$e i62_e, i62$f i62_f, i62$g i62_g, i62$g i62_g2, Rect rect, Matrix matrix, int i, int i2, int i3, boolean z, List list) {
        if (executor == null) {
            lj5.a("Null appExecutor");
            throw null;
        }
        this.c = executor;
        this.d = i62_e;
        if (rect == null) {
            lj5.a("Null cropRect");
            throw null;
        }
        this.e = rect;
        if (matrix == null) {
            lj5.a("Null sensorToBufferTransform");
            throw null;
        }
        this.f = matrix;
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.j = z;
        if (list != null) {
            this.k = list;
        } else {
            lj5.a("Null sessionConfigCameraCaptureCallbacks");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        i62$e i62_e;
        if (obj == this) {
            return true;
        }
        if (obj instanceof cw4) {
            cw4 cw4Var = (cw4) obj;
            if (this.c.equals(cw4Var.g()) && ((i62_e = this.d) != null ? i62_e.equals(cw4Var.j()) : cw4Var.j() == null)) {
                cw4Var.l();
                cw4Var.m();
                cw4Var.o();
                if (this.e.equals(cw4Var.i()) && this.f.equals(cw4Var.p()) && this.g == cw4Var.n() && this.h == cw4Var.k() && this.i == cw4Var.h() && this.j == cw4Var.t() && this.k.equals(cw4Var.q())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.cw4
    public Executor g() {
        return this.c;
    }

    @Override // defpackage.cw4
    public int h() {
        return this.i;
    }

    public int hashCode() {
        int iHashCode = (this.c.hashCode() ^ 1000003) * 1000003;
        i62$e i62_e = this.d;
        return this.k.hashCode() ^ ((((((((((((((iHashCode ^ (i62_e == null ? 0 : i62_e.hashCode())) * 1525764945) ^ this.e.hashCode()) * 1000003) ^ this.f.hashCode()) * 1000003) ^ this.g) * 1000003) ^ this.h) * 1000003) ^ this.i) * 1000003) ^ (this.j ? 1231 : 1237)) * 1000003);
    }

    @Override // defpackage.cw4
    public Rect i() {
        return this.e;
    }

    @Override // defpackage.cw4
    public i62$e j() {
        return this.d;
    }

    @Override // defpackage.cw4
    public int k() {
        return this.h;
    }

    @Override // defpackage.cw4
    public i62$f l() {
        return null;
    }

    @Override // defpackage.cw4
    public i62$g m() {
        return null;
    }

    @Override // defpackage.cw4
    public int n() {
        return this.g;
    }

    @Override // defpackage.cw4
    public i62$g o() {
        return null;
    }

    @Override // defpackage.cw4
    public Matrix p() {
        return this.f;
    }

    @Override // defpackage.cw4
    public List q() {
        return this.k;
    }

    @Override // defpackage.cw4
    public boolean t() {
        return this.j;
    }

    public String toString() {
        return "TakePictureRequest{appExecutor=" + this.c + ", inMemoryCallback=" + this.d + ", onDiskCallback=null, outputFileOptions=null, secondaryOutputFileOptions=null, cropRect=" + this.e + ", sensorToBufferTransform=" + this.f + ", rotationDegrees=" + this.g + ", jpegQuality=" + this.h + ", captureMode=" + this.i + ", simultaneousCapture=" + this.j + ", sessionConfigCameraCaptureCallbacks=" + this.k + "}";
    }
}
