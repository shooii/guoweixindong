package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Message;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.PoiItem;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bj$2 implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ bj b;

    public bj$2(bj bjVar, String str) {
        this.b = bjVar;
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u$g u_g;
        Message messageObtainMessage = u.a().obtainMessage();
        messageObtainMessage.arg1 = 6;
        messageObtainMessage.what = 602;
        Bundle bundle = new Bundle();
        PoiItem poiItemSearchPOIId = null;
        try {
            poiItemSearchPOIId = this.b.searchPOIId(this.a);
            bundle.putInt(MyLocationStyle.ERROR_CODE, 1000);
            u_g = new u$g();
        } catch (AMapException e) {
            j.a(e, "PoiSearch", "searchPOIIdAsyn");
            bundle.putInt(MyLocationStyle.ERROR_CODE, e.getErrorCode());
            u_g = new u$g();
        } finally {
            u$g u_g2 = new u$g();
            u_g2.b = bj.b(this.b);
            u_g2.a = poiItemSearchPOIId;
            messageObtainMessage.obj = u_g2;
            messageObtainMessage.setData(bundle);
            bj.a(this.b).sendMessage(messageObtainMessage);
        }
        u_g.b = bj.b(this.b);
        u_g.a = poiItemSearchPOIId;
        messageObtainMessage.obj = u_g;
    }
}
