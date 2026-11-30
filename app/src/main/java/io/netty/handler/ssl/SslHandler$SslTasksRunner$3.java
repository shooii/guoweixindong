package io.netty.handler.ssl;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SslHandler$SslTasksRunner$3 implements Runnable {
    final /* synthetic */ SslHandler$SslTasksRunner this$1;
    final /* synthetic */ Throwable val$cause;

    public SslHandler$SslTasksRunner$3(SslHandler$SslTasksRunner sslHandler$SslTasksRunner, Throwable th) {
        this.this$1 = sslHandler$SslTasksRunner;
        this.val$cause = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        SslHandler.access$1400(this.this$1.this$0, 128);
        SslHandler$SslTasksRunner.access$2100(this.this$1, this.val$cause);
    }
}
