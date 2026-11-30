package defpackage;

import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xu1$a$a implements DatabaseErrorHandler {
    public final /* synthetic */ ds4$a a;
    public final /* synthetic */ wu1[] b;

    public xu1$a$a(ds4$a ds4_a, wu1[] wu1VarArr) {
        this.a = ds4_a;
        this.b = wu1VarArr;
    }

    @Override // android.database.DatabaseErrorHandler
    public void onCorruption(SQLiteDatabase sQLiteDatabase) {
        this.a.c(xu1$a.b(this.b, sQLiteDatabase));
    }
}
