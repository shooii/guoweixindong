package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import defpackage.bc;
import defpackage.k04;
import defpackage.n31;
import defpackage.w05;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$d extends bc implements ActionMenuView$a {
    public final /* synthetic */ a d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a$d(a aVar, Context context) {
        super(context, null, k04.h);
        this.d = aVar;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        w05.a(this, getContentDescription());
        setOnTouchListener(new a$d$a(this, this, aVar));
    }

    @Override // androidx.appcompat.widget.ActionMenuView$a
    public boolean a() {
        return false;
    }

    @Override // androidx.appcompat.widget.ActionMenuView$a
    public boolean b() {
        return false;
    }

    @Override // android.view.View
    public boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.d.K();
        return true;
    }

    @Override // android.widget.ImageView
    public boolean setFrame(int i, int i2, int i3, int i4) {
        boolean frame = super.setFrame(i, i2, i3, i4);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            n31.k(background, paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}
