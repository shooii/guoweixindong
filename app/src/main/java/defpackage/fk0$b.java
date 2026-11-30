package defpackage;

import android.content.ClipData;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContentInfo$Builder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fk0$b implements fk0$c {
    public final ContentInfo$Builder a;

    public fk0$b(ClipData clipData, int i) {
        this.a = gk0.a(clipData, i);
    }

    @Override // defpackage.fk0$c
    public void a(Uri uri) {
        this.a.setLinkUri(uri);
    }

    @Override // defpackage.fk0$c
    public fk0 build() {
        return new fk0(new fk0$e(this.a.build()));
    }

    @Override // defpackage.fk0$c
    public void setExtras(Bundle bundle) {
        this.a.setExtras(bundle);
    }

    @Override // defpackage.fk0$c
    public void setFlags(int i) {
        this.a.setFlags(i);
    }
}
