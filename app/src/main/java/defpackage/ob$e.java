package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ob$e extends bc5 {
    public final /* synthetic */ ob a;

    public ob$e(ob obVar) {
        this.a = obVar;
    }

    @Override // defpackage.ac5
    public void b(View view) {
        this.a.v.setAlpha(1.0f);
        this.a.y.g(null);
        this.a.y = null;
    }

    @Override // defpackage.bc5, defpackage.ac5
    public void c(View view) {
        this.a.v.setVisibility(0);
        if (this.a.v.getParent() instanceof View) {
            va5.a0((View) this.a.v.getParent());
        }
    }
}
