package androidx.preference;

import android.R$attr;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import defpackage.e55;
import defpackage.g04;
import defpackage.x24;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ListPreference extends DialogPreference {
    public CharSequence[] J;
    public CharSequence[] K;
    public String L;
    public String M;
    public boolean N;

    public ListPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, x24.w, i, i2);
        this.J = e55.o(typedArrayObtainStyledAttributes, x24.z, x24.x);
        this.K = e55.o(typedArrayObtainStyledAttributes, x24.A, x24.y);
        int i3 = x24.B;
        if (e55.b(typedArrayObtainStyledAttributes, i3, i3, false)) {
            H(ListPreference$a.b());
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, x24.H, i, i2);
        this.M = e55.m(typedArrayObtainStyledAttributes2, x24.p0, x24.P);
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    public Object A(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    public int K(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.K) == null) {
            return -1;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (TextUtils.equals(this.K[length].toString(), str)) {
                return length;
            }
        }
        return -1;
    }

    public CharSequence[] L() {
        return this.J;
    }

    public CharSequence M() {
        CharSequence[] charSequenceArr;
        int iO = O();
        if (iO < 0 || (charSequenceArr = this.J) == null) {
            return null;
        }
        return charSequenceArr[iO];
    }

    public CharSequence[] N() {
        return this.K;
    }

    public final int O() {
        return K(this.L);
    }

    public String getValue() {
        return this.L;
    }

    @Override // androidx.preference.Preference
    public CharSequence l() {
        if (m() != null) {
            return m().a(this);
        }
        CharSequence charSequenceM = M();
        CharSequence charSequenceL = super.l();
        String str = this.M;
        if (str != null) {
            if (charSequenceM == null) {
                charSequenceM = "";
            }
            String str2 = String.format(str, charSequenceM);
            if (!TextUtils.equals(str2, charSequenceL)) {
                Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
                return str2;
            }
        }
        return charSequenceL;
    }

    public void setValue(String str) {
        boolean zEquals = TextUtils.equals(this.L, str);
        if (zEquals && this.N) {
            return;
        }
        this.L = str;
        this.N = true;
        G(str);
        if (zEquals) {
            return;
        }
        w();
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, e55.a(context, g04.b, R$attr.dialogPreferenceStyle));
    }
}
