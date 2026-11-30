package okhttp3.internal.platform.android;

import defpackage.ap4;
import javax.net.ssl.SSLSocket;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class AndroidSocketAdapter$Companion$factory$1 implements DeferredSocketAdapter$Factory {
    final /* synthetic */ String $packageName;

    public AndroidSocketAdapter$Companion$factory$1(String str) {
        this.$packageName = str;
    }

    @Override // okhttp3.internal.platform.android.DeferredSocketAdapter$Factory
    public SocketAdapter create(SSLSocket sSLSocket) {
        sSLSocket.getClass();
        return AndroidSocketAdapter$Companion.access$build(AndroidSocketAdapter.Companion, sSLSocket.getClass());
    }

    @Override // okhttp3.internal.platform.android.DeferredSocketAdapter$Factory
    public boolean matchesSocket(SSLSocket sSLSocket) {
        sSLSocket.getClass();
        return ap4.B(sSLSocket.getClass().getName(), this.$packageName + '.', false, 2, null);
    }
}
