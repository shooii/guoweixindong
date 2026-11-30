package com.amap.api.location;

import android.content.Context;
import android.text.TextUtils;
import defpackage.aq5;
import defpackage.dq5;
import defpackage.gq5;
import defpackage.xp5;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class CoordinateConverter {
    private static int b = 0;
    private static int c = 1;
    private static int d = 2;
    private static int e = 4;
    private static int f = 8;
    private static int g = 16;
    private static int h = 32;
    private static int i = 64;
    private Context j;
    private CoordinateConverter$CoordType k = null;
    private DPoint l = null;
    DPoint a = null;

    public CoordinateConverter(Context context) {
        this.j = context;
    }

    public static float calculateLineDistance(DPoint dPoint, DPoint dPoint2) {
        try {
            return gq5.d(dPoint, dPoint2);
        } catch (Throwable unused) {
            return 0.0f;
        }
    }

    public static boolean isAMapDataAvailable(double d2, double d3) {
        return xp5.i(d2, d3);
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00e0  */
    /* JADX WARN: Failed to find 'out' block for switch in B:16:0x0050. Please report as an issue. */
    public synchronized DPoint convert() throws Exception {
        int i2;
        int i3;
        DPoint dPointD;
        try {
            if (this.k == null) {
                throw new IllegalArgumentException("转换坐标类型不能为空");
            }
            DPoint dPoint = this.l;
            if (dPoint == null) {
                throw new IllegalArgumentException("转换坐标源不能为空");
            }
            if (dPoint.getLongitude() > 180.0d || this.l.getLongitude() < -180.0d) {
                throw new IllegalArgumentException("请传入合理经度");
            }
            if (this.l.getLatitude() > 90.0d || this.l.getLatitude() < -90.0d) {
                throw new IllegalArgumentException("请传入合理纬度");
            }
            boolean z = true;
            String str = null;
            switch (CoordinateConverter$1.a[this.k.ordinal()]) {
                case 1:
                    this.a = aq5.e(this.l);
                    i2 = b;
                    i3 = c;
                    if ((i2 & i3) != 0) {
                        z = false;
                    } else {
                        str = "baidu";
                        b = i2 | i3;
                    }
                    break;
                case 2:
                    this.a = aq5.h(this.j, this.l);
                    i2 = b;
                    i3 = d;
                    if ((i2 & i3) != 0) {
                        z = false;
                    } else {
                        str = "mapbar";
                        b = i2 | i3;
                    }
                    break;
                case 3:
                    int i4 = b;
                    int i5 = e;
                    if ((i4 & i5) == 0) {
                        str = "mapabc";
                        b = i4 | i5;
                    } else {
                        z = false;
                    }
                    dPointD = this.l;
                    this.a = dPointD;
                    break;
                case 4:
                    int i6 = b;
                    int i7 = f;
                    if ((i6 & i7) == 0) {
                        str = "sosomap";
                        b = i6 | i7;
                    } else {
                        z = false;
                    }
                    dPointD = this.l;
                    this.a = dPointD;
                    break;
                case 5:
                    int i8 = b;
                    int i9 = g;
                    if ((i8 & i9) == 0) {
                        str = "aliyun";
                        b = i8 | i9;
                    } else {
                        z = false;
                    }
                    dPointD = this.l;
                    this.a = dPointD;
                    break;
                case 6:
                    int i10 = b;
                    int i11 = h;
                    if ((i10 & i11) == 0) {
                        str = "google";
                        b = i10 | i11;
                    } else {
                        z = false;
                    }
                    dPointD = this.l;
                    this.a = dPointD;
                    break;
                case 7:
                    int i12 = b;
                    int i13 = i;
                    if ((i12 & i13) == 0) {
                        str = "gps";
                        b = i12 | i13;
                    } else {
                        z = false;
                    }
                    dPointD = aq5.d(this.j, this.l);
                    this.a = dPointD;
                    break;
                default:
                    z = false;
                    break;
            }
            if (z) {
                JSONObject jSONObject = new JSONObject();
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("amap_loc_coordinate", str);
                }
                dq5.n(this.j, "O021", jSONObject);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a;
    }

    public synchronized CoordinateConverter coord(DPoint dPoint) throws Exception {
        try {
            if (dPoint == null) {
                throw new IllegalArgumentException("传入经纬度对象为空");
            }
            if (dPoint.getLongitude() > 180.0d || dPoint.getLongitude() < -180.0d) {
                throw new IllegalArgumentException("请传入合理经度");
            }
            if (dPoint.getLatitude() > 90.0d || dPoint.getLatitude() < -90.0d) {
                throw new IllegalArgumentException("请传入合理纬度");
            }
            this.l = dPoint;
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public synchronized CoordinateConverter from(CoordinateConverter$CoordType coordinateConverter$CoordType) {
        this.k = coordinateConverter$CoordType;
        return this;
    }
}
