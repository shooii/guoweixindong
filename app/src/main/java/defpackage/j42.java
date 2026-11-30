package defpackage;

import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLProtocolException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class j42 {
    public static String a(IOException iOException) {
        if (iOException == null) {
            return "Unknown error";
        }
        if (iOException instanceof UnknownHostException) {
            return "DNS error";
        }
        if (iOException instanceof ConnectException) {
            return "Connection failed";
        }
        if (iOException instanceof SocketTimeoutException) {
            return "Socket timeout";
        }
        if (iOException instanceof SSLHandshakeException) {
            return "SSL handshake error";
        }
        if (iOException instanceof SSLProtocolException) {
            return "SSL protocol error";
        }
        return iOException instanceof SocketException ? "Connection reset" : "Unknown error, ".concat(iOException.getClass().getSimpleName());
    }
}
