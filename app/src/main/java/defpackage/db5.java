package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class db5 implements eb5 {
    public final ViewGroupOverlay a;

    public db5(ViewGroup viewGroup) {
        this.a = viewGroup.getOverlay();
    }

    @Override // defpackage.rb5
    public void a(Drawable drawable) {
        this.a.add(drawable);
    }

    @Override // defpackage.rb5
    public void b(Drawable drawable) {
        this.a.remove(drawable);
    }

    @Override // defpackage.eb5
    public void c(View view) {
        this.a.add(view);
    }

    @Override // defpackage.eb5
    public void d(View view) {
        this.a.remove(view);
    }
}
