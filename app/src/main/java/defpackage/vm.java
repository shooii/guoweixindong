package defpackage;

import android.graphics.Rect;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class vm {
    public static final boolean a = false;

    public static void a(tm tmVar, View view, FrameLayout frameLayout) {
        c(tmVar, view, frameLayout);
        if (tmVar.g() != null) {
            tmVar.g().setForeground(tmVar);
        } else if (a) {
            xm5.a("Trying to reference null customBadgeParent");
        } else {
            view.getOverlay().add(tmVar);
        }
    }

    public static void b(tm tmVar, View view) {
        if (tmVar == null) {
            return;
        }
        if (a || tmVar.g() != null) {
            tmVar.g().setForeground(null);
        } else {
            view.getOverlay().remove(tmVar);
        }
    }

    public static void c(tm tmVar, View view, FrameLayout frameLayout) {
        Rect rect = new Rect();
        view.getDrawingRect(rect);
        tmVar.setBounds(rect);
        tmVar.y(view, frameLayout);
    }

    public static void d(Rect rect, float f, float f2, float f3, float f4) {
        rect.set((int) (f - f3), (int) (f2 - f4), (int) (f + f3), (int) (f2 + f4));
    }
}
