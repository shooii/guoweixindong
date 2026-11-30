package defpackage;

import com.amap.api.location.AMapLocationClientOption$AMapLocationMode;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public /* synthetic */ class dq5$a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[AMapLocationClientOption$AMapLocationMode.values().length];
        a = iArr;
        try {
            iArr[AMapLocationClientOption$AMapLocationMode.Battery_Saving.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[AMapLocationClientOption$AMapLocationMode.Device_Sensors.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[AMapLocationClientOption$AMapLocationMode.Hight_Accuracy.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
