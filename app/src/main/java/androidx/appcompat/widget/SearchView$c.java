package androidx.appcompat.widget;

import defpackage.hm0;
import defpackage.kr4;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SearchView$c implements Runnable {
    public final /* synthetic */ SearchView a;

    public SearchView$c(SearchView searchView) {
        this.a = searchView;
    }

    @Override // java.lang.Runnable
    public void run() {
        hm0 hm0Var = this.a.O;
        if (hm0Var instanceof kr4) {
            hm0Var.a(null);
        }
    }
}
