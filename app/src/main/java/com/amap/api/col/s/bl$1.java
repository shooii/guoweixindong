package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Message;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.routepoisearch.RoutePOISearchResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bl$1 implements Runnable {
    final /* synthetic */ bl a;

    public bl$1(bl blVar) {
        this.a = blVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u$l u_l;
        Message messageObtainMessage = bl.a(this.a).obtainMessage();
        messageObtainMessage.arg1 = 14;
        Bundle bundle = new Bundle();
        RoutePOISearchResult routePOISearchResultSearchRoutePOI = null;
        try {
            routePOISearchResultSearchRoutePOI = this.a.searchRoutePOI();
            bundle.putInt(MyLocationStyle.ERROR_CODE, 1000);
            u_l = new u$l();
        } catch (AMapException e) {
            bundle.putInt(MyLocationStyle.ERROR_CODE, e.getErrorCode());
            u_l = new u$l();
        } finally {
            u$l u_l2 = new u$l();
            u_l2.b = bl.b(this.a);
            u_l2.a = routePOISearchResultSearchRoutePOI;
            messageObtainMessage.obj = u_l2;
            messageObtainMessage.setData(bundle);
            bl.a(this.a).sendMessage(messageObtainMessage);
        }
        u_l.b = bl.b(this.a);
        u_l.a = routePOISearchResultSearchRoutePOI;
        messageObtainMessage.obj = u_l;
    }
}
