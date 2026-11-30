package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class xm0$b implements bb0$a {
    public Context a;

    public xm0$b() {
    }

    @Override // defpackage.bb0$a
    public /* bridge */ /* synthetic */ bb0$a a(Context context) {
        return b(context);
    }

    public xm0$b b(Context context) {
        this.a = (Context) bw3.b(context);
        return this;
    }

    @Override // defpackage.bb0$a
    public bb0 build() {
        bw3.a(this.a, Context.class);
        return new xm0$c(this.a, null);
    }

    public /* synthetic */ xm0$b(xm0$a xm0_a) {
        this();
    }
}
