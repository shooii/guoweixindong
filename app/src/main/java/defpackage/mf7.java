package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class mf7 extends of7 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public mf7(float f, float f2, float f3, float f4, float f5) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    @Override // defpackage.of7
    public final float a() {
        return 0.0f;
    }

    @Override // defpackage.of7
    public final float b() {
        return this.c;
    }

    @Override // defpackage.of7
    public final float c() {
        return this.a;
    }

    @Override // defpackage.of7
    public final float d() {
        return this.d;
    }

    @Override // defpackage.of7
    public final float e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof of7) {
            of7 of7Var = (of7) obj;
            if (Float.floatToIntBits(this.a) == Float.floatToIntBits(of7Var.c()) && Float.floatToIntBits(this.b) == Float.floatToIntBits(of7Var.e()) && Float.floatToIntBits(this.c) == Float.floatToIntBits(of7Var.b()) && Float.floatToIntBits(this.d) == Float.floatToIntBits(of7Var.d())) {
                int iFloatToIntBits = Float.floatToIntBits(0.0f);
                of7Var.a();
                if (iFloatToIntBits == Float.floatToIntBits(0.0f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((Float.floatToIntBits(this.a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.b)) * 1000003) ^ Float.floatToIntBits(this.c);
        return ((Float.floatToIntBits(this.d) ^ (iFloatToIntBits * 1000003)) * 1000003) ^ Float.floatToIntBits(0.0f);
    }

    public final String toString() {
        return "PredictedArea{xMin=" + this.a + ", yMin=" + this.b + ", xMax=" + this.c + ", yMax=" + this.d + ", confidenceScore=0.0}";
    }
}
