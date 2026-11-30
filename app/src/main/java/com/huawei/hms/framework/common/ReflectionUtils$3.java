package com.huawei.hms.framework.common;

import java.lang.reflect.Field;
import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ReflectionUtils$3 implements PrivilegedAction {
    final /* synthetic */ Field val$field;

    public ReflectionUtils$3(Field field) {
        this.val$field = field;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        this.val$field.setAccessible(true);
        return null;
    }
}
