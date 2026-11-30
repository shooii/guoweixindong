package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class uv$a implements uv$c {
    public static final String[] e = {"id", "key", "metadata"};
    public final yn0 a;
    public final SparseArray b = new SparseArray();
    public String c;
    public String d;

    public uv$a(yn0 yn0Var) {
        this.a = yn0Var;
    }

    public static void i(yn0 yn0Var, String str) throws xn0 {
        try {
            String strM = m(str);
            SQLiteDatabase writableDatabase = yn0Var.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                b95.c(writableDatabase, 1, str);
                k(writableDatabase, strM);
                writableDatabase.setTransactionSuccessful();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e2) {
            throw new xn0(e2);
        }
    }

    public static void k(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    public static String m(String str) {
        return "ExoPlayerCacheIndex" + str;
    }

    @Override // defpackage.uv$c
    public void a(tv tvVar) {
        this.b.put(tvVar.a, tvVar);
    }

    @Override // defpackage.uv$c
    public boolean b() throws xn0 {
        try {
            return b95.b(this.a.getReadableDatabase(), 1, (String) fw3.n(this.c)) != -1;
        } catch (SQLException e2) {
            throw new xn0(e2);
        }
    }

    @Override // defpackage.uv$c
    public void c(HashMap map) throws xn0 {
        if (this.b.size() == 0) {
            return;
        }
        try {
            SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            for (int i = 0; i < this.b.size(); i++) {
                try {
                    tv tvVar = (tv) this.b.valueAt(i);
                    if (tvVar == null) {
                        j(writableDatabase, this.b.keyAt(i));
                    } else {
                        h(writableDatabase, tvVar);
                    }
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            writableDatabase.setTransactionSuccessful();
            this.b.clear();
            writableDatabase.endTransaction();
        } catch (SQLException e2) {
            throw new xn0(e2);
        }
    }

    @Override // defpackage.uv$c
    public void d(long j) {
        String hexString = Long.toHexString(j);
        this.c = hexString;
        this.d = m(hexString);
    }

    @Override // defpackage.uv$c
    public void delete() throws xn0 {
        i(this.a, (String) fw3.n(this.c));
    }

    @Override // defpackage.uv$c
    public void e(HashMap map) throws xn0 {
        try {
            SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
            writableDatabase.beginTransactionNonExclusive();
            try {
                n(writableDatabase);
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    h(writableDatabase, (tv) it.next());
                }
                writableDatabase.setTransactionSuccessful();
                this.b.clear();
            } finally {
                writableDatabase.endTransaction();
            }
        } catch (SQLException e2) {
            throw new xn0(e2);
        }
    }

    @Override // defpackage.uv$c
    public void f(tv tvVar, boolean z) {
        SparseArray sparseArray = this.b;
        if (z) {
            sparseArray.delete(tvVar.a);
        } else {
            sparseArray.put(tvVar.a, null);
        }
    }

    @Override // defpackage.uv$c
    public void g(HashMap map, SparseArray sparseArray) throws xn0 {
        fw3.s(this.b.size() == 0);
        try {
            if (b95.b(this.a.getReadableDatabase(), 1, (String) fw3.n(this.c)) != 1) {
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    n(writableDatabase);
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
            Cursor cursorL = l();
            while (cursorL.moveToNext()) {
                try {
                    tv tvVar = new tv(cursorL.getInt(0), (String) fw3.n(cursorL.getString(1)), uv.a(new DataInputStream(new ByteArrayInputStream(cursorL.getBlob(2)))));
                    map.put(tvVar.b, tvVar);
                    sparseArray.put(tvVar.a, tvVar.b);
                } catch (Throwable th2) {
                    if (cursorL != null) {
                        try {
                            cursorL.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
            cursorL.close();
        } catch (SQLiteException e2) {
            map.clear();
            sparseArray.clear();
            throw new xn0(e2);
        }
    }

    public final void h(SQLiteDatabase sQLiteDatabase, tv tvVar) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        uv.b(tvVar.c(), new DataOutputStream(byteArrayOutputStream));
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        ContentValues contentValues = new ContentValues();
        contentValues.put("id", Integer.valueOf(tvVar.a));
        contentValues.put("key", tvVar.b);
        contentValues.put("metadata", byteArray);
        sQLiteDatabase.replaceOrThrow((String) fw3.n(this.d), null, contentValues);
    }

    public final void j(SQLiteDatabase sQLiteDatabase, int i) {
        sQLiteDatabase.delete((String) fw3.n(this.d), "id = ?", new String[]{Integer.toString(i)});
    }

    public final Cursor l() {
        return this.a.getReadableDatabase().query((String) fw3.n(this.d), e, null, null, null, null, null);
    }

    public final void n(SQLiteDatabase sQLiteDatabase) throws xn0 {
        b95.d(sQLiteDatabase, 1, (String) fw3.n(this.c), 1);
        k(sQLiteDatabase, (String) fw3.n(this.d));
        sQLiteDatabase.execSQL("CREATE TABLE " + this.d + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
    }
}
