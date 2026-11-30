package io.netty.internal.tcnative;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
abstract class SSLPrivateKeyMethodTask extends SSLTask implements AsyncTask {
    private static final byte[] EMPTY = new byte[0];
    private final AsyncSSLPrivateKeyMethod method;
    private byte[] resultBytes;

    public SSLPrivateKeyMethodTask(long j, AsyncSSLPrivateKeyMethod asyncSSLPrivateKeyMethod) {
        super(j);
        this.method = asyncSSLPrivateKeyMethod;
    }

    public static /* synthetic */ byte[] access$002(SSLPrivateKeyMethodTask sSLPrivateKeyMethodTask, byte[] bArr) {
        sSLPrivateKeyMethodTask.resultBytes = bArr;
        return bArr;
    }

    public static /* synthetic */ byte[] access$100() {
        return EMPTY;
    }

    @Override // io.netty.internal.tcnative.AsyncTask
    public final void runAsync(Runnable runnable) {
        run(runnable);
    }

    public abstract void runTask(long j, AsyncSSLPrivateKeyMethod asyncSSLPrivateKeyMethod, ResultCallback<byte[]> resultCallback);

    @Override // io.netty.internal.tcnative.SSLTask
    public final void runTask(long j, SSLTask$TaskCallback sSLTask$TaskCallback) {
        runTask(j, this.method, new SSLPrivateKeyMethodTask$1(this, sSLTask$TaskCallback));
    }
}
