package androidx.preference;

import android.R$attr;
import android.R$id;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.widget.Checkable;
import android.widget.CompoundButton;
import defpackage.e55;
import defpackage.g04;
import defpackage.x24;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class CheckBoxPreference extends TwoStatePreference {
    public final CheckBoxPreference$a I;

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.I = new CheckBoxPreference$a(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, x24.a, i, i2);
        O(e55.m(typedArrayObtainStyledAttributes, x24.g, x24.b));
        N(e55.m(typedArrayObtainStyledAttributes, x24.f, x24.c));
        M(e55.b(typedArrayObtainStyledAttributes, x24.e, x24.d, false));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public void D(View view) {
        super.D(view);
        R(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Q(View view) {
        boolean z = view instanceof CompoundButton;
        if (z) {
            ((CompoundButton) view).setOnCheckedChangeListener(null);
        }
        if (view instanceof Checkable) {
            ((Checkable) view).setChecked(this.D);
        }
        if (z) {
            ((CompoundButton) view).setOnCheckedChangeListener(this.I);
        }
    }

    public final void R(View view) {
        if (((AccessibilityManager) c().getSystemService("accessibility")).isEnabled()) {
            Q(view.findViewById(R$id.checkbox));
            P(view.findViewById(R$id.summary));
        }
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, e55.a(context, g04.a, R$attr.checkBoxPreferenceStyle));
    }
}
