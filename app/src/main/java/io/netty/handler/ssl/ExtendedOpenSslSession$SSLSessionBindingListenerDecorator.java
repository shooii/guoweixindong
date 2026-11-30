package io.netty.handler.ssl;

import javax.net.ssl.SSLSessionBindingEvent;
import javax.net.ssl.SSLSessionBindingListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ExtendedOpenSslSession$SSLSessionBindingListenerDecorator implements SSLSessionBindingListener {
    final SSLSessionBindingListener delegate;
    final /* synthetic */ ExtendedOpenSslSession this$0;

    public ExtendedOpenSslSession$SSLSessionBindingListenerDecorator(ExtendedOpenSslSession extendedOpenSslSession, SSLSessionBindingListener sSLSessionBindingListener) {
        this.this$0 = extendedOpenSslSession;
        this.delegate = sSLSessionBindingListener;
    }

    @Override // javax.net.ssl.SSLSessionBindingListener
    public void valueBound(SSLSessionBindingEvent sSLSessionBindingEvent) {
        this.delegate.valueBound(new SSLSessionBindingEvent(this.this$0, sSLSessionBindingEvent.getName()));
    }

    @Override // javax.net.ssl.SSLSessionBindingListener
    public void valueUnbound(SSLSessionBindingEvent sSLSessionBindingEvent) {
        this.delegate.valueUnbound(new SSLSessionBindingEvent(this.this$0, sSLSessionBindingEvent.getName()));
    }
}
