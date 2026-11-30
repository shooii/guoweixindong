package com.huawei.secure.android.common.util;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SecurityCommonException extends Exception {
    private static final long c = 1;
    private String a;
    private String b;

    public SecurityCommonException(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public String getMsgDes() {
        return this.b;
    }

    public String getRetCd() {
        return this.a;
    }

    public SecurityCommonException(Throwable th) {
        super(th);
    }

    public SecurityCommonException(String str, Throwable th) {
        super(str, th);
    }

    public SecurityCommonException(String str) {
        super(str);
        this.b = str;
    }

    public SecurityCommonException() {
    }
}
