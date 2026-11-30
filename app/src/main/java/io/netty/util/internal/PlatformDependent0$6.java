package io.netty.util.internal;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.PrivilegedAction;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PlatformDependent0$6 implements PrivilegedAction<Object> {
    @Override // java.security.PrivilegedAction
    public Object run() {
        try {
            Class<?> cls = Class.forName("java.nio.Bits", false, PlatformDependent0.getSystemClassLoader());
            int iJavaVersion = PlatformDependent0.javaVersion();
            if (PlatformDependent0.access$000() && iJavaVersion >= 9) {
                try {
                    Field declaredField = cls.getDeclaredField(iJavaVersion >= 11 ? "UNALIGNED" : "unaligned");
                    if (declaredField.getType() == Boolean.TYPE) {
                        Unsafe unsafe = PlatformDependent0.UNSAFE;
                        return Boolean.valueOf(unsafe.getBoolean(unsafe.staticFieldBase(declaredField), unsafe.staticFieldOffset(declaredField)));
                    }
                } catch (NoSuchFieldException unused) {
                }
            }
            Method declaredMethod = cls.getDeclaredMethod("unaligned", null);
            Throwable thTrySetAccessible = ReflectionUtil.trySetAccessible(declaredMethod, true);
            return thTrySetAccessible != null ? thTrySetAccessible : declaredMethod.invoke(null, null);
        } catch (ClassNotFoundException e) {
            return e;
        } catch (IllegalAccessException e2) {
            return e2;
        } catch (NoSuchMethodException e3) {
            return e3;
        } catch (SecurityException e4) {
            return e4;
        } catch (InvocationTargetException e5) {
            return e5;
        }
    }
}
