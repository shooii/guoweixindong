package defpackage;

import com.amap.api.location.AMapLocationClientOption$GeoLanguage;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public /* synthetic */ class so5$a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[AMapLocationClientOption$GeoLanguage.values().length];
        a = iArr;
        try {
            iArr[AMapLocationClientOption$GeoLanguage.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            a[AMapLocationClientOption$GeoLanguage.ZH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            a[AMapLocationClientOption$GeoLanguage.EN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
