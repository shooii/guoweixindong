package io.netty.handler.proxy;

import io.netty.handler.codec.rtsp.RtspHeaders$Values;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class ProxyHandler$2 implements Runnable {
    final /* synthetic */ ProxyHandler this$0;

    public ProxyHandler$2(ProxyHandler proxyHandler) {
        this.this$0 = proxyHandler;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (ProxyHandler.access$200(this.this$0).isDone()) {
            return;
        }
        ProxyHandler.access$100(this.this$0, new ProxyConnectException(this.this$0.exceptionMessage(RtspHeaders$Values.TIMEOUT)));
    }
}
