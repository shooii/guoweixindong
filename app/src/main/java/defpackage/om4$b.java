package defpackage;

import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class om4$b implements Runnable {
    public static final Object h = new Object();
    public final Executor a;
    public final gi3$a b;
    public final AtomicReference d;
    public final AtomicBoolean c = new AtomicBoolean(true);
    public Object e = h;
    public int f = -1;
    public boolean g = false;

    public om4$b(AtomicReference atomicReference, Executor executor, gi3$a gi3_a) {
        this.d = atomicReference;
        this.a = executor;
        this.b = gi3_a;
    }

    public void a() {
        this.c.set(false);
    }

    public void b(int i) {
        synchronized (this) {
            try {
                if (this.c.get()) {
                    if (i <= this.f) {
                        return;
                    }
                    this.f = i;
                    if (this.g) {
                        return;
                    }
                    this.g = true;
                    try {
                        this.a.execute(this);
                    } catch (Throwable unused) {
                        synchronized (this) {
                            this.g = false;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this) {
            try {
                if (!this.c.get()) {
                    this.g = false;
                    return;
                }
                Object obj = this.d.get();
                int i = this.f;
                while (true) {
                    if (!Objects.equals(this.e, obj)) {
                        this.e = obj;
                        boolean z = obj instanceof om4$a;
                        gi3$a gi3_a = this.b;
                        if (z) {
                            gi3_a.onError(((om4$a) obj).a());
                        } else {
                            gi3_a.a(obj);
                        }
                    }
                    synchronized (this) {
                        try {
                            if (i == this.f || !this.c.get()) {
                                break;
                                break;
                            } else {
                                obj = this.d.get();
                                i = this.f;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                this.g = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
