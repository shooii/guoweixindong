package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Message;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.PoiItem;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bo$1 implements Runnable {
    final /* synthetic */ PoiItem a;
    final /* synthetic */ bo b;

    public bo$1(bo boVar, PoiItem poiItem) {
        this.b = boVar;
        this.a = poiItem;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (bo.a(this.b) == null) {
            return;
        }
        Message messageObtainMessage = u.a().obtainMessage();
        messageObtainMessage.arg1 = 11;
        messageObtainMessage.what = AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR;
        messageObtainMessage.obj = bo.a(this.b);
        try {
            try {
                String strSearchPoiShareUrl = this.b.searchPoiShareUrl(this.a);
                Bundle bundle = new Bundle();
                bundle.putString("shareurlkey", strSearchPoiShareUrl);
                messageObtainMessage.setData(bundle);
                messageObtainMessage.arg2 = 1000;
            } catch (AMapException e) {
                messageObtainMessage.arg2 = e.getErrorCode();
            }
        } finally {
            u.a().sendMessage(messageObtainMessage);
        }
    }
}
