package androidx.preference;

import android.text.TextUtils;
import defpackage.d24;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class EditTextPreference$a implements Preference$b {
    public static EditTextPreference$a a;

    public static EditTextPreference$a b() {
        EditTextPreference$a editTextPreference$a = a;
        if (editTextPreference$a != null) {
            return editTextPreference$a;
        }
        EditTextPreference$a editTextPreference$a2 = new EditTextPreference$a();
        a = editTextPreference$a2;
        return editTextPreference$a2;
    }

    @Override // androidx.preference.Preference$b
    public /* bridge */ /* synthetic */ CharSequence a(Preference preference) {
        return c((EditTextPreference) preference);
    }

    public CharSequence c(EditTextPreference editTextPreference) {
        return TextUtils.isEmpty(editTextPreference.K()) ? editTextPreference.c().getString(d24.a) : editTextPreference.K();
    }
}
