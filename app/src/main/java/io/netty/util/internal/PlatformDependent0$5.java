package io.netty.util.internal;

import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PlatformDependent0$5 implements PrivilegedAction<Object> {
    final /* synthetic */ ByteBuffer val$direct;

    public PlatformDependent0$5(ByteBuffer byteBuffer) {
        this.val$direct = byteBuffer;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        try {
            Constructor<?> declaredConstructor = this.val$direct.getClass().getDeclaredConstructor(Long.TYPE, Integer.TYPE);
            Throwable thTrySetAccessible = ReflectionUtil.trySetAccessible(declaredConstructor, true);
            return thTrySetAccessible != null ? thTrySetAccessible : declaredConstructor;
        } catch (NoSuchMethodException e) {
            return e;
        } catch (SecurityException e2) {
            return e2;
        }
    }
}
