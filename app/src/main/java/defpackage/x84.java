package defpackage;

import android.database.Cursor;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class x84 extends ds4$a {
    public wn0 b;
    public final x84$a c;
    public final String d;
    public final String e;

    public x84(wn0 wn0Var, x84$a x84_a, String str, String str2) {
        super(x84_a.version);
        this.b = wn0Var;
        this.c = x84_a;
        this.d = str;
        this.e = str2;
    }

    public static boolean j(cs4 cs4Var) {
        Cursor cursorK = cs4Var.K("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (cursorK.moveToFirst() && cursorK.getInt(0) == 0) {
                z = true;
            }
            return z;
        } finally {
            cursorK.close();
        }
    }

    public static boolean k(cs4 cs4Var) {
        Cursor cursorK = cs4Var.K("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
        try {
            boolean z = false;
            if (cursorK.moveToFirst() && cursorK.getInt(0) != 0) {
                z = true;
            }
            return z;
        } finally {
            cursorK.close();
        }
    }

    @Override // defpackage.ds4$a
    public void b(cs4 cs4Var) {
        super.b(cs4Var);
    }

    @Override // defpackage.ds4$a
    public void d(cs4 cs4Var) {
        boolean zJ = j(cs4Var);
        this.c.createAllTables(cs4Var);
        if (!zJ) {
            x84$b x84_bOnValidateSchema = this.c.onValidateSchema(cs4Var);
            if (!x84_bOnValidateSchema.a) {
                ik5.a("Pre-packaged database has an invalid schema: ", x84_bOnValidateSchema.b);
                return;
            }
        }
        l(cs4Var);
        this.c.onCreate(cs4Var);
    }

    @Override // defpackage.ds4$a
    public void e(cs4 cs4Var, int i, int i2) {
        g(cs4Var, i, i2);
    }

    @Override // defpackage.ds4$a
    public void f(cs4 cs4Var) {
        super.f(cs4Var);
        h(cs4Var);
        this.c.onOpen(cs4Var);
        this.b = null;
    }

    @Override // defpackage.ds4$a
    public void g(cs4 cs4Var, int i, int i2) {
        List listC;
        wn0 wn0Var = this.b;
        if (wn0Var != null && (listC = wn0Var.d.c(i, i2)) != null) {
            this.c.onPreMigrate(cs4Var);
            Iterator it = listC.iterator();
            while (it.hasNext()) {
                ((tz2) it.next()).a(cs4Var);
            }
            x84$b x84_bOnValidateSchema = this.c.onValidateSchema(cs4Var);
            if (!x84_bOnValidateSchema.a) {
                ik5.a("Migration didn't properly handle: ", x84_bOnValidateSchema.b);
                return;
            } else {
                this.c.onPostMigrate(cs4Var);
                l(cs4Var);
                return;
            }
        }
        wn0 wn0Var2 = this.b;
        if (wn0Var2 != null && !wn0Var2.a(i, i2)) {
            this.c.dropAllTables(cs4Var);
            this.c.createAllTables(cs4Var);
            return;
        }
        throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
    }

    public final void h(cs4 cs4Var) {
        if (!k(cs4Var)) {
            x84$b x84_bOnValidateSchema = this.c.onValidateSchema(cs4Var);
            if (!x84_bOnValidateSchema.a) {
                ik5.a("Pre-packaged database has an invalid schema: ", x84_bOnValidateSchema.b);
                return;
            } else {
                this.c.onPostMigrate(cs4Var);
                l(cs4Var);
                return;
            }
        }
        Cursor cursorP = cs4Var.p(new ai4("SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"));
        try {
            String string = cursorP.moveToFirst() ? cursorP.getString(0) : null;
            cursorP.close();
            if (this.d.equals(string) || this.e.equals(string)) {
                return;
            }
            uk5.a("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number.");
        } catch (Throwable th) {
            cursorP.close();
            throw th;
        }
    }

    public final void i(cs4 cs4Var) {
        cs4Var.t("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
    }

    public final void l(cs4 cs4Var) {
        i(cs4Var);
        cs4Var.t(w84.a(this.d));
    }
}
