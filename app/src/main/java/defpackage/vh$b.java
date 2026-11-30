package defpackage;

import android.content.Context;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vh$b {
    public final Context a;
    public BiConsumer b;
    public ms0$b c;
    public ms0$d d;
    public nf e;

    public vh$b(Context context) {
        this.a = context != null ? context.getApplicationContext() : null;
        this.d = ms0$d.a;
        if (context == null) {
            this.e = nf.c;
        }
    }

    public static /* synthetic */ Context a(vh$b vh_b) {
        return vh_b.a;
    }

    public static /* synthetic */ BiConsumer b(vh$b vh_b) {
        return vh_b.b;
    }

    public static /* synthetic */ ms0$b c(vh$b vh_b) {
        return vh_b.c;
    }

    public static /* synthetic */ ms0$d d(vh$b vh_b) {
        return vh_b.d;
    }

    public static /* synthetic */ nf e(vh$b vh_b) {
        return vh_b.e;
    }

    public static /* synthetic */ ms0$e f(vh$b vh_b) {
        vh_b.getClass();
        return null;
    }

    public vh g() {
        if (this.c == null) {
            this.c = new js0(this.a);
        }
        return new vh(this, null);
    }

    public vh$b h(nf nfVar) {
        if (this.a == null) {
            this.e = nfVar;
        }
        return this;
    }

    public vh$b i(ms0$b ms0_b) {
        this.c = ms0_b;
        return this;
    }

    public vh$b j(ms0$d ms0_d) {
        this.d = ms0_d;
        return this;
    }

    public vh$b k(ms0$e ms0_e) {
        return this;
    }
}
