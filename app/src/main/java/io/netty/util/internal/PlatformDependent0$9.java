package io.netty.util.internal;

import java.nio.ByteBuffer;
import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class PlatformDependent0$9 implements PrivilegedAction<Object> {
    @Override // java.security.PrivilegedAction
    public Object run() {
        try {
            return ByteBuffer.class.getDeclaredMethod("alignedSlice", Integer.TYPE);
        } catch (Exception unused) {
            return null;
        }
    }
}
