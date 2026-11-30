package defpackage;

import android.content.Context;
import java.net.Proxy;
import java.net.Proxy$Type;
import java.net.ProxySelector;
import java.net.URI;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class dr5 {
    public static Proxy a(Context context) {
        try {
            return b(context, new URI("http://restsdk.amap.com"));
        } catch (Throwable th) {
            ak5.l(th, "pu", "gp");
            return null;
        }
    }

    public static Proxy b(Context context, URI uri) {
        Proxy proxy;
        if (c(context)) {
            try {
                List<Proxy> listSelect = ProxySelector.getDefault().select(uri);
                if (listSelect == null || listSelect.isEmpty() || (proxy = listSelect.get(0)) == null || proxy.type() == Proxy$Type.DIRECT) {
                    return null;
                }
                return proxy;
            } catch (Throwable th) {
                ak5.l(th, "pu", "gpsc");
            }
        }
        return null;
    }

    public static boolean c(Context context) {
        return wq5.K(context) == 0;
    }
}
