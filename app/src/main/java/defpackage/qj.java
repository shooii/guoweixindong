package defpackage;

import android.graphics.Matrix;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class qj extends g82 {
    public final pv4 a;
    public final long b;
    public final int c;
    public final Matrix d;
    public final int e;

    public qj(pv4 pv4Var, long j, int i, Matrix matrix, int i2) {
        if (pv4Var == null) {
            lj5.a("Null tagBundle");
            throw null;
        }
        this.a = pv4Var;
        this.b = j;
        this.c = i;
        if (matrix == null) {
            lj5.a("Null sensorToBufferTransformMatrix");
            throw null;
        }
        this.d = matrix;
        this.e = i2;
    }

    @Override // defpackage.g82, defpackage.v62
    public int b() {
        return this.e;
    }

    @Override // defpackage.g82, defpackage.v62
    public pv4 c() {
        return this.a;
    }

    @Override // defpackage.g82, defpackage.v62
    public long d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof g82) {
            g82 g82Var = (g82) obj;
            if (this.a.equals(g82Var.c()) && this.b == g82Var.d() && this.c == g82Var.f() && this.d.equals(g82Var.g()) && this.e == g82Var.b()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.g82
    public int f() {
        return this.c;
    }

    @Override // defpackage.g82
    public Matrix g() {
        return this.d;
    }

    public int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        long j = this.b;
        return this.e ^ ((((((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ this.c) * 1000003) ^ this.d.hashCode()) * 1000003);
    }

    public String toString() {
        return "ImmutableImageInfo{tagBundle=" + this.a + ", timestamp=" + this.b + ", rotationDegrees=" + this.c + ", sensorToBufferTransformMatrix=" + this.d + ", flashState=" + this.e + "}";
    }
}
