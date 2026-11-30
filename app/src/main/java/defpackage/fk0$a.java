package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Build$VERSION;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fk0$a {
    public final fk0$c a;

    public fk0$a(ClipData clipData, int i) {
        if (Build$VERSION.SDK_INT >= 31) {
            this.a = new fk0$b(clipData, i);
        } else {
            this.a = new fk0$d(clipData, i);
        }
    }

    public fk0 a() {
        return this.a.build();
    }

    public fk0$a b(Bundle bundle) {
        this.a.setExtras(bundle);
        return this;
    }

    public fk0$a c(int i) {
        this.a.setFlags(i);
        return this;
    }

    public fk0$a d(Uri uri) {
        this.a.a(uri);
        return this;
    }
}
