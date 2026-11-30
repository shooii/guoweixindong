package androidx.preference;

import android.R$id;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import defpackage.b14;
import defpackage.e55;
import defpackage.g04;
import defpackage.x24;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SwitchPreferenceCompat extends TwoStatePreference {
    public final SwitchPreferenceCompat$a I;
    public CharSequence J;
    public CharSequence K;

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.I = new SwitchPreferenceCompat$a(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, x24.Q0, i, i2);
        O(e55.m(typedArrayObtainStyledAttributes, x24.Y0, x24.R0));
        N(e55.m(typedArrayObtainStyledAttributes, x24.X0, x24.S0));
        R(e55.m(typedArrayObtainStyledAttributes, x24.a1, x24.U0));
        Q(e55.m(typedArrayObtainStyledAttributes, x24.Z0, x24.V0));
        M(e55.b(typedArrayObtainStyledAttributes, x24.W0, x24.T0, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void S(View view) {
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.D);
        }
    }

    private void T(View view) {
        if (((AccessibilityManager) c().getSystemService("accessibility")).isEnabled()) {
            S(view.findViewById(b14.a));
            P(view.findViewById(R$id.summary));
        }
    }

    @Override // androidx.preference.Preference
    public void D(View view) {
        super.D(view);
        T(view);
    }

    public void Q(CharSequence charSequence) {
        this.K = charSequence;
        w();
    }

    public void R(CharSequence charSequence) {
        this.J = charSequence;
        w();
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public SwitchPreferenceCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g04.i);
    }
}
