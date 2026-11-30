package androidx.appcompat.widget;

import android.view.View;
import android.view.View$OnClickListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SearchView$f implements View$OnClickListener {
    public final /* synthetic */ SearchView a;

    public SearchView$f(SearchView searchView) {
        this.a = searchView;
    }

    @Override // android.view.View$OnClickListener
    public void onClick(View view) {
        SearchView searchView = this.a;
        if (view == searchView.t) {
            searchView.R();
            return;
        }
        if (view == searchView.v) {
            searchView.N();
            return;
        }
        if (view == searchView.u) {
            searchView.S();
        } else if (view == searchView.w) {
            searchView.W();
        } else if (view == searchView.p) {
            searchView.D();
        }
    }
}
