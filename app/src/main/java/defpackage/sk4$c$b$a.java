package defpackage;

import android.view.View;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class sk4$c$b$a {
    public /* synthetic */ sk4$c$b$a(ts0 ts0Var) {
        this();
    }

    public final sk4$c$b a(View view) {
        view.getClass();
        return (view.getAlpha() == BitmapDescriptorFactory.HUE_RED && view.getVisibility() == 0) ? sk4$c$b.INVISIBLE : b(view.getVisibility());
    }

    public final sk4$c$b b(int i) {
        if (i == 0) {
            return sk4$c$b.VISIBLE;
        }
        if (i == 4) {
            return sk4$c$b.INVISIBLE;
        }
        if (i == 8) {
            return sk4$c$b.GONE;
        }
        a.a("Unknown visibility ", i);
        return null;
    }

    public sk4$c$b$a() {
    }
}
