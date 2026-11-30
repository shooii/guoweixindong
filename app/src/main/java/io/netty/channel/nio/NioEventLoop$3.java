package io.netty.channel.nio;

import io.netty.util.internal.PlatformDependent;
import java.security.PrivilegedAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class NioEventLoop$3 implements PrivilegedAction<Object> {
    final /* synthetic */ NioEventLoop this$0;

    public NioEventLoop$3(NioEventLoop nioEventLoop) {
        this.this$0 = nioEventLoop;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        try {
            return Class.forName("sun.nio.ch.SelectorImpl", false, PlatformDependent.getSystemClassLoader());
        } catch (Throwable th) {
            return th;
        }
    }
}
