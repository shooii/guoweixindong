package okhttp3.internal.platform.android;

import javax.net.ssl.SSLSocket;
import okhttp3.internal.platform.ConscryptPlatform;
import org.conscrypt.Conscrypt;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ConscryptSocketAdapter$Companion$factory$1 implements DeferredSocketAdapter$Factory {
    @Override // okhttp3.internal.platform.android.DeferredSocketAdapter$Factory
    public SocketAdapter create(SSLSocket sSLSocket) {
        sSLSocket.getClass();
        return new ConscryptSocketAdapter();
    }

    @Override // okhttp3.internal.platform.android.DeferredSocketAdapter$Factory
    public boolean matchesSocket(SSLSocket sSLSocket) {
        sSLSocket.getClass();
        return ConscryptPlatform.Companion.isSupported() && Conscrypt.isConscrypt(sSLSocket);
    }
}
