package defpackage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class pr2 extends t33 implements vn2 {
    private static final long serialVersionUID = 9044267456635152283L;

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void debug(String str);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void debug(String str, Object obj);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void debug(String str, Object obj, Object obj2);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void debug(String str, Throwable th);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void debug(String str, Object... objArr);

    @Override // defpackage.t33
    public void debug(or2 or2Var, String str) {
        debug(str);
    }

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void error(String str);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void error(String str, Object obj);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void error(String str, Object obj, Object obj2);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void error(String str, Throwable th);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void error(String str, Object... objArr);

    @Override // defpackage.t33
    public void error(or2 or2Var, String str) {
        error(str);
    }

    @Override // defpackage.t33, defpackage.vn2
    public /* bridge */ /* synthetic */ String getName() {
        return super.getName();
    }

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void info(String str);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void info(String str, Object obj);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void info(String str, Object obj, Object obj2);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void info(String str, Throwable th);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void info(String str, Object... objArr);

    @Override // defpackage.t33
    public void info(or2 or2Var, String str) {
        info(str);
    }

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ boolean isDebugEnabled();

    @Override // defpackage.t33
    public boolean isDebugEnabled(or2 or2Var) {
        return isDebugEnabled();
    }

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ boolean isErrorEnabled();

    @Override // defpackage.t33
    public boolean isErrorEnabled(or2 or2Var) {
        return isErrorEnabled();
    }

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ boolean isInfoEnabled();

    @Override // defpackage.t33
    public boolean isInfoEnabled(or2 or2Var) {
        return isInfoEnabled();
    }

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ boolean isTraceEnabled();

    @Override // defpackage.t33
    public boolean isTraceEnabled(or2 or2Var) {
        return isTraceEnabled();
    }

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ boolean isWarnEnabled();

    @Override // defpackage.t33
    public boolean isWarnEnabled(or2 or2Var) {
        return isWarnEnabled();
    }

    public String toString() {
        return getClass().getName() + "(" + getName() + ")";
    }

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void trace(String str);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void trace(String str, Object obj);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void trace(String str, Object obj, Object obj2);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void trace(String str, Throwable th);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void trace(String str, Object... objArr);

    @Override // defpackage.t33
    public void trace(or2 or2Var, String str) {
        trace(str);
    }

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void warn(String str);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void warn(String str, Object obj);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void warn(String str, Object obj, Object obj2);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void warn(String str, Throwable th);

    @Override // defpackage.t33, defpackage.vn2
    public abstract /* synthetic */ void warn(String str, Object... objArr);

    @Override // defpackage.t33
    public void warn(or2 or2Var, String str) {
        warn(str);
    }

    @Override // defpackage.t33
    public void debug(or2 or2Var, String str, Object obj) {
        debug(str, obj);
    }

    @Override // defpackage.t33
    public void error(or2 or2Var, String str, Object obj) {
        error(str, obj);
    }

    @Override // defpackage.t33
    public void info(or2 or2Var, String str, Object obj) {
        info(str, obj);
    }

    @Override // defpackage.t33
    public void trace(or2 or2Var, String str, Object obj) {
        trace(str, obj);
    }

    @Override // defpackage.t33
    public void warn(or2 or2Var, String str, Object obj) {
        warn(str, obj);
    }

    @Override // defpackage.t33
    public void debug(or2 or2Var, String str, Object obj, Object obj2) {
        debug(str, obj, obj2);
    }

    @Override // defpackage.t33
    public void error(or2 or2Var, String str, Object obj, Object obj2) {
        error(str, obj, obj2);
    }

    @Override // defpackage.t33
    public void info(or2 or2Var, String str, Object obj, Object obj2) {
        info(str, obj, obj2);
    }

    @Override // defpackage.t33
    public void trace(or2 or2Var, String str, Object obj, Object obj2) {
        trace(str, obj, obj2);
    }

    @Override // defpackage.t33
    public void warn(or2 or2Var, String str, Object obj, Object obj2) {
        warn(str, obj, obj2);
    }

    @Override // defpackage.t33
    public void debug(or2 or2Var, String str, Object... objArr) {
        debug(str, objArr);
    }

    @Override // defpackage.t33
    public void error(or2 or2Var, String str, Object... objArr) {
        error(str, objArr);
    }

    @Override // defpackage.t33
    public void info(or2 or2Var, String str, Object... objArr) {
        info(str, objArr);
    }

    @Override // defpackage.t33
    public void trace(or2 or2Var, String str, Object... objArr) {
        trace(str, objArr);
    }

    @Override // defpackage.t33
    public void warn(or2 or2Var, String str, Object... objArr) {
        warn(str, objArr);
    }

    @Override // defpackage.t33
    public void debug(or2 or2Var, String str, Throwable th) {
        debug(str, th);
    }

    @Override // defpackage.t33
    public void error(or2 or2Var, String str, Throwable th) {
        error(str, th);
    }

    @Override // defpackage.t33
    public void info(or2 or2Var, String str, Throwable th) {
        info(str, th);
    }

    @Override // defpackage.t33
    public void trace(or2 or2Var, String str, Throwable th) {
        trace(str, th);
    }

    @Override // defpackage.t33
    public void warn(or2 or2Var, String str, Throwable th) {
        warn(str, th);
    }
}
