package okhttp3;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface Dns {
    public static final Dns$Companion Companion = Dns$Companion.$$INSTANCE;
    public static final Dns SYSTEM = new Dns$Companion$DnsSystem();

    List<InetAddress> lookup(String str) throws UnknownHostException;
}
