package androidx.preference;

import android.R$attr;
import android.R$id;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.Switch;
import defpackage.e55;
import defpackage.g04;
import defpackage.x24;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SwitchPreference extends TwoStatePreference {
    public final SwitchPreference$a I;
    public CharSequence J;
    public CharSequence K;

    public SwitchPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.I = new SwitchPreference$a(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, x24.F0, i, i2);
        O(e55.m(typedArrayObtainStyledAttributes, x24.N0, x24.G0));
        N(e55.m(typedArrayObtainStyledAttributes, x24.M0, x24.H0));
        R(e55.m(typedArrayObtainStyledAttributes, x24.P0, x24.J0));
        Q(e55.m(typedArrayObtainStyledAttributes, x24.O0, x24.K0));
        M(e55.b(typedArrayObtainStyledAttributes, x24.L0, x24.I0, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    private void T(View view) {
        if (((AccessibilityManager) c().getSystemService("accessibility")).isEnabled()) {
            S(view.findViewById(R$id.switch_widget));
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

    /* JADX WARN: Multi-variable type inference failed */
    public final void S(View view) {
        boolean z = view instanceof Switch;
        if (z) {
            ((Switch) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.D);
        }
        if (z) {
            Switch r4 = (Switch) view;
            r4.setTextOn(this.J);
            r4.setTextOff(this.K);
            r4.setOnCheckedChangeListener(this.I);
        }
    }

    public SwitchPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public SwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, e55.a(context, g04.j, R$attr.switchPreferenceStyle));
    }
}
