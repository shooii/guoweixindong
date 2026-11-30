package androidx.cardview.widget;

import android.R$attr;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View$MeasureSpec;
import android.widget.FrameLayout;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import defpackage.e04;
import defpackage.k24;
import defpackage.m04;
import defpackage.s24;
import defpackage.v80;
import defpackage.w80;
import defpackage.x80;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class CardView extends FrameLayout {
    public static final int[] h = {R$attr.colorBackground};
    public static final x80 i;
    public boolean a;
    public boolean b;
    public int c;
    public int d;
    public final Rect e;
    public final Rect f;
    public final w80 g;

    static {
        v80 v80Var = new v80();
        i = v80Var;
        v80Var.n();
    }

    public CardView(Context context, AttributeSet attributeSet, int i2) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i2);
        Rect rect = new Rect();
        this.e = rect;
        this.f = new Rect();
        CardView$a cardView$a = new CardView$a(this);
        this.g = cardView$a;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s24.a, i2, k24.a);
        if (typedArrayObtainStyledAttributes.hasValue(s24.d)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(s24.d);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(h);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(m04.b) : getResources().getColor(m04.a));
        }
        ColorStateList colorStateList = colorStateListValueOf;
        float dimension = typedArrayObtainStyledAttributes.getDimension(s24.e, BitmapDescriptorFactory.HUE_RED);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(s24.f, BitmapDescriptorFactory.HUE_RED);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(s24.g, BitmapDescriptorFactory.HUE_RED);
        this.a = typedArrayObtainStyledAttributes.getBoolean(s24.i, false);
        this.b = typedArrayObtainStyledAttributes.getBoolean(s24.h, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(s24.j, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(s24.l, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(s24.n, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(s24.m, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(s24.k, dimensionPixelSize);
        float f = dimension2 > dimension3 ? dimension2 : dimension3;
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(s24.b, 0);
        this.d = typedArrayObtainStyledAttributes.getDimensionPixelSize(s24.c, 0);
        typedArrayObtainStyledAttributes.recycle();
        i.e(cardView$a, context, colorStateList, dimension, dimension2, f);
    }

    public static /* synthetic */ void a(CardView cardView, int i2, int i3, int i4, int i5) {
        super.setPadding(i2, i3, i4, i5);
    }

    public ColorStateList getCardBackgroundColor() {
        return i.k(this.g);
    }

    public float getCardElevation() {
        return i.d(this.g);
    }

    public int getContentPaddingBottom() {
        return this.e.bottom;
    }

    public int getContentPaddingLeft() {
        return this.e.left;
    }

    public int getContentPaddingRight() {
        return this.e.right;
    }

    public int getContentPaddingTop() {
        return this.e.top;
    }

    public float getMaxCardElevation() {
        return i.m(this.g);
    }

    public boolean getPreventCornerOverlap() {
        return this.b;
    }

    public float getRadius() {
        return i.j(this.g);
    }

    public boolean getUseCompatPadding() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        x80 x80Var = i;
        if (x80Var instanceof v80) {
            super.onMeasure(i2, i3);
            return;
        }
        int mode = View$MeasureSpec.getMode(i2);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            i2 = View$MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(x80Var.i(this.g)), View$MeasureSpec.getSize(i2)), mode);
        }
        int mode2 = View$MeasureSpec.getMode(i3);
        if (mode2 == Integer.MIN_VALUE || mode2 == 1073741824) {
            i3 = View$MeasureSpec.makeMeasureSpec(Math.max((int) Math.ceil(x80Var.b(this.g)), View$MeasureSpec.getSize(i3)), mode2);
        }
        super.onMeasure(i2, i3);
    }

    public void setCardBackgroundColor(int i2) {
        i.f(this.g, ColorStateList.valueOf(i2));
    }

    public void setCardElevation(float f) {
        i.l(this.g, f);
    }

    public void setMaxCardElevation(float f) {
        i.g(this.g, f);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i2) {
        this.d = i2;
        super.setMinimumHeight(i2);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i2) {
        this.c = i2;
        super.setMinimumWidth(i2);
    }

    public void setPreventCornerOverlap(boolean z) {
        if (z != this.b) {
            this.b = z;
            i.c(this.g);
        }
    }

    public void setRadius(float f) {
        i.h(this.g, f);
    }

    public void setUseCompatPadding(boolean z) {
        if (this.a != z) {
            this.a = z;
            i.a(this.g);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        i.f(this.g, colorStateList);
    }

    @Override // android.view.View
    public void setPadding(int i2, int i3, int i4, int i5) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i2, int i3, int i4, int i5) {
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, e04.a);
    }

    public CardView(Context context) {
        this(context, null);
    }
}
