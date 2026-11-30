package androidx.appcompat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup$LayoutParams;
import android.view.ViewGroup$MarginLayoutParams;
import defpackage.l2$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class Toolbar$g extends l2$a {
    public int b;

    public Toolbar$g(int i, int i2) {
        super(i, i2);
        this.b = 0;
        this.a = 8388627;
    }

    public void a(ViewGroup$MarginLayoutParams viewGroup$MarginLayoutParams) {
        ((ViewGroup$MarginLayoutParams) this).leftMargin = viewGroup$MarginLayoutParams.leftMargin;
        ((ViewGroup$MarginLayoutParams) this).topMargin = viewGroup$MarginLayoutParams.topMargin;
        ((ViewGroup$MarginLayoutParams) this).rightMargin = viewGroup$MarginLayoutParams.rightMargin;
        ((ViewGroup$MarginLayoutParams) this).bottomMargin = viewGroup$MarginLayoutParams.bottomMargin;
    }

    public Toolbar$g(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = 0;
    }

    public Toolbar$g(Toolbar$g toolbar$g) {
        super((l2$a) toolbar$g);
        this.b = 0;
        this.b = toolbar$g.b;
    }

    public Toolbar$g(l2$a l2_a) {
        super(l2_a);
        this.b = 0;
    }

    public Toolbar$g(ViewGroup$MarginLayoutParams viewGroup$MarginLayoutParams) {
        super(viewGroup$MarginLayoutParams);
        this.b = 0;
        a(viewGroup$MarginLayoutParams);
    }

    public Toolbar$g(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        super(viewGroup$LayoutParams);
        this.b = 0;
    }
}
