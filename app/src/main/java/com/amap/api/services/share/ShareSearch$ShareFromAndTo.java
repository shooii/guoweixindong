package com.amap.api.services.share;

import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ShareSearch$ShareFromAndTo {
    private LatLonPoint a;
    private LatLonPoint b;
    private String c = "起点";
    private String d = "终点";

    public ShareSearch$ShareFromAndTo(LatLonPoint latLonPoint, LatLonPoint latLonPoint2) {
        this.a = latLonPoint;
        this.b = latLonPoint2;
    }

    public LatLonPoint getFrom() {
        return this.a;
    }

    public String getFromName() {
        return this.c;
    }

    public LatLonPoint getTo() {
        return this.b;
    }

    public String getToName() {
        return this.d;
    }

    public void setFromName(String str) {
        this.c = str;
    }

    public void setToName(String str) {
        this.d = str;
    }
}
