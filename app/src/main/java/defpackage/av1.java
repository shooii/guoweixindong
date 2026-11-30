package defpackage;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class av1 extends zu1 implements gs4 {
    public final SQLiteStatement b;

    public av1(SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        this.b = sQLiteStatement;
    }

    @Override // defpackage.gs4
    public long B() {
        return this.b.executeInsert();
    }

    @Override // defpackage.gs4
    public int u() {
        return this.b.executeUpdateDelete();
    }
}
