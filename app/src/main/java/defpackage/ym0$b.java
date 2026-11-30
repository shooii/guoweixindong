package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ym0$b implements x35$a {
    public Context a;

    public ym0$b() {
    }

    @Override // defpackage.x35$a
    public /* bridge */ /* synthetic */ x35$a a(Context context) {
        return b(context);
    }

    public ym0$b b(Context context) {
        this.a = (Context) dw3.b(context);
        return this;
    }

    @Override // defpackage.x35$a
    public x35 build() {
        dw3.a(this.a, Context.class);
        return new ym0(this.a, null);
    }

    public /* synthetic */ ym0$b(ym0$a ym0_a) {
        this();
    }
}
