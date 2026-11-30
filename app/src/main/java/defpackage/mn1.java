package defpackage;

import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.lang.reflect.Field;
import java.text.DecimalFormat;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class mn1 extends gm1 {
    /* JADX WARN: Illegal instructions before constructor call */
    public mn1(String str, int i, long j, String str2, String str3, Field field) {
        Class cls = Float.TYPE;
        super(str, i, j, str2, str3, cls, cls, field, null);
    }

    @Override // defpackage.gm1
    public Object a(Object obj) {
        return Float.valueOf(y(obj));
    }

    @Override // defpackage.gm1
    public boolean l(ig2 ig2Var, Object obj) {
        v(ig2Var, y(obj));
        return true;
    }

    @Override // defpackage.gm1
    public void x(ig2 ig2Var, Object obj) {
        float fY = y(obj);
        DecimalFormat decimalFormat = this.g;
        if (decimalFormat != null) {
            ig2Var.g1(fY, decimalFormat);
        } else {
            ig2Var.f1(fY);
        }
    }

    public float y(Object obj) {
        if (obj == null) {
            le2.a("field.get error, ", this.a);
            return BitmapDescriptorFactory.HUE_RED;
        }
        try {
            long j = this.k;
            return j != -1 ? md2.a.getFloat(obj, j) : this.i.getFloat(obj);
        } catch (IllegalAccessException | IllegalArgumentException e) {
            fm1.a("field.get error, ", this.a, e);
            return BitmapDescriptorFactory.HUE_RED;
        }
    }
}
