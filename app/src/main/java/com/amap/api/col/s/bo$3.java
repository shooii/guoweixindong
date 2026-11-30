package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Message;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.share.ShareSearch$ShareWalkRouteQuery;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bo$3 implements Runnable {
    final /* synthetic */ ShareSearch$ShareWalkRouteQuery a;
    final /* synthetic */ bo b;

    public bo$3(bo boVar, ShareSearch$ShareWalkRouteQuery shareSearch$ShareWalkRouteQuery) {
        this.b = boVar;
        this.a = shareSearch$ShareWalkRouteQuery;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (bo.a(this.b) == null) {
            return;
        }
        Message messageObtainMessage = u.a().obtainMessage();
        messageObtainMessage.arg1 = 11;
        messageObtainMessage.what = 1105;
        messageObtainMessage.obj = bo.a(this.b);
        try {
            try {
                String strSearchWalkRouteShareUrl = this.b.searchWalkRouteShareUrl(this.a);
                Bundle bundle = new Bundle();
                bundle.putString("shareurlkey", strSearchWalkRouteShareUrl);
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
