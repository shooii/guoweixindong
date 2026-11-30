package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class pk extends wt4$h {
    public final Rect a;
    public final int b;
    public final int c;
    public final boolean d;
    public final Matrix e;
    public final boolean f;

    public pk(Rect rect, int i, int i2, boolean z, Matrix matrix, boolean z2) {
        if (rect == null) {
            lj5.a("Null getCropRect");
            throw null;
        }
        this.a = rect;
        this.b = i;
        this.c = i2;
        this.d = z;
        if (matrix == null) {
            lj5.a("Null getSensorToBufferTransform");
            throw null;
        }
        this.e = matrix;
        this.f = z2;
    }

    @Override // defpackage.wt4$h
    public Rect a() {
        return this.a;
    }

    @Override // defpackage.wt4$h
    public int b() {
        return this.b;
    }

    @Override // defpackage.wt4$h
    public Matrix c() {
        return this.e;
    }

    @Override // defpackage.wt4$h
    public int d() {
        return this.c;
    }

    @Override // defpackage.wt4$h
    public boolean e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof wt4$h) {
            wt4$h wt4_h = (wt4$h) obj;
            if (this.a.equals(wt4_h.a()) && this.b == wt4_h.b() && this.c == wt4_h.d() && this.d == wt4_h.e() && this.e.equals(wt4_h.c()) && this.f == wt4_h.f()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.wt4$h
    public boolean f() {
        return this.f;
    }

    public int hashCode() {
        return ((((((((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ this.c) * 1000003) ^ (this.d ? 1231 : 1237)) * 1000003) ^ this.e.hashCode()) * 1000003) ^ (this.f ? 1231 : 1237);
    }

    public String toString() {
        return "TransformationInfo{getCropRect=" + this.a + ", getRotationDegrees=" + this.b + ", getTargetRotation=" + this.c + ", hasCameraTransform=" + this.d + ", getSensorToBufferTransform=" + this.e + ", isMirroring=" + this.f + "}";
    }
}
