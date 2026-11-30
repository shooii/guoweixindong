package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Message;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.PoiItemV2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bk$2 implements Runnable {
    final /* synthetic */ String a;
    final /* synthetic */ bk b;

    public bk$2(bk bkVar, String str) {
        this.b = bkVar;
        this.a = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v5, types: [android.os.Handler] */
    @Override // java.lang.Runnable
    public final void run() {
        u$h u_h;
        Message messageObtainMessage = u.a().obtainMessage();
        messageObtainMessage.arg1 = 19;
        messageObtainMessage.what = 604;
        Bundle bundle = new Bundle();
        PoiItemV2 poiItemV2SearchPOIId = null;
        try {
            poiItemV2SearchPOIId = this.b.searchPOIId(this.a);
            bundle.putInt(MyLocationStyle.ERROR_CODE, 1000);
            u_h = new u$h();
        } catch (AMapException e) {
            j.a(e, "PoiSearch", "searchPOIIdAsyn");
            bundle.putInt(MyLocationStyle.ERROR_CODE, e.getErrorCode());
            u_h = new u$h();
        } finally {
            u$h u_h2 = new u$h();
            u_h2.b = bk.b(this.b);
            u_h2.a = poiItemV2SearchPOIId;
            messageObtainMessage.obj = u_h2;
            messageObtainMessage.setData(bundle);
            bk.a(this.b).sendMessage(messageObtainMessage);
        }
        u_h.b = bk.b(this.b);
        u_h.a = poiItemV2SearchPOIId;
        messageObtainMessage.obj = u_h;
    }
}
