package defpackage;

import android.os.Build$VERSION;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vj4 {
    public final vj4$c a;

    public vj4(View view) {
        if (Build$VERSION.SDK_INT >= 30) {
            this.a = new vj4$b(view);
        } else {
            this.a = new vj4$a(view);
        }
    }
}
