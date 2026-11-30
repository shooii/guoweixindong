package io.netty.util.internal;

import java.lang.reflect.Field;
import java.security.PrivilegedAction;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PlatformDependent0$1 implements PrivilegedAction<Object> {
    @Override // java.security.PrivilegedAction
    public Object run() {
        try {
            Field declaredField = Unsafe.class.getDeclaredField("theUnsafe");
            Throwable thTrySetAccessible = ReflectionUtil.trySetAccessible(declaredField, false);
            return thTrySetAccessible != null ? thTrySetAccessible : declaredField.get(null);
        } catch (IllegalAccessException e) {
            return e;
        } catch (NoClassDefFoundError e2) {
            return e2;
        } catch (NoSuchFieldException e3) {
            return e3;
        } catch (SecurityException e4) {
            return e4;
        }
    }
}
