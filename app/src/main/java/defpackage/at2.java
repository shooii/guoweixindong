package defpackage;

import android.opengl.Matrix;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class at2 {
    public static final float[] a = new float[16];

    public static void a(float[] fArr, float f, float f2) {
        Matrix.translateM(fArr, 0, -f, -f2, BitmapDescriptorFactory.HUE_RED);
    }

    public static void b(float[] fArr, float f, float f2) {
        Matrix.translateM(fArr, 0, f, f2, BitmapDescriptorFactory.HUE_RED);
    }

    public static void c(float[] fArr, float f, float f2, float f3) {
        b(fArr, f2, f3);
        Matrix.rotateM(fArr, 0, f, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 1.0f);
        a(fArr, f2, f3);
    }

    public static void d(float[] fArr, float f) {
        b(fArr, BitmapDescriptorFactory.HUE_RED, f);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        a(fArr, BitmapDescriptorFactory.HUE_RED, f);
    }
}
