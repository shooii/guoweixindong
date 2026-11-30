package defpackage;

import android.content.Context;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class vi4 {
    public static volatile vi4 d;
    public final vi4$c a;
    public final Set b = new HashSet();
    public boolean c;

    public vi4(Context context) {
        this.a = new vi4$d(by1.a(new vi4$a(this, context)), new vi4$b(this));
    }

    public static vi4 a(Context context) {
        if (d == null) {
            synchronized (vi4.class) {
                try {
                    if (d == null) {
                        d = new vi4(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return d;
    }

    public final void b() {
        if (this.c || this.b.isEmpty()) {
            return;
        }
        this.c = this.a.a();
    }

    public final void c() {
        if (this.c && this.b.isEmpty()) {
            this.a.b();
            this.c = false;
        }
    }

    public synchronized void d(li0$a li0_a) {
        this.b.add(li0_a);
        b();
    }

    public synchronized void e(li0$a li0_a) {
        this.b.remove(li0_a);
        c();
    }
}
