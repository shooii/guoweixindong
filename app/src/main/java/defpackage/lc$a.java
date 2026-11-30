package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lc$a extends js1 {
    public final /* synthetic */ lc$h j;
    public final /* synthetic */ lc k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc$a(lc lcVar, View view, lc$h lc_h) {
        super(view);
        this.k = lcVar;
        this.j = lc_h;
    }

    @Override // defpackage.js1
    public jh4 b() {
        return this.j;
    }

    @Override // defpackage.js1
    public boolean c() {
        if (this.k.getInternalPopup().a()) {
            return true;
        }
        this.k.b();
        return true;
    }
}
