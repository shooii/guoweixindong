package defpackage;

import java.io.ObjectStreamException;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class t33 implements vn2, Serializable {
    private static final long serialVersionUID = 7535258609338176893L;
    protected String name;

    @Override // defpackage.vn2
    public abstract /* synthetic */ void debug(String str);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void debug(String str, Object obj);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void debug(String str, Object obj, Object obj2);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void debug(String str, Throwable th);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void debug(String str, Object... objArr);

    public abstract /* synthetic */ void debug(or2 or2Var, String str);

    public abstract /* synthetic */ void debug(or2 or2Var, String str, Object obj);

    public abstract /* synthetic */ void debug(or2 or2Var, String str, Object obj, Object obj2);

    public abstract /* synthetic */ void debug(or2 or2Var, String str, Throwable th);

    public abstract /* synthetic */ void debug(or2 or2Var, String str, Object... objArr);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void error(String str);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void error(String str, Object obj);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void error(String str, Object obj, Object obj2);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void error(String str, Throwable th);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void error(String str, Object... objArr);

    public abstract /* synthetic */ void error(or2 or2Var, String str);

    public abstract /* synthetic */ void error(or2 or2Var, String str, Object obj);

    public abstract /* synthetic */ void error(or2 or2Var, String str, Object obj, Object obj2);

    public abstract /* synthetic */ void error(or2 or2Var, String str, Throwable th);

    public abstract /* synthetic */ void error(or2 or2Var, String str, Object... objArr);

    @Override // defpackage.vn2
    public String getName() {
        return this.name;
    }

    @Override // defpackage.vn2
    public abstract /* synthetic */ void info(String str);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void info(String str, Object obj);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void info(String str, Object obj, Object obj2);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void info(String str, Throwable th);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void info(String str, Object... objArr);

    public abstract /* synthetic */ void info(or2 or2Var, String str);

    public abstract /* synthetic */ void info(or2 or2Var, String str, Object obj);

    public abstract /* synthetic */ void info(or2 or2Var, String str, Object obj, Object obj2);

    public abstract /* synthetic */ void info(or2 or2Var, String str, Throwable th);

    public abstract /* synthetic */ void info(or2 or2Var, String str, Object... objArr);

    @Override // defpackage.vn2
    public abstract /* synthetic */ boolean isDebugEnabled();

    public abstract /* synthetic */ boolean isDebugEnabled(or2 or2Var);

    @Override // defpackage.vn2
    public abstract /* synthetic */ boolean isErrorEnabled();

    public abstract /* synthetic */ boolean isErrorEnabled(or2 or2Var);

    @Override // defpackage.vn2
    public abstract /* synthetic */ boolean isInfoEnabled();

    public abstract /* synthetic */ boolean isInfoEnabled(or2 or2Var);

    @Override // defpackage.vn2
    public abstract /* synthetic */ boolean isTraceEnabled();

    public abstract /* synthetic */ boolean isTraceEnabled(or2 or2Var);

    @Override // defpackage.vn2
    public abstract /* synthetic */ boolean isWarnEnabled();

    public abstract /* synthetic */ boolean isWarnEnabled(or2 or2Var);

    public Object readResolve() throws ObjectStreamException {
        return xn2.i(getName());
    }

    @Override // defpackage.vn2
    public abstract /* synthetic */ void trace(String str);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void trace(String str, Object obj);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void trace(String str, Object obj, Object obj2);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void trace(String str, Throwable th);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void trace(String str, Object... objArr);

    public abstract /* synthetic */ void trace(or2 or2Var, String str);

    public abstract /* synthetic */ void trace(or2 or2Var, String str, Object obj);

    public abstract /* synthetic */ void trace(or2 or2Var, String str, Object obj, Object obj2);

    public abstract /* synthetic */ void trace(or2 or2Var, String str, Throwable th);

    public abstract /* synthetic */ void trace(or2 or2Var, String str, Object... objArr);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void warn(String str);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void warn(String str, Object obj);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void warn(String str, Object obj, Object obj2);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void warn(String str, Throwable th);

    @Override // defpackage.vn2
    public abstract /* synthetic */ void warn(String str, Object... objArr);

    public abstract /* synthetic */ void warn(or2 or2Var, String str);

    public abstract /* synthetic */ void warn(or2 or2Var, String str, Object obj);

    public abstract /* synthetic */ void warn(or2 or2Var, String str, Object obj, Object obj2);

    public abstract /* synthetic */ void warn(or2 or2Var, String str, Throwable th);

    public abstract /* synthetic */ void warn(or2 or2Var, String str, Object... objArr);
}
