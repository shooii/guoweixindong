package defpackage;

import android.os.Bundle;
import com.amap.api.fence.GeoFence;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.AMapLocationListener;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class aj5$a implements AMapLocationListener {
    public final /* synthetic */ aj5 a;

    public aj5$a(aj5 aj5Var) {
        this.a = aj5Var;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0060 A[Catch: all -> 0x009c, TryCatch #0 {all -> 0x009c, blocks: (B:2:0x0000, B:5:0x0008, B:8:0x0010, B:10:0x001d, B:12:0x0027, B:17:0x0060, B:19:0x0069, B:21:0x0074, B:22:0x0086, B:24:0x0090, B:13:0x0037), top: B:27:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0069 A[Catch: all -> 0x009c, TryCatch #0 {all -> 0x009c, blocks: (B:2:0x0000, B:5:0x0008, B:8:0x0010, B:10:0x001d, B:12:0x0027, B:17:0x0060, B:19:0x0069, B:21:0x0074, B:22:0x0086, B:24:0x0090, B:13:0x0037), top: B:27:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0074 A[Catch: all -> 0x009c, TryCatch #0 {all -> 0x009c, blocks: (B:2:0x0000, B:5:0x0008, B:8:0x0010, B:10:0x001d, B:12:0x0027, B:17:0x0060, B:19:0x0069, B:21:0x0074, B:22:0x0086, B:24:0x0090, B:13:0x0037), top: B:27:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0090 A[Catch: all -> 0x009c, TRY_LEAVE, TryCatch #0 {all -> 0x009c, blocks: (B:2:0x0000, B:5:0x0008, B:8:0x0010, B:10:0x001d, B:12:0x0027, B:17:0x0060, B:19:0x0069, B:21:0x0074, B:22:0x0086, B:24:0x0090, B:13:0x0037), top: B:27:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    @Override // com.amap.api.location.AMapLocationListener
    public final void onLocationChanged(AMapLocation aMapLocation) {
        int errorCode;
        boolean z;
        Bundle bundle;
        int i;
        try {
            if (!this.a.z && this.a.p) {
                this.a.t = aMapLocation;
                if (aMapLocation != null) {
                    errorCode = aMapLocation.getErrorCode();
                    if (aMapLocation.getErrorCode() == 0) {
                        this.a.u = gq5.B();
                        this.a.j(5, null, 0L);
                        z = true;
                    } else {
                        aj5.p("定位失败", aMapLocation.getErrorCode(), aMapLocation.getErrorInfo(), "locationDetail:" + aMapLocation.getLocationDetail());
                    }
                    if (z) {
                        aj5 aj5Var = this.a;
                        aj5Var.w = 0;
                        aj5Var.j(6, null, 0L);
                        return;
                    }
                    bundle = new Bundle();
                    if (!this.a.n) {
                        this.a.D(7);
                        bundle.putLong("interval", 2000L);
                        this.a.j(8, bundle, 2000L);
                    }
                    aj5 aj5Var2 = this.a;
                    i = aj5Var2.w + 1;
                    aj5Var2.w = i;
                    if (i >= 3) {
                        bundle.putInt(GeoFence.BUNDLE_KEY_LOCERRORCODE, errorCode);
                        this.a.i(1002, bundle);
                    }
                }
                errorCode = 8;
                z = false;
                if (z) {
                    aj5 aj5Var3 = this.a;
                    aj5Var3.w = 0;
                    aj5Var3.j(6, null, 0L);
                    return;
                }
                bundle = new Bundle();
                if (!this.a.n) {
                    this.a.D(7);
                    bundle.putLong("interval", 2000L);
                    this.a.j(8, bundle, 2000L);
                }
                aj5 aj5Var4 = this.a;
                i = aj5Var4.w + 1;
                aj5Var4.w = i;
                if (i >= 3) {
                    bundle.putInt(GeoFence.BUNDLE_KEY_LOCERRORCODE, errorCode);
                    this.a.i(1002, bundle);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
