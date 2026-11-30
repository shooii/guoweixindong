package com.huawei.secure.android.common.util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LogsUtil$a extends Throwable {
    private static final long d = 7129050843360571879L;
    private String a;
    private Throwable b;
    private Throwable c;

    public LogsUtil$a(Throwable th) {
        this.c = th;
    }

    public void a(Throwable th) {
        this.b = th;
    }

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        Throwable th;
        th = this.b;
        if (th == this) {
            th = null;
        }
        return th;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.a;
    }

    @Override // java.lang.Throwable
    public String toString() {
        Throwable th = this.c;
        if (th == null) {
            return "";
        }
        String name = th.getClass().getName();
        if (this.a == null) {
            return name;
        }
        String strConcat = name.concat(": ");
        boolean zStartsWith = this.a.startsWith(strConcat);
        String str = this.a;
        if (zStartsWith) {
            return str;
        }
        return strConcat + str;
    }

    public void a(String str) {
        this.a = str;
    }
}
