package defpackage;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class va4 implements ya4$b {
    public final String a;

    public va4(String str) {
        this.a = str;
    }

    public static ya4$b a(String str) {
        return new va4(str);
    }

    @Override // defpackage.ya4$b
    public Object apply(Object obj) {
        return ya4.i0(this.a, (SQLiteDatabase) obj);
    }
}
