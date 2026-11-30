package defpackage;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class i1 implements yl2 {
    public static final boolean d = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger e = Logger.getLogger(i1.class.getName());
    public static final i1$b f;
    public static final Object g;
    public volatile Object a;
    public volatile i1$e b;
    public volatile i1$h c;

    static {
        i1$b i1_g;
        try {
            i1_g = new i1$f(AtomicReferenceFieldUpdater.newUpdater(i1$h.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(i1$h.class, i1$h.class, "b"), AtomicReferenceFieldUpdater.newUpdater(i1.class, i1$h.class, "c"), AtomicReferenceFieldUpdater.newUpdater(i1.class, i1$e.class, "b"), AtomicReferenceFieldUpdater.newUpdater(i1.class, Object.class, "a"));
            th = null;
        } catch (Throwable th) {
            th = th;
            i1_g = new i1$g();
        }
        f = i1_g;
        if (th != null) {
            e.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        g = new Object();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void b(StringBuilder sb) {
        try {
            Object objJ = j(this);
            sb.append("SUCCESS, result=[");
            sb.append(q(objJ));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        }
    }

    private static CancellationException d(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    public static Object e(Object obj) {
        obj.getClass();
        return obj;
    }

    public static void g(i1 i1Var) {
        i1Var.m();
        i1Var.c();
        i1$e i1_eF = i1Var.f(null);
        while (i1_eF != null) {
            i1$e i1_e = i1_eF.c;
            h(i1_eF.a, i1_eF.b);
            i1_eF = i1_e;
        }
    }

    private static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            e.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    private Object i(Object obj) throws ExecutionException {
        if (obj instanceof i1$c) {
            throw d("Task was cancelled.", ((i1$c) obj).b);
        }
        if (obj instanceof i1$d) {
            throw new ExecutionException(((i1$d) obj).a);
        }
        if (obj == g) {
            return null;
        }
        return obj;
    }

    public static Object j(Future future) {
        Object obj;
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }

    private void m() {
        i1$h i1_h;
        do {
            i1_h = this.c;
        } while (!f.c(this, i1_h, i1$h.c));
        while (i1_h != null) {
            i1_h.b();
            i1_h = i1_h.b;
        }
    }

    public final void a(Runnable runnable, Executor executor) {
        e(runnable);
        e(executor);
        i1$e i1_e = this.b;
        if (i1_e != i1$e.d) {
            i1$e i1_e2 = new i1$e(runnable, executor);
            do {
                i1_e2.c = i1_e;
                if (f.a(this, i1_e, i1_e2)) {
                    return;
                } else {
                    i1_e = this.b;
                }
            } while (i1_e != i1$e.d);
        }
        h(runnable, executor);
    }

    public final boolean cancel(boolean z) {
        i1$c i1_c;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                i1_c = new i1$c(z, new CancellationException("Future.cancel() was called."));
            } else {
                i1_c = z ? i1$c.c : i1$c.d;
            }
            if (f.b(this, obj, i1_c)) {
                if (z) {
                    k();
                }
                g(this);
                return true;
            }
        }
        return false;
    }

    public final i1$e f(i1$e i1_e) {
        i1$e i1_e2;
        do {
            i1_e2 = this.b;
        } while (!f.a(this, i1_e2, i1$e.d));
        while (true) {
            i1$e i1_e3 = i1_e;
            i1_e = i1_e2;
            if (i1_e == null) {
                return i1_e3;
            }
            i1_e2 = i1_e.c;
            i1_e.c = i1_e3;
        }
    }

    public final Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if (obj != null) {
            return i(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            i1$h i1_h = this.c;
            if (i1_h != i1$h.c) {
                i1$h i1_h2 = new i1$h();
                while (true) {
                    i1_h2.a(i1_h);
                    if (f.c(this, i1_h, i1_h2)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                n(i1_h2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return i(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        n(i1_h2);
                        break;
                    }
                    i1_h = this.c;
                    if (i1_h == i1$h.c) {
                    }
                }
            }
            return i(this.a);
        }
        while (nanos > 0) {
            Object obj3 = this.a;
            if (obj3 != null) {
                return i(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String strConcat = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String strConcat2 = strConcat.concat(" (plus ");
            long j2 = -nanos;
            long jConvert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strConcat3 = strConcat2 + jConvert + " " + lowerCase;
                if (z) {
                    strConcat3 = strConcat3.concat(",");
                }
                strConcat2 = strConcat3.concat(" ");
            }
            if (z) {
                strConcat2 = strConcat2 + nanos2 + " nanoseconds ";
            }
            strConcat = strConcat2.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(strConcat.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(strConcat + " for " + string);
    }

    public final boolean isCancelled() {
        return this.a instanceof i1$c;
    }

    public final boolean isDone() {
        return this.a != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String l() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void n(i1$h i1_h) {
        i1_h.a = null;
        while (true) {
            i1$h i1_h2 = this.c;
            if (i1_h2 == i1$h.c) {
                return;
            }
            i1$h i1_h3 = null;
            while (i1_h2 != null) {
                i1$h i1_h4 = i1_h2.b;
                if (i1_h2.a != null) {
                    i1_h3 = i1_h2;
                } else if (i1_h3 != null) {
                    i1_h3.b = i1_h4;
                    if (i1_h3.a == null) {
                    }
                } else if (!f.c(this, i1_h2, i1_h4)) {
                }
                i1_h2 = i1_h4;
            }
            return;
        }
    }

    public boolean o(Object obj) {
        if (obj == null) {
            obj = g;
        }
        if (!f.b(this, null, obj)) {
            return false;
        }
        g(this);
        return true;
    }

    public boolean p(Throwable th) {
        if (!f.b(this, null, new i1$d((Throwable) e(th)))) {
            return false;
        }
        g(this);
        return true;
    }

    public final String q(Object obj) {
        return obj == this ? "this future" : String.valueOf(obj);
    }

    public String toString() {
        String strL;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            b(sb);
        } else {
            try {
                strL = l();
            } catch (RuntimeException e2) {
                strL = "Exception thrown from implementation: " + e2.getClass();
            }
            if (strL != null && !strL.isEmpty()) {
                sb.append("PENDING, info=[");
                sb.append(strL);
                sb.append("]");
            } else if (isDone()) {
                b(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void c() {
    }

    public void k() {
    }

    public final Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return i(obj2);
            }
            i1$h i1_h = this.c;
            if (i1_h != i1$h.c) {
                i1$h i1_h2 = new i1$h();
                do {
                    i1_h2.a(i1_h);
                    if (f.c(this, i1_h, i1_h2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                n(i1_h2);
                                throw new InterruptedException();
                            }
                        } while (!(obj != null));
                        return i(obj);
                    }
                    i1_h = this.c;
                } while (i1_h != i1$h.c);
            }
            return i(this.a);
        }
        throw new InterruptedException();
    }
}
