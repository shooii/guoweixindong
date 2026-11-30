package defpackage;

import android.R$attr;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class rs2 extends fc {
    public static final int g = m24.k;
    public static final int[][] h = {new int[]{R$attr.state_enabled, R$attr.state_checked}, new int[]{R$attr.state_enabled, -16842912}, new int[]{-16842910, R$attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList e;
    public boolean f;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public rs2(Context context, AttributeSet attributeSet, int i) {
        int i2 = g;
        super(ws2.c(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayI = py4.i(context2, attributeSet, o24.I0, i, i2, new int[0]);
        if (typedArrayI.hasValue(o24.J0)) {
            vh0.d(this, ss2.b(context2, typedArrayI, o24.J0));
        }
        this.f = typedArrayI.getBoolean(o24.K0, false);
        typedArrayI.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private ColorStateList getMaterialThemeColorsTintList() {
        ColorStateList colorStateList = this.e;
        if (colorStateList != null) {
            return colorStateList;
        }
        int iC = ps2.c(this, i04.f);
        int iC2 = ps2.c(this, i04.h);
        int iC3 = ps2.c(this, i04.k);
        int[][] iArr = h;
        int[] iArr2 = new int[iArr.length];
        iArr2[0] = ps2.e(iC3, iC, 1.0f);
        iArr2[1] = ps2.e(iC3, iC2, 0.54f);
        iArr2[2] = ps2.e(iC3, iC2, 0.38f);
        iArr2[3] = ps2.e(iC3, iC2, 0.38f);
        ColorStateList colorStateList2 = new ColorStateList(iArr, iArr2);
        this.e = colorStateList2;
        return colorStateList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
        if (this.f && vh0.b(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setUseMaterialThemeColors(boolean z) {
        this.f = z;
        if (z) {
            vh0.d(this, getMaterialThemeColorsTintList());
        } else {
            vh0.d(this, (ColorStateList) null);
        }
    }

    public rs2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, i04.w);
    }
}
