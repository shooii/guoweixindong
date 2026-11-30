package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ry1$a {
    public final int[] a;
    public final float[] b;

    public ry1$a(List list, List list2) {
        int size = list.size();
        this.a = new int[size];
        this.b = new float[size];
        for (int i = 0; i < size; i++) {
            this.a[i] = ((Integer) list.get(i)).intValue();
            this.b[i] = ((Float) list2.get(i)).floatValue();
        }
    }

    public ry1$a(int i, int i2) {
        this.a = new int[]{i, i2};
        this.b = new float[]{BitmapDescriptorFactory.HUE_RED, 1.0f};
    }

    public ry1$a(int i, int i2, int i3) {
        this.a = new int[]{i, i2, i3};
        this.b = new float[]{BitmapDescriptorFactory.HUE_RED, 0.5f, 1.0f};
    }
}
