package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class rj extends q82 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public rj(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    @Override // defpackage.q82, defpackage.oi5
    public float a() {
        return this.b;
    }

    @Override // defpackage.q82, defpackage.oi5
    public float b() {
        return this.d;
    }

    @Override // defpackage.q82, defpackage.oi5
    public float c() {
        return this.c;
    }

    @Override // defpackage.q82, defpackage.oi5
    public float d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q82) {
            q82 q82Var = (q82) obj;
            if (Float.floatToIntBits(this.a) == Float.floatToIntBits(q82Var.d()) && Float.floatToIntBits(this.b) == Float.floatToIntBits(q82Var.a()) && Float.floatToIntBits(this.c) == Float.floatToIntBits(q82Var.c()) && Float.floatToIntBits(this.d) == Float.floatToIntBits(q82Var.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.d) ^ ((((((Float.floatToIntBits(this.a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.b)) * 1000003) ^ Float.floatToIntBits(this.c)) * 1000003);
    }

    public String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.a + ", maxZoomRatio=" + this.b + ", minZoomRatio=" + this.c + ", linearZoom=" + this.d + "}";
    }
}
