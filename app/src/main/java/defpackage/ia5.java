package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ia5 extends wy1 {
    public static final ia5$a i = new ia5$a(null);
    public static final ia5$b j = ia5$b.OFF;
    public final ia5$b g;
    public final li1 h;

    public ia5(ia5$b ia5_b) {
        ia5_b.getClass();
        this.g = ia5_b;
        this.h = li1.VIDEO_STABILIZATION;
    }

    @Override // defpackage.wy1
    public li1 b() {
        return this.h;
    }

    public final ia5$b e() {
        return this.g;
    }

    public String toString() {
        return "VideoStabilizationFeature(mode=" + this.g.name() + ')';
    }
}
