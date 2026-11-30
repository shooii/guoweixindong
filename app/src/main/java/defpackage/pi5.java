package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class pi5 implements oi5 {
    public float a;
    public final float b;
    public final float c;
    public float d;

    public pi5(float f, float f2) {
        this.b = f;
        this.c = f2;
    }

    @Override // defpackage.oi5
    public float a() {
        return this.b;
    }

    @Override // defpackage.oi5
    public float b() {
        return this.d;
    }

    @Override // defpackage.oi5
    public float c() {
        return this.c;
    }

    @Override // defpackage.oi5
    public float d() {
        return this.a;
    }

    public void e(float f) {
        float f2 = this.b;
        if (f <= f2) {
            float f3 = this.c;
            if (f >= f3) {
                this.a = f;
                this.d = k3.y(f, f3, f2);
                return;
            }
        }
        throw new IllegalArgumentException("Requested zoomRatio " + f + " is not within valid range [" + this.c + " , " + this.b + "]");
    }
}
