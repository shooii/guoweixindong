package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class hj extends uv0$b {
    public final int a;
    public final int b;
    public final iy$a c;

    public hj(int i, int i2, iy$a iy_a) {
        this.a = i;
        this.b = i2;
        if (iy_a != null) {
            this.c = iy_a;
        } else {
            lj5.a("Null completer");
            throw null;
        }
    }

    @Override // defpackage.uv0$b
    public iy$a a() {
        return this.c;
    }

    @Override // defpackage.uv0$b
    public int b() {
        return this.a;
    }

    @Override // defpackage.uv0$b
    public int c() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof uv0$b) {
            uv0$b uv0_b = (uv0$b) obj;
            if (this.a == uv0_b.b() && this.b == uv0_b.c() && this.c.equals(uv0_b.a())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.c.hashCode() ^ ((((this.a ^ 1000003) * 1000003) ^ this.b) * 1000003);
    }

    public String toString() {
        return "PendingSnapshot{jpegQuality=" + this.a + ", rotationDegrees=" + this.b + ", completer=" + this.c + "}";
    }
}
