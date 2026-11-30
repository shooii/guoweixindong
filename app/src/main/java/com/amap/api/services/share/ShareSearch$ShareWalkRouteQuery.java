package com.amap.api.services.share;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ShareSearch$ShareWalkRouteQuery {
    private ShareSearch$ShareFromAndTo a;
    private int b;

    public ShareSearch$ShareWalkRouteQuery(ShareSearch$ShareFromAndTo shareSearch$ShareFromAndTo, int i) {
        this.a = shareSearch$ShareFromAndTo;
        this.b = i;
    }

    public ShareSearch$ShareFromAndTo getShareFromAndTo() {
        return this.a;
    }

    public int getWalkMode() {
        return this.b;
    }
}
