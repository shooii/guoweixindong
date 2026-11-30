package defpackage;

import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class f03$b {
    public static final Queue d = b85.e(0);
    public int a;
    public int b;
    public Object c;

    public static f03$b a(Object obj, int i, int i2) {
        f03$b f03_b;
        Queue queue = d;
        synchronized (queue) {
            f03_b = (f03$b) queue.poll();
        }
        if (f03_b == null) {
            f03_b = new f03$b();
        }
        f03_b.b(obj, i, i2);
        return f03_b;
    }

    public final void b(Object obj, int i, int i2) {
        this.c = obj;
        this.b = i;
        this.a = i2;
    }

    public void c() {
        Queue queue = d;
        synchronized (queue) {
            queue.offer(this);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof f03$b) {
            f03$b f03_b = (f03$b) obj;
            if (this.b == f03_b.b && this.a == f03_b.a && this.c.equals(f03_b.c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.a * 31) + this.b) * 31) + this.c.hashCode();
    }
}
