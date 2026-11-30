package io.netty.util.internal;

import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CleanerJava6$1 implements PrivilegedAction<Object> {
    final /* synthetic */ ByteBuffer val$direct;

    public CleanerJava6$1(ByteBuffer byteBuffer) {
        this.val$direct = byteBuffer;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        try {
            Field declaredField = this.val$direct.getClass().getDeclaredField("cleaner");
            if (!PlatformDependent.hasUnsafe()) {
                declaredField.setAccessible(true);
            }
            return declaredField;
        } catch (Throwable th) {
            return th;
        }
    }
}
