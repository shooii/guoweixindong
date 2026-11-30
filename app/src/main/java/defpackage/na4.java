package defpackage;

import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class na4 implements ya4$d {
    public final SQLiteDatabase a;

    public na4(SQLiteDatabase sQLiteDatabase) {
        this.a = sQLiteDatabase;
    }

    public static ya4$d b(SQLiteDatabase sQLiteDatabase) {
        return new na4(sQLiteDatabase);
    }

    @Override // defpackage.ya4$d
    public Object a() {
        return ya4.V(this.a);
    }
}
