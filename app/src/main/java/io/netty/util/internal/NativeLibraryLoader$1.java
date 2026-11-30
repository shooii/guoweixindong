package io.netty.util.internal;

import java.lang.reflect.Method;
import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class NativeLibraryLoader$1 implements PrivilegedAction<Object> {
    final /* synthetic */ boolean val$absolute;
    final /* synthetic */ Class val$helper;
    final /* synthetic */ String val$name;

    public NativeLibraryLoader$1(Class cls, String str, boolean z) {
        this.val$helper = cls;
        this.val$name = str;
        this.val$absolute = z;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        try {
            Method method = this.val$helper.getMethod("loadLibrary", String.class, Boolean.TYPE);
            method.setAccessible(true);
            return method.invoke(null, this.val$name, Boolean.valueOf(this.val$absolute));
        } catch (Exception e) {
            return e;
        }
    }
}
