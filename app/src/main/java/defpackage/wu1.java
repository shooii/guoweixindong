package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.CancellationSignal;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class wu1 implements cs4 {
    public static final String[] b = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};
    public static final String[] c = new String[0];
    public final SQLiteDatabase a;

    public wu1(SQLiteDatabase sQLiteDatabase) {
        this.a = sQLiteDatabase;
    }

    @Override // defpackage.cs4
    public gs4 F(String str) {
        return new av1(this.a.compileStatement(str));
    }

    @Override // defpackage.cs4
    public Cursor I(fs4 fs4Var, CancellationSignal cancellationSignal) {
        return xr4.c(this.a, fs4Var.a(), c, null, cancellationSignal, new wu1$b(this, fs4Var));
    }

    @Override // defpackage.cs4
    public Cursor K(String str) {
        return p(new ai4(str));
    }

    @Override // defpackage.cs4
    public boolean O() {
        return this.a.inTransaction();
    }

    @Override // defpackage.cs4
    public boolean P() {
        return xr4.b(this.a);
    }

    public boolean a(SQLiteDatabase sQLiteDatabase) {
        return this.a == sQLiteDatabase;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // defpackage.cs4
    public String getPath() {
        return this.a.getPath();
    }

    @Override // defpackage.cs4
    public boolean isOpen() {
        return this.a.isOpen();
    }

    @Override // defpackage.cs4
    public void n() {
        this.a.beginTransaction();
    }

    @Override // defpackage.cs4
    public Cursor p(fs4 fs4Var) {
        return this.a.rawQueryWithFactory(new wu1$a(this, fs4Var), fs4Var.a(), c, null);
    }

    @Override // defpackage.cs4
    public List r() {
        return this.a.getAttachedDbs();
    }

    @Override // defpackage.cs4
    public void t(String str) {
        this.a.execSQL(str);
    }

    @Override // defpackage.cs4
    public void w() {
        this.a.setTransactionSuccessful();
    }

    @Override // defpackage.cs4
    public void x() {
        this.a.beginTransactionNonExclusive();
    }

    @Override // defpackage.cs4
    public void y() {
        this.a.endTransaction();
    }
}
