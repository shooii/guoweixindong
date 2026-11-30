package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fk0$d implements fk0$c {
    public ClipData a;
    public int b;
    public int c;
    public Uri d;
    public Bundle e;

    public fk0$d(ClipData clipData, int i) {
        this.a = clipData;
        this.b = i;
    }

    @Override // defpackage.fk0$c
    public void a(Uri uri) {
        this.d = uri;
    }

    @Override // defpackage.fk0$c
    public fk0 build() {
        return new fk0(new fk0$g(this));
    }

    @Override // defpackage.fk0$c
    public void setExtras(Bundle bundle) {
        this.e = bundle;
    }

    @Override // defpackage.fk0$c
    public void setFlags(int i) {
        this.c = i;
    }
}
