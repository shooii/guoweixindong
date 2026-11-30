package io.netty.util.internal;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.PrivilegedAction;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CleanerJava9$1 implements PrivilegedAction<Object> {
    final /* synthetic */ ByteBuffer val$buffer;

    public CleanerJava9$1(ByteBuffer byteBuffer) {
        this.val$buffer = byteBuffer;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        try {
            Unsafe unsafe = PlatformDependent0.UNSAFE;
            Method declaredMethod = unsafe.getClass().getDeclaredMethod("invokeCleaner", ByteBuffer.class);
            declaredMethod.invoke(unsafe, this.val$buffer);
            return declaredMethod;
        } catch (IllegalAccessException e) {
            return e;
        } catch (NoSuchMethodException e2) {
            return e2;
        } catch (InvocationTargetException e3) {
            return e3;
        }
    }
}
