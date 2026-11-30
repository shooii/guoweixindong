package defpackage;

import android.content.ClipDescription;
import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o92 {
    public final o92$b a;

    public o92(o92$b o92_b) {
        this.a = o92_b;
    }

    public static o92 f(Object obj) {
        if (obj == null) {
            return null;
        }
        return new o92(new o92$a(obj));
    }

    public Uri a() {
        return this.a.b();
    }

    public ClipDescription b() {
        return this.a.e();
    }

    public Uri c() {
        return this.a.d();
    }

    public void d() {
        this.a.c();
    }

    public Object e() {
        return this.a.a();
    }
}
