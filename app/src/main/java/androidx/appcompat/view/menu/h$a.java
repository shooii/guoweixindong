package androidx.appcompat.view.menu;

import android.widget.PopupWindow$OnDismissListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h$a implements PopupWindow$OnDismissListener {
    public final /* synthetic */ h a;

    public h$a(h hVar) {
        this.a = hVar;
    }

    @Override // android.widget.PopupWindow$OnDismissListener
    public void onDismiss() {
        this.a.e();
    }
}
