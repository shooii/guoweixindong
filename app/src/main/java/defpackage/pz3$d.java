package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class pz3$d implements hn0 {
    public static final String[] k = {"_data"};
    public final Context a;
    public final h03 b;
    public final h03 c;
    public final Uri d;
    public final int e;
    public final int f;
    public final jn3 g;
    public final Class h;
    public volatile boolean i;
    public volatile hn0 j;

    public pz3$d(Context context, h03 h03Var, h03 h03Var2, Uri uri, int i, int i2, jn3 jn3Var, Class cls) {
        this.a = context.getApplicationContext();
        this.b = h03Var;
        this.c = h03Var2;
        this.d = uri;
        this.e = i;
        this.f = i2;
        this.g = jn3Var;
        this.h = cls;
    }

    @Override // defpackage.hn0
    public Class a() {
        return this.h;
    }

    @Override // defpackage.hn0
    public void b() {
        hn0 hn0Var = this.j;
        if (hn0Var != null) {
            hn0Var.b();
        }
    }

    public final h03$a c() {
        if (Environment.isExternalStorageLegacy()) {
            return this.b.b(h(this.d), this.e, this.f, this.g);
        }
        boolean zG = g();
        Uri requireOriginal = this.d;
        if (zG) {
            requireOriginal = MediaStore.setRequireOriginal(requireOriginal);
        }
        return this.c.b(requireOriginal, this.e, this.f, this.g);
    }

    @Override // defpackage.hn0
    public void cancel() {
        this.i = true;
        hn0 hn0Var = this.j;
        if (hn0Var != null) {
            hn0Var.cancel();
        }
    }

    @Override // defpackage.hn0
    public void d(mx3 mx3Var, hn0$a hn0_a) {
        try {
            hn0 hn0VarF = f();
            if (hn0VarF == null) {
                hn0_a.c(new IllegalArgumentException("Failed to build fetcher for: " + this.d));
            } else {
                this.j = hn0VarF;
                if (this.i) {
                    cancel();
                } else {
                    hn0VarF.d(mx3Var, hn0_a);
                }
            }
        } catch (FileNotFoundException e) {
            hn0_a.c(e);
        }
    }

    @Override // defpackage.hn0
    public qn0 e() {
        return qn0.LOCAL;
    }

    public final hn0 f() {
        h03$a h03_aC = c();
        if (h03_aC != null) {
            return h03_aC.c;
        }
        return null;
    }

    public final boolean g() {
        return this.a.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION") == 0;
    }

    public final File h(Uri uri) {
        Cursor cursor = null;
        try {
            Cursor cursorQuery = this.a.getContentResolver().query(uri, k, null, null, null);
            if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            }
            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
            if (TextUtils.isEmpty(string)) {
                throw new FileNotFoundException("File path was empty in media store for: " + uri);
            }
            File file = new File(string);
            cursorQuery.close();
            return file;
        } catch (Throwable th) {
            if (0 == 0) {
                throw th;
            }
            cursor.close();
            throw th;
        }
    }
}
