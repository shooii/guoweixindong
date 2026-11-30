package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h05 implements Function {
    public final Float a;

    public h05(Float f) {
        this.a = f;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        if (obj == null) {
            return this.a;
        }
        if (obj instanceof Boolean) {
            return Float.valueOf(((Boolean) obj).booleanValue() ? 1.0f : BitmapDescriptorFactory.HUE_RED);
        }
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        le2.a("can not cast to Float ", obj.getClass());
        return null;
    }
}
