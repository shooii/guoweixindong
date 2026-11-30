package defpackage;

import android.R$attr;
import android.content.Context;
import android.content.res.Resources$Theme;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class vs2 extends oc {
    public vs2(Context context, AttributeSet attributeSet, int i) {
        super(ws2.c(context, attributeSet, i, 0), attributeSet, i);
        u(attributeSet, i, 0);
    }

    public static boolean s(Context context) {
        return ks2.b(context, i04.B, true);
    }

    public static int t(Resources$Theme resources$Theme, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = resources$Theme.obtainStyledAttributes(attributeSet, o24.S0, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(o24.T0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static int v(Context context, TypedArray typedArray, int... iArr) {
        int iC = -1;
        for (int i = 0; i < iArr.length && iC < 0; i++) {
            iC = ss2.c(context, typedArray, iArr[i], -1);
        }
        return iC;
    }

    public static boolean w(Context context, Resources$Theme resources$Theme, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = resources$Theme.obtainStyledAttributes(attributeSet, o24.S0, i, i2);
        int iV = v(context, typedArrayObtainStyledAttributes, o24.U0, o24.V0);
        typedArrayObtainStyledAttributes.recycle();
        return iV != -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void r(Resources$Theme resources$Theme, int i) {
        TypedArray typedArrayObtainStyledAttributes = resources$Theme.obtainStyledAttributes(i, o24.O0);
        int iV = v(getContext(), typedArrayObtainStyledAttributes, o24.Q0, o24.R0);
        typedArrayObtainStyledAttributes.recycle();
        if (iV >= 0) {
            setLineHeight(iV);
        }
    }

    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        if (s(context)) {
            r(context.getTheme(), i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u(AttributeSet attributeSet, int i, int i2) {
        int iT;
        Context context = getContext();
        if (s(context)) {
            Resources$Theme theme = context.getTheme();
            if (w(context, theme, attributeSet, i, i2) || (iT = t(theme, attributeSet, i, i2)) == -1) {
                return;
            }
            r(theme, iT);
        }
    }

    public vs2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.textViewStyle);
    }
}
