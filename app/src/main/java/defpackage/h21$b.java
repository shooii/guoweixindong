package defpackage;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h21$b {
    public final Queue a = new ArrayDeque();

    public h21$a a() {
        h21$a h21_a;
        synchronized (this.a) {
            h21_a = (h21$a) this.a.poll();
        }
        return h21_a == null ? new h21$a() : h21_a;
    }

    public void b(h21$a h21_a) {
        synchronized (this.a) {
            try {
                if (this.a.size() < 10) {
                    this.a.offer(h21_a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
