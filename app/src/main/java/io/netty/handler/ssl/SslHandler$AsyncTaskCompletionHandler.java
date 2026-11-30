package io.netty.handler.ssl;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class SslHandler$AsyncTaskCompletionHandler implements Runnable {
    boolean didRun;
    private final boolean inUnwrap;
    boolean resumeLater;
    final /* synthetic */ SslHandler this$0;

    public SslHandler$AsyncTaskCompletionHandler(SslHandler sslHandler, boolean z) {
        this.this$0 = sslHandler;
        this.inUnwrap = z;
    }

    public boolean resumeLater() {
        if (this.didRun) {
            return false;
        }
        this.resumeLater = true;
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.didRun = true;
        if (this.resumeLater) {
            SslHandler.access$800(this.this$0, this.inUnwrap).runComplete();
        }
    }
}
