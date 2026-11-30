package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class TwoStatePreference extends Preference {
    public boolean D;
    public CharSequence E;
    public CharSequence F;
    public boolean G;
    public boolean H;

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    @Override // androidx.preference.Preference
    public Object A(TypedArray typedArray, int i) {
        return Boolean.valueOf(typedArray.getBoolean(i, false));
    }

    @Override // androidx.preference.Preference
    public boolean I() {
        boolean z = this.H;
        boolean z2 = this.D;
        if (!z) {
            z2 = !z2;
        }
        return z2 || super.I();
    }

    public boolean K() {
        return this.D;
    }

    public void L(boolean z) {
        boolean z2 = this.D != z;
        if (z2 || !this.G) {
            this.D = z;
            this.G = true;
            E(z);
            if (z2) {
                x(I());
                w();
            }
        }
    }

    public void M(boolean z) {
        this.H = z;
    }

    public void N(CharSequence charSequence) {
        this.F = charSequence;
        if (K()) {
            return;
        }
        w();
    }

    public void O(CharSequence charSequence) {
        this.E = charSequence;
        if (K()) {
            w();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x003a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0041  */
    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    public void P(View view) {
        boolean z;
        int i;
        CharSequence charSequenceL;
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (!this.D || TextUtils.isEmpty(this.E)) {
                if (this.D || TextUtils.isEmpty(this.F)) {
                    z = true;
                } else {
                    textView.setText(this.F);
                }
                if (z) {
                    charSequenceL = l();
                    if (!TextUtils.isEmpty(charSequenceL)) {
                        textView.setText(charSequenceL);
                        z = false;
                    }
                }
                i = z ? 8 : 0;
                if (i != textView.getVisibility()) {
                    textView.setVisibility(i);
                }
            }
            textView.setText(this.E);
            z = false;
            if (z) {
                charSequenceL = l();
                if (!TextUtils.isEmpty(charSequenceL)) {
                    textView.setText(charSequenceL);
                    z = false;
                }
            }
            if (z) {
            }
            if (i != textView.getVisibility()) {
                textView.setVisibility(i);
            }
        }
    }

    @Override // androidx.preference.Preference
    public void y() {
        super.y();
        boolean z = !K();
        if (a(Boolean.valueOf(z))) {
            L(z);
        }
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
