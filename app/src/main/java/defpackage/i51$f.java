package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i51$f extends i51$p {
    public i51$f(String str) {
        super(str, null);
    }

    @Override // defpackage.pq1
    public /* bridge */ /* synthetic */ float a(Object obj) {
        return c((View) obj);
    }

    @Override // defpackage.pq1
    public /* bridge */ /* synthetic */ void b(Object obj, float f) {
        d((View) obj, f);
    }

    public float c(View view) {
        return view.getTranslationX();
    }

    public void d(View view, float f) {
        view.setTranslationX(f);
    }
}
