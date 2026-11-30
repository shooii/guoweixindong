package defpackage;

import android.content.res.Resources;
import android.net.Uri;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class f74$b implements i03 {
    public final Resources a;

    public f74$b(Resources resources) {
        this.a = resources;
    }

    @Override // defpackage.i03
    public h03 c(y23 y23Var) {
        return new f74(this.a, y23Var.d(Uri.class, InputStream.class));
    }
}
