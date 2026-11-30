package defpackage;

import android.content.Context;
import android.os.Build$VERSION;
import android.util.AttributeSet;
import android.widget.EdgeEffect;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class d61 {
    public static EdgeEffect a(Context context, AttributeSet attributeSet) {
        return Build$VERSION.SDK_INT >= 31 ? d61$b.a(context, attributeSet) : new EdgeEffect(context);
    }

    public static float b(EdgeEffect edgeEffect) {
        return Build$VERSION.SDK_INT >= 31 ? d61$b.b(edgeEffect) : BitmapDescriptorFactory.HUE_RED;
    }

    public static void c(EdgeEffect edgeEffect, float f, float f2) {
        d61$a.a(edgeEffect, f, f2);
    }

    public static float d(EdgeEffect edgeEffect, float f, float f2) {
        if (Build$VERSION.SDK_INT >= 31) {
            return d61$b.c(edgeEffect, f, f2);
        }
        c(edgeEffect, f, f2);
        return f;
    }
}
