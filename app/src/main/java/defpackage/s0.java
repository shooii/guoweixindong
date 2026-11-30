package defpackage;

import com.umeng.analytics.pro.bv;
import java.util.Locale;
import java.util.Objects;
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
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class s0 extends ja2 implements yl2 {
    public static final boolean d;
    public static final sj2 e;
    public static final s0$b f;
    public static final Object g;
    public volatile Object a;
    public volatile s0$e b;
    public volatile s0$k c;

    static {
        boolean z;
        Throwable th;
        s0$b s0_g;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = new sj2(s0.class);
        Throwable th2 = null;
        try {
            s0_g = new s0$j(null);
            th = null;
        } catch (Error | Exception e2) {
            th = e2;
            try {
                s0_g = new s0$f(AtomicReferenceFieldUpdater.newUpdater(s0$k.class, Thread.class, bv.av), AtomicReferenceFieldUpdater.newUpdater(s0$k.class, s0$k.class, "b"), AtomicReferenceFieldUpdater.newUpdater(s0.class, s0$k.class, bv.aF), AtomicReferenceFieldUpdater.newUpdater(s0.class, s0$e.class, "b"), AtomicReferenceFieldUpdater.newUpdater(s0.class, Object.class, bv.av));
            } catch (Error | Exception e3) {
                th2 = e3;
                s0_g = new s0$g(null);
            }
        }
        f = s0_g;
        if (th2 != null) {
            sj2 sj2Var = e;
            Logger loggerA = sj2Var.a();
            Level level = Level.SEVERE;
            loggerA.log(level, "UnsafeAtomicHelper is broken!", th);
            sj2Var.a().log(level, "SafeAtomicHelper is broken!", th2);
        }
        g = new Object();
    }

    public static /* synthetic */ s0$b c() {
        return f;
    }

    public static /* synthetic */ Object d(s0 s0Var) {
        return s0Var.a;
    }

    public static /* synthetic */ Object e(s0 s0Var, Object obj) {
        s0Var.a = obj;
        return obj;
    }

    public static /* synthetic */ s0$e f(s0 s0Var) {
        return s0Var.b;
    }

    public static /* synthetic */ s0$e g(s0 s0Var, s0$e s0_e) {
        s0Var.b = s0_e;
        return s0_e;
    }

    public static /* synthetic */ s0$k h(s0 s0Var) {
        return s0Var.c;
    }

    public static /* synthetic */ s0$k i(s0 s0Var, s0$k s0_k) {
        s0Var.c = s0_k;
        return s0_k;
    }

    public static CancellationException n(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    public static void p(s0 s0Var, boolean z) {
        s0Var.v();
        if (z) {
            s0Var.t();
        }
        s0Var.l();
        s0$e s0_eO = s0Var.o(null);
        while (s0_eO != null) {
            s0$e s0_e = s0_eO.c;
            Runnable runnable = s0_eO.a;
            Objects.requireNonNull(runnable);
            Executor executor = s0_eO.b;
            Objects.requireNonNull(executor);
            q(runnable, executor);
            s0_eO = s0_e;
        }
    }

    public static void q(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (Exception e2) {
            e.a().log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e2);
        }
    }

    private static Object s(Future future) {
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

    @Override // defpackage.yl2
    public void a(Runnable runnable, Executor executor) {
        s0$e s0_e;
        fw3.o(runnable, "Runnable was null.");
        fw3.o(executor, "Executor was null.");
        if (!isDone() && (s0_e = this.b) != s0$e.d) {
            s0$e s0_e2 = new s0$e(runnable, executor);
            do {
                s0_e2.c = s0_e;
                if (f.a(this, s0_e, s0_e2)) {
                    return;
                } else {
                    s0_e = this.b;
                }
            } while (s0_e != s0$e.d);
        }
        q(runnable, executor);
    }

    @Override // defpackage.ja2
    public final Throwable b() {
        if (!(this instanceof s0$h)) {
            return null;
        }
        Object obj = this.a;
        if (obj instanceof s0$d) {
            return ((s0$d) obj).a;
        }
        return null;
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        s0$c s0_c;
        Object obj = this.a;
        if (obj == null) {
            if (d) {
                s0_c = new s0$c(z, new CancellationException("Future.cancel() was called."));
            } else {
                s0_c = z ? s0$c.c : s0$c.d;
                Objects.requireNonNull(s0_c);
            }
            if (f.b(this, obj, s0_c)) {
                p(this, z);
                return true;
            }
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) throws InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.a;
        if (obj != null) {
            return r(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            s0$k s0_k = this.c;
            if (s0_k != s0$k.c) {
                s0$k s0_k2 = new s0$k();
                while (true) {
                    s0_k2.a(s0_k);
                    if (f.c(this, s0_k, s0_k2)) {
                        do {
                            oo3.a(this, nanos);
                            if (Thread.interrupted()) {
                                w(s0_k2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.a;
                            if (obj2 != null) {
                                return r(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        w(s0_k2);
                        break;
                    }
                    s0_k = this.c;
                    if (s0_k == s0$k.c) {
                    }
                }
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return r(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.a;
            if (obj4 != null) {
                return r(obj4);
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

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.a instanceof s0$c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.a != null;
    }

    public final void j(StringBuilder sb) {
        try {
            Object objS = s(this);
            sb.append("SUCCESS, result=[");
            m(sb, objS);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        } catch (Exception e3) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e3.getClass());
            sb.append(" thrown from get()]");
        }
    }

    public final void k(StringBuilder sb) {
        String strA;
        int length = sb.length();
        sb.append("PENDING");
        try {
            strA = po4.a(u());
        } catch (Exception | StackOverflowError e2) {
            strA = "Exception thrown from implementation: " + e2.getClass();
        }
        if (strA != null) {
            sb.append(", info=[");
            sb.append(strA);
            sb.append("]");
        }
        if (isDone()) {
            sb.delete(length, sb.length());
            j(sb);
        }
    }

    public final void m(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    public final s0$e o(s0$e s0_e) {
        s0$e s0_eD = f.d(this, s0$e.d);
        s0$e s0_e2 = s0_e;
        while (s0_eD != null) {
            s0$e s0_e3 = s0_eD.c;
            s0_eD.c = s0_e2;
            s0_e2 = s0_eD;
            s0_eD = s0_e3;
        }
        return s0_e2;
    }

    public final Object r(Object obj) throws ExecutionException {
        if (obj instanceof s0$c) {
            throw n("Task was cancelled.", ((s0$c) obj).b);
        }
        if (obj instanceof s0$d) {
            throw new ExecutionException(((s0$d) obj).a);
        }
        return obj == g ? p53.a() : obj;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            j(sb);
        } else {
            k(sb);
        }
        sb.append("]");
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String u() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void v() {
        for (s0$k s0_kE = f.e(this, s0$k.c); s0_kE != null; s0_kE = s0_kE.b) {
            s0_kE.b();
        }
    }

    public final void w(s0$k s0_k) {
        s0_k.a = null;
        while (true) {
            s0$k s0_k2 = this.c;
            if (s0_k2 == s0$k.c) {
                return;
            }
            s0$k s0_k3 = null;
            while (s0_k2 != null) {
                s0$k s0_k4 = s0_k2.b;
                if (s0_k2.a != null) {
                    s0_k3 = s0_k2;
                } else if (s0_k3 != null) {
                    s0_k3.b = s0_k4;
                    if (s0_k3.a == null) {
                    }
                } else if (!f.c(this, s0_k2, s0_k4)) {
                }
                s0_k2 = s0_k4;
            }
            return;
        }
    }

    public boolean x(Object obj) {
        if (obj == null) {
            obj = g;
        }
        if (!f.b(this, null, obj)) {
            return false;
        }
        p(this, false);
        return true;
    }

    public boolean y(Throwable th) {
        if (!f.b(this, null, new s0$d((Throwable) fw3.n(th)))) {
            return false;
        }
        p(this, false);
        return true;
    }

    public void l() {
    }

    public void t() {
    }

    @Override // java.util.concurrent.Future
    public Object get() throws InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.a;
            if (obj2 != null) {
                return r(obj2);
            }
            s0$k s0_k = this.c;
            if (s0_k != s0$k.c) {
                s0$k s0_k2 = new s0$k();
                do {
                    s0_k2.a(s0_k);
                    if (f.c(this, s0_k, s0_k2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.a;
                            } else {
                                w(s0_k2);
                                throw new InterruptedException();
                            }
                        } while (!(obj != null));
                        return r(obj);
                    }
                    s0_k = this.c;
                } while (s0_k != s0$k.c);
            }
            Object obj3 = this.a;
            Objects.requireNonNull(obj3);
            return r(obj3);
        }
        throw new InterruptedException();
    }
}
