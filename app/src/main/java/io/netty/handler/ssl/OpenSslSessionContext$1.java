package io.netty.handler.ssl;

import java.util.Enumeration;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class OpenSslSessionContext$1 implements Enumeration<byte[]> {
    private final Iterator<OpenSslSessionId> ids;
    final /* synthetic */ OpenSslSessionContext this$0;

    public OpenSslSessionContext$1(OpenSslSessionContext openSslSessionContext) {
        this.this$0 = openSslSessionContext;
        this.ids = OpenSslSessionContext.access$000(openSslSessionContext).getIds().iterator();
    }

    @Override // java.util.Enumeration
    public boolean hasMoreElements() {
        return this.ids.hasNext();
    }

    @Override // java.util.Enumeration
    /* JADX INFO: renamed from: nextElement, reason: avoid collision after fix types in other method */
    public byte[] nextElement2() {
        return this.ids.next().cloneBytes();
    }

    @Override // java.util.Enumeration
    public /* bridge */ /* synthetic */ byte[] nextElement() {
        return nextElement2();
    }
}
