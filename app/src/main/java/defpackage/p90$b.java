package defpackage;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.Property;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p90$b extends Property {
    public Rect a;

    public p90$b(Class cls, String str) {
        super(cls, str);
        this.a = new Rect();
    }

    public PointF a(Drawable drawable) {
        drawable.copyBounds(this.a);
        Rect rect = this.a;
        return new PointF(rect.left, rect.top);
    }

    public void b(Drawable drawable, PointF pointF) {
        drawable.copyBounds(this.a);
        this.a.offsetTo(Math.round(pointF.x), Math.round(pointF.y));
        drawable.setBounds(this.a);
    }

    @Override // android.util.Property
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return a((Drawable) obj);
    }

    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
        b((Drawable) obj, (PointF) obj2);
    }
}
