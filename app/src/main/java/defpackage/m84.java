package defpackage;

import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class m84 extends yg4 {
    public final SideSheetBehavior a;

    public m84(SideSheetBehavior sideSheetBehavior) {
        this.a = sideSheetBehavior;
    }

    @Override // defpackage.yg4
    public int a() {
        return Math.max(0, b() - this.a.i());
    }

    @Override // defpackage.yg4
    public int b() {
        return this.a.m();
    }

    @Override // defpackage.yg4
    public int c() {
        return 0;
    }

    @Override // defpackage.yg4
    public boolean d(View view, int i, boolean z) {
        this.a.l(i);
        this.a.n();
        return false;
    }
}
