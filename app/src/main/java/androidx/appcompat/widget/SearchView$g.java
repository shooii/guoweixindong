package androidx.appcompat.widget;

import android.view.KeyEvent;
import android.view.View;
import android.view.View$OnKeyListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SearchView$g implements View$OnKeyListener {
    public final /* synthetic */ SearchView a;

    public SearchView$g(SearchView searchView) {
        this.a = searchView;
    }

    @Override // android.view.View$OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        SearchView searchView = this.a;
        if (searchView.e0 == null) {
            return false;
        }
        if (searchView.p.isPopupShowing() && this.a.p.getListSelection() != -1) {
            return this.a.T(view, i, keyEvent);
        }
        if (this.a.p.c() || !keyEvent.hasNoModifiers() || keyEvent.getAction() != 1 || i != 66) {
            return false;
        }
        view.cancelLongPress();
        SearchView searchView2 = this.a;
        searchView2.L(0, null, searchView2.p.getText().toString());
        return true;
    }
}
