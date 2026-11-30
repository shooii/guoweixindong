package defpackage;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Date;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class kt3 {
    public Activity a;
    public d3 b;
    public final m42 c = new m42();
    public kt3$b d;

    public kt3(Activity activity, d3 d3Var) {
        this.a = activity;
        this.b = d3Var;
    }

    public static /* bridge */ /* synthetic */ kt3$b a(kt3 kt3Var) {
        return kt3Var.d;
    }

    public final String b(Context context, Uri uri) {
        int columnIndex;
        try {
            String string = "image.jpg";
            if (!"content".equals(uri.getScheme())) {
                if (!"file".equals(uri.getScheme())) {
                    return "image.jpg";
                }
                String path = uri.getPath();
                Objects.requireNonNull(path);
                return new File(path).getName();
            }
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery == null) {
                return "image.jpg";
            }
            if (cursorQuery.moveToFirst() && (columnIndex = cursorQuery.getColumnIndex("_display_name")) >= 0) {
                string = cursorQuery.getString(columnIndex);
            }
            cursorQuery.close();
            return string;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void c() {
        d3 d3Var = this.b;
        if (d3Var != null) {
            d3Var.a(new ht3$a().b(a3$d.a).a());
        }
    }

    public final byte[] d(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public void e(kt3$b kt3_b) {
        this.d = kt3_b;
    }

    public void f(Uri uri) {
        if (uri == null) {
            return;
        }
        try {
            ContentResolver contentResolver = this.a.getContentResolver();
            String type = contentResolver.getType(uri);
            byte[] bArrD = d(contentResolver.openInputStream(uri));
            String strB = b(this.a, uri);
            if (strB == null) {
                strB = "IMG_" + g85.e.format(new Date()) + ".jpg";
            }
            this.c.S(bArrD, type, strB, new kt3$a(this));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
