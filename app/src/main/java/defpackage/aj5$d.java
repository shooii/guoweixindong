package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.amap.api.fence.GeoFence;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class aj5$d extends Handler {
    public final /* synthetic */ aj5 a;

    public aj5$d(aj5 aj5Var) {
        this.a = aj5Var;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            Bundle data = message.getData();
            try {
                switch (message.what) {
                    case 1000:
                        this.a.Z(data);
                        break;
                    case 1001:
                        this.a.G((GeoFence) data.getParcelable("geoFence"));
                        break;
                    case 1002:
                        this.a.L(data.getInt(GeoFence.BUNDLE_KEY_LOCERRORCODE));
                        break;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aj5$d(aj5 aj5Var, Looper looper) {
        super(looper);
        this.a = aj5Var;
    }
}
