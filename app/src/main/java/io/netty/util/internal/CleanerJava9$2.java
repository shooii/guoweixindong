package io.netty.util.internal;

import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CleanerJava9$2 implements PrivilegedAction<Exception> {
    final /* synthetic */ ByteBuffer val$buffer;

    public CleanerJava9$2(ByteBuffer byteBuffer) {
        this.val$buffer = byteBuffer;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.security.PrivilegedAction
    public Exception run() {
        try {
            CleanerJava9.access$000().invoke(PlatformDependent0.UNSAFE, this.val$buffer);
            return null;
        } catch (IllegalAccessException e) {
            return e;
        } catch (InvocationTargetException e2) {
            return e2;
        }
    }

    @Override // java.security.PrivilegedAction
    public /* bridge */ /* synthetic */ Exception run() {
        return run();
    }
}
