package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class rn extends FrameLayout {
    public static final rn$a h = new rn$a(null);
    public final ArrayList a;
    public boolean b;
    public int c;
    public float d;
    public float e;
    public float f;
    public rn$b g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rn(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        this.a = new ArrayList();
        this.b = true;
        this.c = -16711681;
        float fI = i(getType().getDefaultSize());
        this.d = fI;
        this.e = fI / 2.0f;
        this.f = i(getType().getDefaultSpacing());
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, getType().getStyleableId());
            typedArrayObtainStyledAttributes.getClass();
            setDotsColor(typedArrayObtainStyledAttributes.getColor(getType().getDotsColorId(), -16711681));
            this.d = typedArrayObtainStyledAttributes.getDimension(getType().getDotsSizeId(), this.d);
            this.e = typedArrayObtainStyledAttributes.getDimension(getType().getDotsCornerRadiusId(), this.e);
            this.f = typedArrayObtainStyledAttributes.getDimension(getType().getDotsSpacingId(), this.f);
            this.b = typedArrayObtainStyledAttributes.getBoolean(getType().getDotsClickableId(), true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static /* synthetic */ void a(rn rnVar) {
        n(rnVar);
    }

    public static /* synthetic */ void b(rn rnVar) {
        j(rnVar);
    }

    public static /* synthetic */ void c(rn rnVar) {
        k(rnVar);
    }

    public static final void j(rn rnVar) {
        rnVar.getClass();
        rnVar.m();
    }

    public static final void k(rn rnVar) {
        rnVar.getClass();
        rnVar.m();
    }

    public static final void n(rn rnVar) {
        rnVar.getClass();
        rnVar.p();
        rnVar.o();
        rnVar.q();
        rnVar.r();
    }

    public abstract void d(int i);

    public final void e(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            d(i2);
        }
    }

    public final void f(ViewPager2 viewPager2) {
        viewPager2.getClass();
        new sb5().d(this, viewPager2);
    }

    public abstract cm3 g();

    public final boolean getDotsClickable() {
        return this.b;
    }

    public final int getDotsColor() {
        return this.c;
    }

    public final float getDotsCornerRadius() {
        return this.e;
    }

    public final float getDotsSize() {
        return this.d;
    }

    public final float getDotsSpacing() {
        return this.f;
    }

    public final rn$b getPager() {
        return this.g;
    }

    public abstract rn$c getType();

    public final int h(int i) {
        return (int) (getContext().getResources().getDisplayMetrics().density * i);
    }

    public final float i(float f) {
        return getContext().getResources().getDisplayMetrics().density * f;
    }

    public abstract void l(int i);

    public final void m() {
        if (this.g == null) {
            return;
        }
        post(new pn(this));
    }

    public final void o() {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            l(i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new on(this));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (getLayoutDirection() == 1) {
            setLayoutDirection(0);
            setRotation(180.0f);
            requestLayout();
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(parcelable);
        post(new qn(this));
    }

    public final void p() {
        int size = this.a.size();
        rn$b rn_b = this.g;
        rn_b.getClass();
        if (size < rn_b.getCount()) {
            rn$b rn_b2 = this.g;
            rn_b2.getClass();
            e(rn_b2.getCount() - this.a.size());
            return;
        }
        int size2 = this.a.size();
        rn$b rn_b3 = this.g;
        rn_b3.getClass();
        if (size2 > rn_b3.getCount()) {
            int size3 = this.a.size();
            rn$b rn_b4 = this.g;
            rn_b4.getClass();
            t(size3 - rn_b4.getCount());
        }
    }

    public final void q() {
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            jd1.d((ImageView) obj, (int) this.d);
        }
    }

    public final void r() {
        rn$b rn_b = this.g;
        rn_b.getClass();
        if (rn_b.c()) {
            rn$b rn_b2 = this.g;
            rn_b2.getClass();
            rn_b2.e();
            cm3 cm3VarG = g();
            rn$b rn_b3 = this.g;
            rn_b3.getClass();
            rn_b3.d(cm3VarG);
            rn$b rn_b4 = this.g;
            rn_b4.getClass();
            cm3VarG.b(rn_b4.b(), 0.0f);
        }
    }

    public abstract void s();

    public final void setDotsClickable(boolean z) {
        this.b = z;
    }

    public final void setDotsColor(int i) {
        this.c = i;
        o();
    }

    public final void setDotsCornerRadius(float f) {
        this.e = f;
    }

    public final void setDotsSize(float f) {
        this.d = f;
    }

    public final void setDotsSpacing(float f) {
        this.f = f;
    }

    public final void setPager(rn$b rn_b) {
        this.g = rn_b;
    }

    public final void setPointsColor(int i) {
        setDotsColor(i);
        o();
    }

    public final void setViewPager(tb5 tb5Var) {
        throw null;
    }

    public final void setViewPager2(ViewPager2 viewPager2) {
        viewPager2.getClass();
        new sb5().d(this, viewPager2);
    }

    public final void t(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            s();
        }
    }
}
