package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.Resources$Theme;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class b21$b implements i03, b21$e {
    public final Context a;

    public b21$b(Context context) {
        this.a = context;
    }

    @Override // defpackage.b21$e
    public Class a() {
        return Drawable.class;
    }

    @Override // defpackage.b21$e
    public /* bridge */ /* synthetic */ Object b(Resources$Theme resources$Theme, Resources resources, int i) {
        return e(resources$Theme, resources, i);
    }

    @Override // defpackage.i03
    public h03 c(y23 y23Var) {
        return new b21(this.a, this);
    }

    @Override // defpackage.b21$e
    public /* bridge */ /* synthetic */ void close(Object obj) {
        d((Drawable) obj);
    }

    public Drawable e(Resources$Theme resources$Theme, Resources resources, int i) {
        return o31.a(this.a, i, resources$Theme);
    }

    public void d(Drawable drawable) {
    }
}
