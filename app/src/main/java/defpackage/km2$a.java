package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class km2$a implements aj3 {
    public final AtomicBoolean a = new AtomicBoolean(true);
    public final gi3$a b;
    public final Executor c;

    public km2$a(Executor executor, gi3$a gi3_a) {
        this.c = executor;
        this.b = gi3_a;
    }

    public static /* synthetic */ void a(km2$a km2_a, km2$b km2_b) {
        if (km2_a.a.get()) {
            if (km2_b.a()) {
                km2_a.b.a(km2_b.d());
            } else {
                hw3.g(km2_b.c());
                km2_a.b.onError(km2_b.c());
            }
        }
    }

    public void b() {
        this.a.set(false);
    }

    public void c(km2$b km2_b) {
        this.c.execute(new jm2(this, km2_b));
    }

    @Override // defpackage.aj3
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        c((km2$b) obj);
    }
}
