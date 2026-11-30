package defpackage;

import android.graphics.PorterDuff$Mode;
import android.graphics.PorterDuffColorFilter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g74$a extends sp2 {
    public g74$a(int i) {
        super(i);
    }

    public static int h(int i, PorterDuff$Mode porterDuff$Mode) {
        return ((i + 31) * 31) + porterDuff$Mode.hashCode();
    }

    public PorterDuffColorFilter i(int i, PorterDuff$Mode porterDuff$Mode) {
        return (PorterDuffColorFilter) c(Integer.valueOf(h(i, porterDuff$Mode)));
    }

    public PorterDuffColorFilter j(int i, PorterDuff$Mode porterDuff$Mode, PorterDuffColorFilter porterDuffColorFilter) {
        return (PorterDuffColorFilter) d(Integer.valueOf(h(i, porterDuff$Mode)), porterDuffColorFilter);
    }
}
