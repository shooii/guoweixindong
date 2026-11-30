package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Message;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.poisearch.PoiResultV2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bk$1 implements Runnable {
    final /* synthetic */ bk a;

    public bk$1(bk bkVar) {
        this.a = bkVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v5, types: [android.os.Handler] */
    @Override // java.lang.Runnable
    public final void run() {
        u$j u_j;
        Message messageObtainMessage = bk.a(this.a).obtainMessage();
        messageObtainMessage.arg1 = 19;
        messageObtainMessage.what = 603;
        Bundle bundle = new Bundle();
        PoiResultV2 poiResultV2SearchPOI = null;
        try {
            poiResultV2SearchPOI = this.a.searchPOI();
            bundle.putInt(MyLocationStyle.ERROR_CODE, 1000);
            u_j = new u$j();
        } catch (AMapException e) {
            bundle.putInt(MyLocationStyle.ERROR_CODE, e.getErrorCode());
            u_j = new u$j();
        } finally {
            u$j u_j2 = new u$j();
            u_j2.b = bk.b(this.a);
            u_j2.a = poiResultV2SearchPOI;
            messageObtainMessage.obj = u_j2;
            messageObtainMessage.setData(bundle);
            bk.a(this.a).sendMessage(messageObtainMessage);
        }
        u_j.b = bk.b(this.a);
        u_j.a = poiResultV2SearchPOI;
        messageObtainMessage.obj = u_j;
    }
}
