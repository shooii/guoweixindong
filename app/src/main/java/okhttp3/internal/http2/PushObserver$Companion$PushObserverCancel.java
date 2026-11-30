package okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;
import okio.BufferedSource;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class PushObserver$Companion$PushObserverCancel implements PushObserver {
    @Override // okhttp3.internal.http2.PushObserver
    public boolean onData(int i, BufferedSource bufferedSource, int i2, boolean z) throws IOException {
        bufferedSource.getClass();
        bufferedSource.skip(i2);
        return true;
    }

    @Override // okhttp3.internal.http2.PushObserver
    public boolean onHeaders(int i, List<Header> list, boolean z) {
        list.getClass();
        return true;
    }

    @Override // okhttp3.internal.http2.PushObserver
    public boolean onRequest(int i, List<Header> list) {
        list.getClass();
        return true;
    }

    @Override // okhttp3.internal.http2.PushObserver
    public void onReset(int i, ErrorCode errorCode) {
        errorCode.getClass();
    }
}
