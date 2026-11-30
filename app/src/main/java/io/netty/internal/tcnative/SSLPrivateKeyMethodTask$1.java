package io.netty.internal.tcnative;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SSLPrivateKeyMethodTask$1 implements ResultCallback<byte[]> {
    final /* synthetic */ SSLPrivateKeyMethodTask this$0;
    final /* synthetic */ SSLTask$TaskCallback val$callback;

    public SSLPrivateKeyMethodTask$1(SSLPrivateKeyMethodTask sSLPrivateKeyMethodTask, SSLTask$TaskCallback sSLTask$TaskCallback) {
        this.this$0 = sSLPrivateKeyMethodTask;
        this.val$callback = sSLTask$TaskCallback;
    }

    @Override // io.netty.internal.tcnative.ResultCallback
    public void onError(long j, Throwable th) {
        SSLPrivateKeyMethodTask.access$002(this.this$0, SSLPrivateKeyMethodTask.access$100());
        this.val$callback.onResult(j, 0);
    }

    /* JADX INFO: renamed from: onSuccess, reason: avoid collision after fix types in other method */
    public void onSuccess2(long j, byte[] bArr) {
        SSLPrivateKeyMethodTask.access$002(this.this$0, bArr);
        this.val$callback.onResult(j, 1);
    }

    @Override // io.netty.internal.tcnative.ResultCallback
    public /* bridge */ /* synthetic */ void onSuccess(long j, byte[] bArr) {
        onSuccess2(j, bArr);
    }
}
