package com.amap.api.maps2d.model;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PoiPara {
    private LatLng a;
    private String b;

    public LatLng getCenter() {
        return this.a;
    }

    public String getKeywords() {
        return this.b;
    }

    public void setCenter(LatLng latLng) {
        this.a = latLng;
    }

    public void setKeywords(String str) {
        this.b = str;
    }
}
