package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class zj extends ap3 {
    public final Object a;
    public final la1 b;
    public final int c;
    public final Size d;
    public final Rect e;
    public final int f;
    public final Matrix g;
    public final f30 h;

    public zj(Object obj, la1 la1Var, int i, Size size, Rect rect, int i2, Matrix matrix, f30 f30Var) {
        if (obj == null) {
            lj5.a("Null data");
            throw null;
        }
        this.a = obj;
        this.b = la1Var;
        this.c = i;
        if (size == null) {
            lj5.a("Null size");
            throw null;
        }
        this.d = size;
        if (rect == null) {
            lj5.a("Null cropRect");
            throw null;
        }
        this.e = rect;
        this.f = i2;
        if (matrix == null) {
            lj5.a("Null sensorToBufferTransform");
            throw null;
        }
        this.g = matrix;
        if (f30Var != null) {
            this.h = f30Var;
        } else {
            lj5.a("Null cameraCaptureResult");
            throw null;
        }
    }

    @Override // defpackage.ap3
    public f30 a() {
        return this.h;
    }

    @Override // defpackage.ap3
    public Rect b() {
        return this.e;
    }

    @Override // defpackage.ap3
    public Object c() {
        return this.a;
    }

    @Override // defpackage.ap3
    public la1 d() {
        return this.b;
    }

    @Override // defpackage.ap3
    public int e() {
        return this.c;
    }

    public boolean equals(Object obj) {
        la1 la1Var;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ap3) {
            ap3 ap3Var = (ap3) obj;
            if (this.a.equals(ap3Var.c()) && ((la1Var = this.b) != null ? la1Var.equals(ap3Var.d()) : ap3Var.d() == null) && this.c == ap3Var.e() && this.d.equals(ap3Var.h()) && this.e.equals(ap3Var.b()) && this.f == ap3Var.f() && this.g.equals(ap3Var.g()) && this.h.equals(ap3Var.a())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ap3
    public int f() {
        return this.f;
    }

    @Override // defpackage.ap3
    public Matrix g() {
        return this.g;
    }

    @Override // defpackage.ap3
    public Size h() {
        return this.d;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        la1 la1Var = this.b;
        return this.h.hashCode() ^ ((((((((((((iHashCode ^ (la1Var == null ? 0 : la1Var.hashCode())) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003) ^ this.f) * 1000003) ^ this.g.hashCode()) * 1000003);
    }

    public String toString() {
        return "Packet{data=" + this.a + ", exif=" + this.b + ", format=" + this.c + ", size=" + this.d + ", cropRect=" + this.e + ", rotationDegrees=" + this.f + ", sensorToBufferTransform=" + this.g + ", cameraCaptureResult=" + this.h + "}";
    }
}
