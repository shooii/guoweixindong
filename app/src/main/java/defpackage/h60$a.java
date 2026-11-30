package defpackage;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h60$a {
    public b50$a a;
    public final Executor b;
    public final h60$b c;
    public final h60$c d;

    public h60$a(b50$a b50_a, Executor executor, h60$b h60_b, h60$c h60_c) {
        this.a = b50_a;
        this.b = executor;
        this.c = h60_b;
        this.d = h60_c;
    }

    public b50$a a() {
        return this.a;
    }

    public void b() {
        try {
            Executor executor = this.b;
            h60$b h60_b = this.c;
            Objects.requireNonNull(h60_b);
            executor.execute(new g60(h60_b));
        } catch (RejectedExecutionException e) {
            wn2.d("CameraStateRegistry", "Unable to notify camera to configure.", e);
        }
    }

    public void c() {
        try {
            Executor executor = this.b;
            h60$c h60_c = this.d;
            Objects.requireNonNull(h60_c);
            executor.execute(new f60(h60_c));
        } catch (RejectedExecutionException e) {
            wn2.d("CameraStateRegistry", "Unable to notify camera to open.", e);
        }
    }

    public b50$a d(b50$a b50_a) {
        b50$a b50_a2 = this.a;
        this.a = b50_a;
        return b50_a2;
    }
}
