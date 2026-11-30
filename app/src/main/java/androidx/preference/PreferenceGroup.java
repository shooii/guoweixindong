package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import defpackage.e55;
import defpackage.sh4;
import defpackage.x24;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class PreferenceGroup extends Preference {
    public final sh4 D;
    public final Handler E;
    public final List F;
    public boolean G;
    public int H;
    public boolean I;
    public int J;
    public final Runnable K;

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.D = new sh4();
        this.E = new Handler(Looper.getMainLooper());
        this.G = true;
        this.H = 0;
        this.I = false;
        this.J = Integer.MAX_VALUE;
        this.K = new PreferenceGroup$a(this);
        this.F = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, x24.s0, i, i2);
        int i3 = x24.u0;
        this.G = e55.b(typedArrayObtainStyledAttributes, i3, i3, true);
        if (typedArrayObtainStyledAttributes.hasValue(x24.t0)) {
            int i4 = x24.t0;
            M(e55.d(typedArrayObtainStyledAttributes, i4, i4, Integer.MAX_VALUE));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public Preference K(int i) {
        return (Preference) this.F.get(i);
    }

    public int L() {
        return this.F.size();
    }

    public void M(int i) {
        if (i != Integer.MAX_VALUE && !t()) {
            Log.e("PreferenceGroup", getClass().getSimpleName().concat(" should have a key defined if it contains an expandable preference"));
        }
        this.J = i;
    }

    @Override // androidx.preference.Preference
    public void x(boolean z) {
        super.x(z);
        int iL = L();
        for (int i = 0; i < iL; i++) {
            K(i).B(this, z);
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
