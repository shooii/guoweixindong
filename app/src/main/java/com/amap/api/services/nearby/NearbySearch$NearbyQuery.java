package com.amap.api.services.nearby;

import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class NearbySearch$NearbyQuery {
    private LatLonPoint a;
    private NearbySearchFunctionType b = NearbySearchFunctionType.DISTANCE_SEARCH;
    private int c = 1000;
    private int d = AMapException.CODE_AMAP_CLIENT_ERRORCODE_MISSSING;
    private int e = 1;

    public LatLonPoint getCenterPoint() {
        return this.a;
    }

    public int getCoordType() {
        return this.e;
    }

    public int getRadius() {
        return this.c;
    }

    public int getTimeRange() {
        return this.d;
    }

    public int getType() {
        int i = NearbySearch$1.a[this.b.ordinal()];
        return (i == 1 || i != 2) ? 0 : 1;
    }

    public void setCenterPoint(LatLonPoint latLonPoint) {
        this.a = latLonPoint;
    }

    public void setCoordType(int i) {
        if (i == 0 || i == 1) {
            this.e = i;
        } else {
            this.e = 1;
        }
    }

    public void setRadius(int i) {
        if (i > 10000) {
            i = 10000;
        }
        this.c = i;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0003 A[PHI: r0
  0x0003: PHI (r0v2 int) = (r0v0 int), (r0v1 int) binds: [B:3:0x0001, B:6:0x0008] A[DONT_GENERATE, DONT_INLINE]] */
    public void setTimeRange(int i) {
        int i2 = 5;
        if (i < 5) {
            i = i2;
        } else {
            i2 = 86400;
            if (i > 86400) {
                i = i2;
            }
        }
        this.d = i;
    }

    public void setType(NearbySearchFunctionType nearbySearchFunctionType) {
        this.b = nearbySearchFunctionType;
    }
}
