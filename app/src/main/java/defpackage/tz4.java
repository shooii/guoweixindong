package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class tz4 {
    public final Context a;
    public final TypedArray b;
    public TypedValue c;

    public tz4(Context context, TypedArray typedArray) {
        this.a = context;
        this.b = typedArray;
    }

    public static tz4 s(Context context, int i, int[] iArr) {
        return new tz4(context, context.obtainStyledAttributes(i, iArr));
    }

    public static tz4 t(Context context, AttributeSet attributeSet, int[] iArr) {
        return new tz4(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static tz4 u(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new tz4(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public boolean a(int i, boolean z) {
        return this.b.getBoolean(i, z);
    }

    public int b(int i, int i2) {
        return this.b.getColor(i, i2);
    }

    public ColorStateList c(int i) {
        int resourceId;
        ColorStateList colorStateListA;
        return (!this.b.hasValue(i) || (resourceId = this.b.getResourceId(i, 0)) == 0 || (colorStateListA = ic.a(this.a, resourceId)) == null) ? this.b.getColorStateList(i) : colorStateListA;
    }

    public int d(int i, int i2) {
        return this.b.getDimensionPixelOffset(i, i2);
    }

    public int e(int i, int i2) {
        return this.b.getDimensionPixelSize(i, i2);
    }

    public Drawable f(int i) {
        int resourceId;
        return (!this.b.hasValue(i) || (resourceId = this.b.getResourceId(i, 0)) == 0) ? this.b.getDrawable(i) : ic.b(this.a, resourceId);
    }

    public Drawable g(int i) {
        int resourceId;
        if (!this.b.hasValue(i) || (resourceId = this.b.getResourceId(i, 0)) == 0) {
            return null;
        }
        return ub.b().d(this.a, resourceId, true);
    }

    public float h(int i, float f) {
        return this.b.getFloat(i, f);
    }

    public Typeface i(int i, int i2, k74$e k74_e) {
        int resourceId = this.b.getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        TypedValue typedValue = this.c;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.c = typedValue;
        }
        return k74.h(this.a, resourceId, typedValue, i2, k74_e);
    }

    public int j(int i, int i2) {
        return this.b.getInt(i, i2);
    }

    public int k(int i, int i2) {
        return this.b.getInteger(i, i2);
    }

    public int l(int i, int i2) {
        return this.b.getLayoutDimension(i, i2);
    }

    public int m(int i, int i2) {
        return this.b.getResourceId(i, i2);
    }

    public String n(int i) {
        return this.b.getString(i);
    }

    public CharSequence o(int i) {
        return this.b.getText(i);
    }

    public CharSequence[] p(int i) {
        return this.b.getTextArray(i);
    }

    public TypedArray q() {
        return this.b;
    }

    public boolean r(int i) {
        return this.b.hasValue(i);
    }

    public void v() {
        this.b.recycle();
    }
}
