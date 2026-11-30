package defpackage;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class p67 {
    public final Object a = new Object();
    public Queue b;
    public boolean c;

    public final void a(f57 f57Var) {
        synchronized (this.a) {
            try {
                Queue arrayDeque = this.b;
                if (arrayDeque == null) {
                    arrayDeque = new ArrayDeque();
                    this.b = arrayDeque;
                }
                arrayDeque.add(f57Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(kw4 kw4Var) {
        f57 f57Var;
        synchronized (this.a) {
            if (this.b != null && !this.c) {
                this.c = true;
                while (true) {
                    synchronized (this.a) {
                        try {
                            f57Var = (f57) this.b.poll();
                            if (f57Var == null) {
                                this.c = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    f57Var.a(kw4Var);
                }
            }
        }
    }
}
