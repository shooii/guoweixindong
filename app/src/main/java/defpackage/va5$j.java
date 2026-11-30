package defpackage;

import android.content.ClipData;
import android.view.PointerIcon;
import android.view.View;
import android.view.View$DragShadowBuilder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class va5$j {
    public static void a(View view) {
        view.cancelDragAndDrop();
    }

    public static void b(View view) {
        view.dispatchFinishTemporaryDetach();
    }

    public static void c(View view) {
        view.dispatchStartTemporaryDetach();
    }

    public static void d(View view, PointerIcon pointerIcon) {
        view.setPointerIcon(pointerIcon);
    }

    public static boolean e(View view, ClipData clipData, View$DragShadowBuilder view$DragShadowBuilder, Object obj, int i) {
        return view.startDragAndDrop(clipData, view$DragShadowBuilder, obj, i);
    }

    public static void f(View view, View$DragShadowBuilder view$DragShadowBuilder) {
        view.updateDragShadow(view$DragShadowBuilder);
    }
}
