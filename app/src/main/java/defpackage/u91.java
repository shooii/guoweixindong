package defpackage;

import java.util.Queue;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class u91 implements vn2 {
    public String a;
    public tp4 b;
    public Queue c;

    public u91(tp4 tp4Var, Queue queue) {
        this.b = tp4Var;
        this.a = tp4Var.getName();
        this.c = queue;
    }

    public final void a(bk2 bk2Var, or2 or2Var, String str, Object[] objArr, Throwable th) {
        vp4 vp4Var = new vp4();
        vp4Var.j(System.currentTimeMillis());
        vp4Var.c(bk2Var);
        vp4Var.d(this.b);
        vp4Var.e(this.a);
        vp4Var.f(or2Var);
        vp4Var.g(str);
        vp4Var.h(Thread.currentThread().getName());
        vp4Var.b(objArr);
        vp4Var.i(th);
        this.c.add(vp4Var);
    }

    public final void b(bk2 bk2Var, or2 or2Var, String str, Object obj, Object obj2) {
        if (obj2 instanceof Throwable) {
            a(bk2Var, or2Var, str, new Object[]{obj}, (Throwable) obj2);
        } else {
            a(bk2Var, or2Var, str, new Object[]{obj, obj2}, null);
        }
    }

    public final void c(bk2 bk2Var, or2 or2Var, String str, Object[] objArr) {
        Throwable thK = kx2.k(objArr);
        if (thK != null) {
            a(bk2Var, or2Var, str, kx2.s(objArr), thK);
        } else {
            a(bk2Var, or2Var, str, objArr, null);
        }
    }

    public final void d(bk2 bk2Var, or2 or2Var, String str, Throwable th) {
        a(bk2Var, or2Var, str, null, th);
    }

    @Override // defpackage.vn2
    public void debug(String str, Object obj, Object obj2) {
        b(bk2.DEBUG, null, str, obj, obj2);
    }

    public final void e(bk2 bk2Var, or2 or2Var, String str, Object obj) {
        a(bk2Var, or2Var, str, new Object[]{obj}, null);
    }

    @Override // defpackage.vn2
    public void error(String str, Object obj, Object obj2) {
        b(bk2.ERROR, null, str, obj, obj2);
    }

    @Override // defpackage.vn2
    public String getName() {
        return this.a;
    }

    @Override // defpackage.vn2
    public void info(String str, Object obj, Object obj2) {
        b(bk2.INFO, null, str, obj, obj2);
    }

    @Override // defpackage.vn2
    public boolean isDebugEnabled() {
        return true;
    }

    @Override // defpackage.vn2
    public boolean isErrorEnabled() {
        return true;
    }

    @Override // defpackage.vn2
    public boolean isInfoEnabled() {
        return true;
    }

    @Override // defpackage.vn2
    public boolean isTraceEnabled() {
        return true;
    }

    @Override // defpackage.vn2
    public boolean isWarnEnabled() {
        return true;
    }

    @Override // defpackage.vn2
    public void trace(String str, Object obj, Object obj2) {
        b(bk2.TRACE, null, str, obj, obj2);
    }

    @Override // defpackage.vn2
    public void warn(String str, Object obj, Object obj2) {
        b(bk2.WARN, null, str, obj, obj2);
    }

    @Override // defpackage.vn2
    public void debug(String str, Object obj) {
        e(bk2.DEBUG, null, str, obj);
    }

    @Override // defpackage.vn2
    public void error(String str, Object obj) {
        e(bk2.ERROR, null, str, obj);
    }

    @Override // defpackage.vn2
    public void info(String str, Object obj) {
        e(bk2.INFO, null, str, obj);
    }

    @Override // defpackage.vn2
    public void trace(String str, Object obj) {
        e(bk2.TRACE, null, str, obj);
    }

    @Override // defpackage.vn2
    public void warn(String str, Object obj) {
        e(bk2.WARN, null, str, obj);
    }

    @Override // defpackage.vn2
    public void debug(String str) {
        d(bk2.DEBUG, null, str, null);
    }

    @Override // defpackage.vn2
    public void error(String str) {
        d(bk2.ERROR, null, str, null);
    }

    @Override // defpackage.vn2
    public void info(String str) {
        d(bk2.INFO, null, str, null);
    }

    @Override // defpackage.vn2
    public void trace(String str) {
        d(bk2.TRACE, null, str, null);
    }

    @Override // defpackage.vn2
    public void warn(String str) {
        d(bk2.WARN, null, str, null);
    }

    @Override // defpackage.vn2
    public void debug(String str, Object... objArr) {
        c(bk2.DEBUG, null, str, objArr);
    }

    @Override // defpackage.vn2
    public void error(String str, Object... objArr) {
        c(bk2.ERROR, null, str, objArr);
    }

    @Override // defpackage.vn2
    public void info(String str, Object... objArr) {
        c(bk2.INFO, null, str, objArr);
    }

    @Override // defpackage.vn2
    public void trace(String str, Object... objArr) {
        c(bk2.TRACE, null, str, objArr);
    }

    @Override // defpackage.vn2
    public void warn(String str, Object... objArr) {
        c(bk2.WARN, null, str, objArr);
    }

    @Override // defpackage.vn2
    public void debug(String str, Throwable th) {
        d(bk2.DEBUG, null, str, th);
    }

    @Override // defpackage.vn2
    public void error(String str, Throwable th) {
        d(bk2.ERROR, null, str, th);
    }

    @Override // defpackage.vn2
    public void info(String str, Throwable th) {
        d(bk2.INFO, null, str, th);
    }

    @Override // defpackage.vn2
    public void trace(String str, Throwable th) {
        d(bk2.TRACE, null, str, th);
    }

    @Override // defpackage.vn2
    public void warn(String str, Throwable th) {
        d(bk2.WARN, null, str, th);
    }
}
