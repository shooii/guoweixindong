package io.netty.util.internal;

import java.security.PrivilegedAction;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PlatformDependent0$3 implements PrivilegedAction<Object> {
    final /* synthetic */ Unsafe val$finalUnsafe;

    public PlatformDependent0$3(Unsafe unsafe) {
        this.val$finalUnsafe = unsafe;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        try {
            this.val$finalUnsafe.getClass().getDeclaredMethod("storeFence", null);
            return null;
        } catch (NoSuchMethodException e) {
            return e;
        } catch (SecurityException e2) {
            return e2;
        }
    }
}
