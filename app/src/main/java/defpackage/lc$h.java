package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SpinnerAdapter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class lc$h extends wl2 implements lc$j {
    public CharSequence G;
    public ListAdapter H;
    public final Rect I;
    public int J;
    public final /* synthetic */ lc K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lc$h(lc lcVar, Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.K = lcVar;
        this.I = new Rect();
        D(lcVar);
        J(true);
        P(0);
        L(new lc$h$a(this, lcVar));
    }

    public static /* synthetic */ void S(lc$h lc_h) {
        super.m();
    }

    public void T() {
        int i;
        Drawable drawableF = f();
        lc lcVar = this.K;
        if (drawableF != null) {
            drawableF.getPadding(lcVar.h);
            boolean zB = mc5.b(this.K);
            lcVar = this.K;
            i = zB ? lcVar.h.right : -lcVar.h.left;
        } else {
            Rect rect = lcVar.h;
            rect.right = 0;
            rect.left = 0;
            i = 0;
        }
        int paddingLeft = lcVar.getPaddingLeft();
        int paddingRight = this.K.getPaddingRight();
        int width = this.K.getWidth();
        lc lcVar2 = this.K;
        int i2 = lcVar2.g;
        if (i2 == -2) {
            int iA = lcVar2.a((SpinnerAdapter) this.H, f());
            int i3 = this.K.getContext().getResources().getDisplayMetrics().widthPixels;
            Rect rect2 = this.K.h;
            int i4 = (i3 - rect2.left) - rect2.right;
            if (iA > i4) {
                iA = i4;
            }
            F(Math.max(iA, (width - paddingLeft) - paddingRight));
        } else if (i2 == -1) {
            F((width - paddingLeft) - paddingRight);
        } else {
            F(i2);
        }
        d(mc5.b(this.K) ? i + (((width - paddingRight) - z()) - U()) : i + paddingLeft + U());
    }

    public int U() {
        return this.J;
    }

    public boolean V(View view) {
        return va5.N(view) && view.getGlobalVisibleRect(this.I);
    }

    @Override // defpackage.lc$j
    public CharSequence e() {
        return this.G;
    }

    @Override // defpackage.lc$j
    public void g(CharSequence charSequence) {
        this.G = charSequence;
    }

    @Override // defpackage.lc$j
    public void i(int i) {
        this.J = i;
    }

    @Override // defpackage.lc$j
    public void j(int i, int i2) {
        ViewTreeObserver viewTreeObserver;
        boolean zA = a();
        T();
        I(2);
        super.m();
        ListView listViewO = o();
        listViewO.setChoiceMode(1);
        lc$d.d(listViewO, i);
        lc$d.c(listViewO, i2);
        Q(this.K.getSelectedItemPosition());
        if (zA || (viewTreeObserver = this.K.getViewTreeObserver()) == null) {
            return;
        }
        lc$h$b lc_h_b = new lc$h$b(this);
        viewTreeObserver.addOnGlobalLayoutListener(lc_h_b);
        K(new lc$h$c(this, lc_h_b));
    }

    @Override // defpackage.wl2, defpackage.lc$j
    public void l(ListAdapter listAdapter) {
        super.l(listAdapter);
        this.H = listAdapter;
    }
}
