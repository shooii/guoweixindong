package io.netty.internal.tcnative;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SSLTask$2 implements SSLTask$TaskCallback {
    final /* synthetic */ SSLTask this$0;
    final /* synthetic */ Runnable val$completeCallback;

    public SSLTask$2(SSLTask sSLTask, Runnable runnable) {
        this.this$0 = sSLTask;
        this.val$completeCallback = runnable;
    }

    @Override // io.netty.internal.tcnative.SSLTask$TaskCallback
    public void onResult(long j, int i) {
        SSLTask.access$002(this.this$0, i);
        SSLTask.access$102(this.this$0, true);
        this.val$completeCallback.run();
    }
}
