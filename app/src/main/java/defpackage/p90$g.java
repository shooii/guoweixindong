package defpackage;

import android.graphics.PointF;
import android.util.Property;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class p90$g extends Property {
    public p90$g(Class cls, String str) {
        super(cls, str);
    }

    public PointF a(View view) {
        return null;
    }

    public void b(View view, PointF pointF) {
        int iRound = Math.round(pointF.x);
        int iRound2 = Math.round(pointF.y);
        kc5.f(view, iRound, iRound2, view.getWidth() + iRound, view.getHeight() + iRound2);
    }

    @Override // android.util.Property
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return a((View) obj);
    }

    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
        b((View) obj, (PointF) obj2);
    }
}
