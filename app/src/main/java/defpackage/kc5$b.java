package defpackage;

import android.graphics.Rect;
import android.util.Property;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class kc5$b extends Property {
    public kc5$b(Class cls, String str) {
        super(cls, str);
    }

    public Rect a(View view) {
        return va5.r(view);
    }

    public void b(View view, Rect rect) {
        va5.i0(view, rect);
    }

    @Override // android.util.Property
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return a((View) obj);
    }

    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
        b((View) obj, (Rect) obj2);
    }
}
