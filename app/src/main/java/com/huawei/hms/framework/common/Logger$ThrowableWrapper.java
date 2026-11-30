package com.huawei.hms.framework.common;

import java.io.IOException;
import java.util.Arrays;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class Logger$ThrowableWrapper extends Throwable {
    private static final long serialVersionUID = 7129050843360571879L;
    private String message;
    private Throwable ownerThrowable;
    private Throwable thisCause;

    private Logger$ThrowableWrapper(Throwable th) {
        this.ownerThrowable = th;
        StackTraceElement[] stackTrace = th.getStackTrace();
        int i = ((th instanceof IOException) || (th instanceof JSONException)) ? 8 : 20;
        if (stackTrace.length > i) {
            setStackTrace((StackTraceElement[]) Arrays.copyOf(stackTrace, i));
        } else {
            setStackTrace(stackTrace);
        }
        setMessage(StringUtils.anonymizeMessage(th.getMessage()));
    }

    public static /* synthetic */ void access$100(Logger$ThrowableWrapper logger$ThrowableWrapper, Throwable th) {
        logger$ThrowableWrapper.setCause(th);
    }

    private synchronized void setCause(Throwable th) {
        this.thisCause = th;
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        Throwable th;
        th = this.thisCause;
        if (th == this) {
            th = null;
        }
        return th;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    @Override // java.lang.Throwable
    public String toString() {
        Throwable th = this.ownerThrowable;
        if (th == null) {
            return "";
        }
        String name = th.getClass().getName();
        if (this.message == null) {
            return name;
        }
        String strConcat = name.concat(": ");
        boolean zStartsWith = this.message.startsWith(strConcat);
        String str = this.message;
        if (zStartsWith) {
            return str;
        }
        return strConcat + str;
    }

    public /* synthetic */ Logger$ThrowableWrapper(Throwable th, Logger$1 logger$1) {
        this(th);
    }
}
