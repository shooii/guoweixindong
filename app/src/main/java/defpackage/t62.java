package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class t62 extends wy1 {
    public static final t62$a i = new t62$a(null);
    public final int g;
    public final li1 h = li1.IMAGE_FORMAT;

    public t62(int i2) {
        this.g = i2;
    }

    @Override // defpackage.wy1
    public li1 b() {
        return this.h;
    }

    public final int e() {
        return this.g;
    }

    public final String f() {
        int i2 = this.g;
        if (i2 == 0) {
            return "JPEG";
        }
        if (i2 == 1) {
            return "JPEG_R";
        }
        return "UNDEFINED(" + this.g + ')';
    }

    public String toString() {
        return "ImageFormatFeature(imageCaptureOutputFormat=" + f() + ')';
    }
}
