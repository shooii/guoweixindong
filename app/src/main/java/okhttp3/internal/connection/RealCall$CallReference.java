package okhttp3.internal.connection;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class RealCall$CallReference extends WeakReference<RealCall> {
    private final Object callStackTrace;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealCall$CallReference(RealCall realCall, Object obj) {
        super(realCall);
        realCall.getClass();
        this.callStackTrace = obj;
    }

    public final Object getCallStackTrace() {
        return this.callStackTrace;
    }
}
