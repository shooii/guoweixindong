package androidx.cardview.widget;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import defpackage.w80;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class CardView$a implements w80 {
    public Drawable a;
    public final /* synthetic */ CardView b;

    public CardView$a(CardView cardView) {
        this.b = cardView;
    }

    @Override // defpackage.w80
    public void a(Drawable drawable) {
        this.a = drawable;
        this.b.setBackgroundDrawable(drawable);
    }

    @Override // defpackage.w80
    public boolean b() {
        return this.b.getUseCompatPadding();
    }

    @Override // defpackage.w80
    public Drawable c() {
        return this.a;
    }

    @Override // defpackage.w80
    public void d(int i, int i2, int i3, int i4) {
        this.b.f.set(i, i2, i3, i4);
        CardView cardView = this.b;
        Rect rect = cardView.e;
        CardView.a(cardView, i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
    }

    @Override // defpackage.w80
    public boolean e() {
        return this.b.getPreventCornerOverlap();
    }

    @Override // defpackage.w80
    public View f() {
        return this.b;
    }
}
