package defpackage;

import io.netty.handler.codec.http.HttpResponse;
import io.netty.handler.codec.http.websocketx.WebSocketClientHandshakeException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class sf5 {
    public static /* synthetic */ void a(Object obj, HttpResponse httpResponse) {
        throw new WebSocketClientHandshakeException("Invalid handshake response connection: " + obj, httpResponse);
    }
}
