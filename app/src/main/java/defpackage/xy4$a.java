package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore$Images$Thumbnails;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class xy4$a implements zy4 {
    public static final String[] b = {"_data"};
    public final ContentResolver a;

    public xy4$a(ContentResolver contentResolver) {
        this.a = contentResolver;
    }

    @Override // defpackage.zy4
    public Cursor a(Uri uri) {
        return this.a.query(MediaStore$Images$Thumbnails.EXTERNAL_CONTENT_URI, b, "kind = 1 AND image_id = ?", new String[]{uri.getLastPathSegment()}, null);
    }
}
