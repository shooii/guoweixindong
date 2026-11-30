package defpackage;

import android.database.Cursor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class ra4 implements ya4$b {
    public static final ra4 a = new ra4();

    public static ya4$b a() {
        return a;
    }

    @Override // defpackage.ya4$b
    public Object apply(Object obj) {
        return Boolean.valueOf(((Cursor) obj).moveToNext());
    }
}
