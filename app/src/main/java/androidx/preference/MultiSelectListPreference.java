package androidx.preference;

import android.R$attr;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import defpackage.e55;
import defpackage.g04;
import defpackage.x24;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class MultiSelectListPreference extends DialogPreference {
    public CharSequence[] J;
    public CharSequence[] K;
    public Set L;

    public MultiSelectListPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.L = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, x24.C, i, i2);
        this.J = e55.o(typedArrayObtainStyledAttributes, x24.F, x24.D);
        this.K = e55.o(typedArrayObtainStyledAttributes, x24.G, x24.E);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public Object A(TypedArray typedArray, int i) {
        CharSequence[] textArray = typedArray.getTextArray(i);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }

    public MultiSelectListPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, e55.a(context, g04.b, R$attr.dialogPreferenceStyle));
    }
}
