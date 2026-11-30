package io.netty.util.internal;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.security.PrivilegedAction;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PlatformDependent0$4 implements PrivilegedAction<Object> {
    final /* synthetic */ ByteBuffer val$direct;
    final /* synthetic */ Unsafe val$finalUnsafe;

    public PlatformDependent0$4(Unsafe unsafe, ByteBuffer byteBuffer) {
        this.val$finalUnsafe = unsafe;
        this.val$direct = byteBuffer;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        try {
            Field declaredField = Buffer.class.getDeclaredField("address");
            if (this.val$finalUnsafe.getLong(this.val$direct, this.val$finalUnsafe.objectFieldOffset(declaredField)) == 0) {
                return null;
            }
            return declaredField;
        } catch (NoSuchFieldException e) {
            return e;
        } catch (SecurityException e2) {
            return e2;
        }
    }
}
