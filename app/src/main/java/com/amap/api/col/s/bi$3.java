package com.amap.api.col.s;

import android.os.Message;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.nearby.NearbySearch$NearbyQuery;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bi$3 implements Runnable {
    final /* synthetic */ NearbySearch$NearbyQuery a;
    final /* synthetic */ bi b;

    public bi$3(bi biVar, NearbySearch$NearbyQuery nearbySearch$NearbyQuery) {
        this.b = biVar;
        this.a = nearbySearch$NearbyQuery;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Message messageObtainMessage = bi.a(this.b).obtainMessage();
        messageObtainMessage.arg1 = 9;
        u$f u_f = new u$f();
        u_f.a = bi.b(this.b);
        messageObtainMessage.obj = u_f;
        try {
            u_f.b = this.b.searchNearbyInfo(this.a);
            messageObtainMessage.what = 1000;
        } catch (AMapException e) {
            messageObtainMessage.what = e.getErrorCode();
            j.a(e, "NearbySearch", "searchNearbyInfoAsyn");
        } finally {
            if (bi.a(this.b) != null) {
                bi.a(this.b).sendMessage(messageObtainMessage);
            }
        }
    }
}
