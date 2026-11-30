package com.huawei.secure.android.common.util;

import java.lang.reflect.Method;
import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ScreenUtil$a implements PrivilegedAction {
    Method a;

    public ScreenUtil$a(Method method) {
        this.a = method;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        Method method = this.a;
        if (method == null) {
            return null;
        }
        method.setAccessible(true);
        return null;
    }
}
