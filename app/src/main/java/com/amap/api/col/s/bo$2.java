package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Message;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.share.ShareSearch$ShareBusRouteQuery;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bo$2 implements Runnable {
    final /* synthetic */ ShareSearch$ShareBusRouteQuery a;
    final /* synthetic */ bo b;

    public bo$2(bo boVar, ShareSearch$ShareBusRouteQuery shareSearch$ShareBusRouteQuery) {
        this.b = boVar;
        this.a = shareSearch$ShareBusRouteQuery;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (bo.a(this.b) == null) {
            return;
        }
        Message messageObtainMessage = u.a().obtainMessage();
        messageObtainMessage.arg1 = 11;
        messageObtainMessage.what = AMapException.CODE_AMAP_ENGINE_RETURN_TIMEOUT;
        messageObtainMessage.obj = bo.a(this.b);
        try {
            try {
                String strSearchBusRouteShareUrl = this.b.searchBusRouteShareUrl(this.a);
                Bundle bundle = new Bundle();
                bundle.putString("shareurlkey", strSearchBusRouteShareUrl);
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
