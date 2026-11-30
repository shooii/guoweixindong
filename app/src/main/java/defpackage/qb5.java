package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qb5 implements rb5 {
    public final ViewOverlay a;

    public qb5(View view) {
        this.a = view.getOverlay();
    }

    @Override // defpackage.rb5
    public void a(Drawable drawable) {
        this.a.add(drawable);
    }

    @Override // defpackage.rb5
    public void b(Drawable drawable) {
        this.a.remove(drawable);
    }
}
