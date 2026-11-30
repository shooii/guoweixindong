package androidx.preference;

import android.text.TextUtils;
import defpackage.d24;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ListPreference$a implements Preference$b {
    public static ListPreference$a a;

    public static ListPreference$a b() {
        ListPreference$a listPreference$a = a;
        if (listPreference$a != null) {
            return listPreference$a;
        }
        ListPreference$a listPreference$a2 = new ListPreference$a();
        a = listPreference$a2;
        return listPreference$a2;
    }

    @Override // androidx.preference.Preference$b
    public /* bridge */ /* synthetic */ CharSequence a(Preference preference) {
        return c((ListPreference) preference);
    }

    public CharSequence c(ListPreference listPreference) {
        return TextUtils.isEmpty(listPreference.M()) ? listPreference.c().getString(d24.a) : listPreference.M();
    }
}
