package defpackage;

import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final /* synthetic */ class lh4 implements i2 {
    public final /* synthetic */ SideSheetBehavior a;
    public final /* synthetic */ int b;

    public /* synthetic */ lh4(SideSheetBehavior sideSheetBehavior, int i) {
        this.a = sideSheetBehavior;
        this.b = i;
    }

    public final boolean a(View view, i2$a i2_a) {
        return SideSheetBehavior.a(this.a, this.b, view, i2_a);
    }
}
