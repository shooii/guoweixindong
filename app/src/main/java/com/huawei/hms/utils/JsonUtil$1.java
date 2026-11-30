package com.huawei.hms.utils;

import java.lang.reflect.Field;
import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class JsonUtil$1 implements PrivilegedAction {
    final /* synthetic */ Field a;
    final /* synthetic */ boolean b;

    public JsonUtil$1(Field field, boolean z) {
        this.a = field;
        this.b = z;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        this.a.setAccessible(this.b);
        return null;
    }
}
