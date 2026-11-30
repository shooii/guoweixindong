package com.tencent.liteav.base.networkbinder;

import android.net.ConnectivityManager;
import android.net.ConnectivityManager$NetworkCallback;
import android.net.LinkProperties;
import android.net.Network;
import com.tencent.liteav.base.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class NetworkBinder$2 extends ConnectivityManager$NetworkCallback {
    final /* synthetic */ ConnectivityManager a;
    final /* synthetic */ NetworkBinder b;

    public NetworkBinder$2(NetworkBinder networkBinder, ConnectivityManager connectivityManager) {
        this.b = networkBinder;
        this.a = connectivityManager;
    }

    @Override // android.net.ConnectivityManager$NetworkCallback
    public final void onAvailable(Network network) {
        super.onAvailable(network);
        if (network == null) {
            Log.e("NetworkBinder", "[BindSocket]:onAvailable, network is null", new Object[0]);
            return;
        }
        LinkProperties linkProperties = this.a.getLinkProperties(network);
        synchronized (NetworkBinder.access$000(this.b)) {
            try {
                if (NetworkBinder.access$100(this.b)) {
                    NetworkBinder.access$102(this.b, false);
                    NetworkBinder.access$502(this.b, true);
                    if (linkProperties != null && NetworkBinder.access$200(this.b)) {
                        String interfaceName = linkProperties.getInterfaceName();
                        NetworkBinder.access$400(NetworkBinder.access$300(this.b), interfaceName, true);
                        Log.i("NetworkBinder", "[BindSocket]:start network succ, network name=".concat(String.valueOf(interfaceName)), new Object[0]);
                    }
                    NetworkBinder.access$700(this.b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.net.ConnectivityManager$NetworkCallback
    public final void onLost(Network network) {
        super.onLost(network);
        synchronized (NetworkBinder.access$000(this.b)) {
            try {
                if (NetworkBinder.access$500(this.b) && !NetworkBinder.access$100(this.b)) {
                    NetworkBinder.access$502(this.b, false);
                    if (NetworkBinder.access$200(this.b)) {
                        NetworkBinder.access$400(NetworkBinder.access$300(this.b), "", false);
                        Log.i("NetworkBinder", "[BindSocket]:network onLost", new Object[0]);
                    }
                    NetworkBinder.access$600(this.b);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
