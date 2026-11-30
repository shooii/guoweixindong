package io.netty.util.internal;

import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PlatformDependent0$8 implements PrivilegedAction<Object> {
    final /* synthetic */ Object val$finalInternalUnsafe;

    public PlatformDependent0$8(Object obj) {
        this.val$finalInternalUnsafe = obj;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        try {
            return this.val$finalInternalUnsafe.getClass().getDeclaredMethod("allocateUninitializedArray", Class.class, Integer.TYPE);
        } catch (NoSuchMethodException e) {
            return e;
        } catch (SecurityException e2) {
            return e2;
        }
    }
}
