package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class pz3$a implements i03 {
    public final Context a;
    public final Class b;

    public pz3$a(Context context, Class cls) {
        this.a = context;
        this.b = cls;
    }

    @Override // defpackage.i03
    public final h03 c(y23 y23Var) {
        return new pz3(this.a, y23Var.d(File.class, this.b), y23Var.d(Uri.class, this.b), this.b);
    }
}
