package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Message;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.poisearch.PoiResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bj$1 implements Runnable {
    final /* synthetic */ bj a;

    public bj$1(bj bjVar) {
        this.a = bjVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u$i u_i;
        Message messageObtainMessage = bj.a(this.a).obtainMessage();
        messageObtainMessage.arg1 = 6;
        messageObtainMessage.what = 600;
        Bundle bundle = new Bundle();
        PoiResult poiResultSearchPOI = null;
        try {
            poiResultSearchPOI = this.a.searchPOI();
            bundle.putInt(MyLocationStyle.ERROR_CODE, 1000);
            u_i = new u$i();
        } catch (AMapException e) {
            bundle.putInt(MyLocationStyle.ERROR_CODE, e.getErrorCode());
            u_i = new u$i();
        } finally {
            u$i u_i2 = new u$i();
            u_i2.b = bj.b(this.a);
            u_i2.a = poiResultSearchPOI;
            messageObtainMessage.obj = u_i2;
            messageObtainMessage.setData(bundle);
            bj.a(this.a).sendMessage(messageObtainMessage);
        }
        u_i.b = bj.b(this.a);
        u_i.a = poiResultSearchPOI;
        messageObtainMessage.obj = u_i;
    }
}
