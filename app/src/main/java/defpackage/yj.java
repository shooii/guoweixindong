package defpackage;

import android.opengl.EGLSurface;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class yj extends mo3 {
    public final EGLSurface a;
    public final int b;
    public final int c;

    public yj(EGLSurface eGLSurface, int i, int i2) {
        if (eGLSurface == null) {
            lj5.a("Null eglSurface");
            throw null;
        }
        this.a = eGLSurface;
        this.b = i;
        this.c = i2;
    }

    @Override // defpackage.mo3
    public EGLSurface a() {
        return this.a;
    }

    @Override // defpackage.mo3
    public int b() {
        return this.c;
    }

    @Override // defpackage.mo3
    public int c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof mo3) {
            mo3 mo3Var = (mo3) obj;
            if (this.a.equals(mo3Var.a()) && this.b == mo3Var.c() && this.c == mo3Var.b()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.c ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003);
    }

    public String toString() {
        return "OutputSurface{eglSurface=" + this.a + ", width=" + this.b + ", height=" + this.c + "}";
    }
}
