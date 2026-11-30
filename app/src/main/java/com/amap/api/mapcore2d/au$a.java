package com.amap.api.mapcore2d;

import android.view.ViewGroup$LayoutParams;
import com.amap.api.maps2d.model.LatLng;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class au$a extends ViewGroup$LayoutParams {
    public int a;
    public LatLng b;
    public int c;
    public int d;
    public int e;

    public au$a(ViewGroup$LayoutParams viewGroup$LayoutParams) {
        super(viewGroup$LayoutParams);
        this.a = 1;
        this.b = null;
        this.c = 0;
        this.d = 0;
        this.e = 51;
    }

    public au$a(int i, int i2, LatLng latLng, int i3, int i4, int i5) {
        super(i, i2);
        this.a = 0;
        this.b = latLng;
        this.c = i3;
        this.d = i4;
        this.e = i5;
    }
}
