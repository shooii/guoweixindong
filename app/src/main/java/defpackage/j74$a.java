package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class j74$a implements i03 {
    public final Context a;

    public j74$a(Context context) {
        this.a = context;
    }

    @Override // defpackage.i03
    public h03 c(y23 y23Var) {
        return new j74(this.a, y23Var.d(Integer.class, AssetFileDescriptor.class));
    }
}
