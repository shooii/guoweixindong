package io.netty.channel.unix;

import java.net.ConnectException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class Errors$NativeConnectException extends ConnectException {
    private static final long serialVersionUID = -5532328671712318161L;
    private final int expectedErr;

    public Errors$NativeConnectException(String str, int i) {
        super(str + "(..) failed: " + Errors.access$000()[-i]);
        this.expectedErr = i;
    }

    public int expectedErr() {
        return this.expectedErr;
    }
}
