package androidx.camera.camera2;

import android.content.Context;
import defpackage.a70;
import defpackage.a70$a;
import defpackage.c92;
import defpackage.f20;
import defpackage.g20;
import defpackage.h20;
import defpackage.i20;
import defpackage.k75;
import defpackage.l60;
import defpackage.m40;
import defpackage.q20;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class Camera2Config {
    public static /* synthetic */ k75 a(Context context) {
        return new q20(context);
    }

    public static /* synthetic */ m40 b(Context context, Object obj, Set set) throws c92 {
        try {
            return new i20(context, obj, set);
        } catch (l60 e) {
            throw new c92(e);
        }
    }

    public static a70 c() {
        f20 f20Var = new f20();
        g20 g20Var = new g20();
        return new a70$a().c(f20Var).e(g20Var).i(new h20()).d(0).f(true).a();
    }
}
