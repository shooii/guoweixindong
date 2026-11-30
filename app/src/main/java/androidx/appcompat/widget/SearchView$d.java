package androidx.appcompat.widget;

import android.view.View;
import android.view.View$OnFocusChangeListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SearchView$d implements View$OnFocusChangeListener {
    public final /* synthetic */ SearchView a;

    public SearchView$d(SearchView searchView) {
        this.a = searchView;
    }

    @Override // android.view.View$OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        SearchView searchView = this.a;
        View$OnFocusChangeListener view$OnFocusChangeListener = searchView.K;
        if (view$OnFocusChangeListener != null) {
            view$OnFocusChangeListener.onFocusChange(searchView, z);
        }
    }
}
