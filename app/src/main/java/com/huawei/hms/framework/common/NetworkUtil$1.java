package com.huawei.hms.framework.common;

import java.lang.reflect.Method;
import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class NetworkUtil$1 implements PrivilegedAction {
    final /* synthetic */ Method val$method;

    public NetworkUtil$1(Method method) {
        this.val$method = method;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        this.val$method.setAccessible(true);
        return null;
    }
}
