package androidx.preference;

import android.R$attr;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import defpackage.e55;
import defpackage.g04;
import defpackage.x24;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class DialogPreference extends Preference {
    public CharSequence D;
    public CharSequence E;
    public Drawable F;
    public CharSequence G;
    public CharSequence H;
    public int I;

    public DialogPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, x24.h, i, i2);
        String strM = e55.m(typedArrayObtainStyledAttributes, x24.r, x24.i);
        this.D = strM;
        if (strM == null) {
            this.D = n();
        }
        this.E = e55.m(typedArrayObtainStyledAttributes, x24.q, x24.j);
        this.F = e55.c(typedArrayObtainStyledAttributes, x24.o, x24.k);
        this.G = e55.m(typedArrayObtainStyledAttributes, x24.t, x24.l);
        this.H = e55.m(typedArrayObtainStyledAttributes, x24.s, x24.m);
        this.I = e55.l(typedArrayObtainStyledAttributes, x24.p, x24.n, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public void y() {
        k();
        throw null;
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, e55.a(context, g04.b, R$attr.dialogPreferenceStyle));
    }
}
