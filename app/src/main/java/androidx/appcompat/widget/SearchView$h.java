package androidx.appcompat.widget;

import android.view.KeyEvent;
import android.widget.TextView;
import android.widget.TextView$OnEditorActionListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SearchView$h implements TextView$OnEditorActionListener {
    public final /* synthetic */ SearchView a;

    public SearchView$h(SearchView searchView) {
        this.a = searchView;
    }

    @Override // android.widget.TextView$OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        this.a.S();
        return true;
    }
}
