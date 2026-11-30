package defpackage;

import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class ds4$a {
    public final int a;

    public ds4$a(int i) {
        this.a = i;
    }

    public final void a(String str) {
        if (str.equalsIgnoreCase(":memory:") || str.trim().length() == 0) {
            return;
        }
        Log.w("SupportSQLite", "deleting the database file: ".concat(str));
        try {
            xr4.a(new File(str));
        } catch (Exception e) {
            Log.w("SupportSQLite", "delete failed: ", e);
        }
    }

    public void c(cs4 cs4Var) {
        Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + cs4Var.getPath());
        if (!cs4Var.isOpen()) {
            a(cs4Var.getPath());
            return;
        }
        List listR = null;
        try {
            try {
                listR = cs4Var.r();
            } finally {
                if (listR != null) {
                    Iterator it = listR.iterator();
                    while (it.hasNext()) {
                        a((String) ((Pair) it.next()).second);
                    }
                } else {
                    a(cs4Var.getPath());
                }
            }
        } catch (SQLiteException unused) {
        }
        try {
            cs4Var.close();
        } catch (IOException unused2) {
        }
    }

    public abstract void d(cs4 cs4Var);

    public abstract void e(cs4 cs4Var, int i, int i2);

    public abstract void g(cs4 cs4Var, int i, int i2);

    public void b(cs4 cs4Var) {
    }

    public void f(cs4 cs4Var) {
    }
}
