package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xu1$a extends SQLiteOpenHelper {
    public final wu1[] a;
    public final ds4$a b;
    public boolean c;

    public xu1$a(Context context, String str, wu1[] wu1VarArr, ds4$a ds4_a) {
        super(context, str, null, ds4_a.a, new xu1$a$a(ds4_a, wu1VarArr));
        this.b = ds4_a;
        this.a = wu1VarArr;
    }

    public static wu1 b(wu1[] wu1VarArr, SQLiteDatabase sQLiteDatabase) {
        wu1 wu1Var = wu1VarArr[0];
        if (wu1Var == null || !wu1Var.a(sQLiteDatabase)) {
            wu1VarArr[0] = new wu1(sQLiteDatabase);
        }
        return wu1VarArr[0];
    }

    public wu1 a(SQLiteDatabase sQLiteDatabase) {
        return b(this.a, sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public synchronized void close() {
        super.close();
        this.a[0] = null;
    }

    public synchronized cs4 e() {
        this.c = false;
        SQLiteDatabase writableDatabase = super.getWritableDatabase();
        if (!this.c) {
            return a(writableDatabase);
        }
        close();
        return e();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.b.b(a(sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        this.b.d(a(sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.c = true;
        this.b.e(a(sQLiteDatabase), i, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        if (this.c) {
            return;
        }
        this.b.f(a(sQLiteDatabase));
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.c = true;
        this.b.g(a(sQLiteDatabase), i, i2);
    }
}
