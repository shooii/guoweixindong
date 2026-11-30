package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup$LayoutParams;
import android.view.ViewGroup$MarginLayoutParams;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class l2$a extends ViewGroup$MarginLayoutParams {
    public int a;

    public l2$a(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a34.t);
        this.a = typedArrayObtainStyledAttributes.getInt(a34.u, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public l2$a(int i, int i2) {
        super(i, i2);
        this.a = 8388627;
    }

    public l2$a(l2$a l2_a) {
        super((ViewGroup$MarginLayoutParams) l2_a);
        this.a = 0;
        this.a = l2_a.a;
    }

    public l2$a(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        super(viewGroup$LayoutParams);
        this.a = 0;
    }
}
