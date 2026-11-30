package defpackage;

import android.view.View;
import android.widget.PopupWindow;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ob$g$a extends bc5 {
    public final /* synthetic */ ob$g a;

    public ob$g$a(ob$g ob_g) {
        this.a = ob_g;
    }

    @Override // defpackage.ac5
    public void b(View view) {
        this.a.b.v.setVisibility(8);
        ob obVar = this.a.b;
        PopupWindow popupWindow = obVar.w;
        if (popupWindow != null) {
            popupWindow.dismiss();
        } else if (obVar.v.getParent() instanceof View) {
            va5.a0((View) this.a.b.v.getParent());
        }
        this.a.b.v.k();
        this.a.b.y.g(null);
        ob obVar2 = this.a.b;
        obVar2.y = null;
        va5.a0(obVar2.B);
    }
}
