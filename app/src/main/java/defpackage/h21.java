package defpackage;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class h21 {
    public final Map a = new HashMap();
    public final h21$b b = new h21$b();

    public void a(String str) {
        h21$a h21_aA;
        synchronized (this) {
            try {
                h21_aA = (h21$a) this.a.get(str);
                if (h21_aA == null) {
                    h21_aA = this.b.a();
                    this.a.put(str, h21_aA);
                }
                h21_aA.b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        h21_aA.a.lock();
    }

    public void b(String str) {
        h21$a h21_a;
        synchronized (this) {
            try {
                h21_a = (h21$a) cw3.d(this.a.get(str));
                int i = h21_a.b;
                if (i < 1) {
                    throw new IllegalStateException("Cannot release a lock that is not held, safeKey: " + str + ", interestedThreads: " + h21_a.b);
                }
                int i2 = i - 1;
                h21_a.b = i2;
                if (i2 == 0) {
                    h21$a h21_a2 = (h21$a) this.a.remove(str);
                    if (!h21_a2.equals(h21_a)) {
                        throw new IllegalStateException("Removed the wrong lock, expected to remove: " + h21_a + ", but actually removed: " + h21_a2 + ", safeKey: " + str);
                    }
                    this.b.b(h21_a2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        h21_a.a.unlock();
    }
}
