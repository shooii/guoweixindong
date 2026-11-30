package androidx.preference;

import android.R$attr;
import android.content.Context;
import android.util.AttributeSet;
import defpackage.e55;
import defpackage.g04;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class PreferenceScreen extends PreferenceGroup {
    public boolean L;

    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, e55.a(context, g04.f, R$attr.preferenceScreenStyle));
        this.L = true;
    }

    @Override // androidx.preference.Preference
    public void y() {
        if (f() == null && e() == null && L() != 0) {
            k();
            throw null;
        }
    }
}
