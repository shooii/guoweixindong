package io.netty.util.internal;

import java.nio.ByteBuffer;
import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CleanerJava6$2 implements PrivilegedAction<Throwable> {
    final /* synthetic */ ByteBuffer val$buffer;

    public CleanerJava6$2(ByteBuffer byteBuffer) {
        this.val$buffer = byteBuffer;
    }

    @Override // java.security.PrivilegedAction
    /* JADX INFO: renamed from: run, reason: avoid collision after fix types in other method */
    public Throwable run2() {
        try {
            CleanerJava6.access$000(this.val$buffer);
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    @Override // java.security.PrivilegedAction
    public /* bridge */ /* synthetic */ Throwable run() {
        return run2();
    }
}
