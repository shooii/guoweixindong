package defpackage;

import android.content.ContentResolver;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class x65$a implements i03, x65$c {
    public final ContentResolver a;

    public x65$a(ContentResolver contentResolver) {
        this.a = contentResolver;
    }

    @Override // defpackage.x65$c
    public hn0 a(Uri uri) {
        return new me(this.a, uri);
    }

    @Override // defpackage.i03
    public h03 c(y23 y23Var) {
        return new x65(this);
    }
}
