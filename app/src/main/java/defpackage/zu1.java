package defpackage;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class zu1 implements es4 {
    public final SQLiteProgram a;

    public zu1(SQLiteProgram sQLiteProgram) {
        this.a = sQLiteProgram;
    }

    @Override // defpackage.es4
    public void D(int i, String str) {
        this.a.bindString(i, str);
    }

    @Override // defpackage.es4
    public void H(int i, long j) {
        this.a.bindLong(i, j);
    }

    @Override // defpackage.es4
    public void J(int i, byte[] bArr) {
        this.a.bindBlob(i, bArr);
    }

    @Override // defpackage.es4
    public void M(int i) {
        this.a.bindNull(i);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // defpackage.es4
    public void d(int i, double d) {
        this.a.bindDouble(i, d);
    }
}
