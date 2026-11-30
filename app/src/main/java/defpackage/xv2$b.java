package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xv2$b implements hn0 {
    public static final String[] c = {"_data"};
    public final Context a;
    public final Uri b;

    public xv2$b(Context context, Uri uri) {
        this.a = context;
        this.b = uri;
    }

    @Override // defpackage.hn0
    public Class a() {
        return File.class;
    }

    @Override // defpackage.hn0
    public void d(mx3 mx3Var, hn0$a hn0_a) {
        Cursor cursorQuery = this.a.getContentResolver().query(this.b, c, null, null, null);
        String string = null;
        if (cursorQuery != null) {
            try {
                string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                cursorQuery.close();
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        if (!TextUtils.isEmpty(string)) {
            hn0_a.f(new File(string));
            return;
        }
        hn0_a.c(new FileNotFoundException("Failed to find file path for: " + this.b));
    }

    @Override // defpackage.hn0
    public qn0 e() {
        return qn0.LOCAL;
    }

    @Override // defpackage.hn0
    public void b() {
    }

    @Override // defpackage.hn0
    public void cancel() {
    }
}
