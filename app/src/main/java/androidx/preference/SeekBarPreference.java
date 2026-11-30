package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View$OnKeyListener;
import android.widget.SeekBar;
import android.widget.SeekBar$OnSeekBarChangeListener;
import android.widget.TextView;
import defpackage.g04;
import defpackage.x24;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class SeekBarPreference extends Preference {
    public int D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public SeekBar I;
    public TextView J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final SeekBar$OnSeekBarChangeListener N;
    public final View$OnKeyListener O;

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.N = new SeekBarPreference$a(this);
        this.O = new SeekBarPreference$b(this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, x24.y0, i, i2);
        this.E = typedArrayObtainStyledAttributes.getInt(x24.B0, 0);
        K(typedArrayObtainStyledAttributes.getInt(x24.z0, 100));
        L(typedArrayObtainStyledAttributes.getInt(x24.C0, 0));
        this.K = typedArrayObtainStyledAttributes.getBoolean(x24.A0, true);
        this.L = typedArrayObtainStyledAttributes.getBoolean(x24.D0, false);
        this.M = typedArrayObtainStyledAttributes.getBoolean(x24.E0, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public Object A(TypedArray typedArray, int i) {
        return Integer.valueOf(typedArray.getInt(i, 0));
    }

    public final void K(int i) {
        int i2 = this.E;
        if (i < i2) {
            i = i2;
        }
        if (i != this.F) {
            this.F = i;
            w();
        }
    }

    public final void L(int i) {
        if (i != this.G) {
            this.G = Math.min(this.F - this.E, Math.abs(i));
            w();
        }
    }

    public final void M(int i, boolean z) {
        int i2 = this.E;
        if (i < i2) {
            i = i2;
        }
        int i3 = this.F;
        if (i > i3) {
            i = i3;
        }
        if (i != this.D) {
            this.D = i;
            O(i);
            F(i);
            if (z) {
                w();
            }
        }
    }

    public void N(SeekBar seekBar) {
        int progress = this.E + seekBar.getProgress();
        if (progress != this.D) {
            if (a(Integer.valueOf(progress))) {
                M(progress, false);
            } else {
                seekBar.setProgress(this.D - this.E);
                O(this.D);
            }
        }
    }

    public void O(int i) {
        TextView textView = this.J;
        if (textView != null) {
            textView.setText(String.valueOf(i));
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g04.h);
    }
}
