package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Message;
import com.amap.api.maps2d.model.MyLocationStyle;
import com.amap.api.services.core.AMapException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bp$1 implements Runnable {
    final /* synthetic */ bp a;

    public bp$1(bp bpVar) {
        this.a = bpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Message messageObtainMessage = u.a().obtainMessage();
        messageObtainMessage.arg1 = 13;
        Bundle bundle = new Bundle();
        if (bp.a(this.a) == null) {
            try {
                throw new AMapException("无效的参数 - IllegalArgumentException");
            } catch (AMapException e) {
                j.a(e, "WeatherSearch", "searchWeatherAsyn");
                return;
            }
        }
        int type = bp.a(this.a).getType();
        bp bpVar = this.a;
        if (type == 1) {
            try {
                bp.a(bpVar, bp.b(bpVar));
                bundle.putInt(MyLocationStyle.ERROR_CODE, 1000);
                return;
            } catch (AMapException e2) {
                bundle.putInt(MyLocationStyle.ERROR_CODE, e2.getErrorCode());
                j.a(e2, "WeatherSearch", "searchWeatherAsyn");
                return;
            } catch (Throwable th) {
                j.a(th, "WeatherSearch", "searchWeatherAnsyThrowable");
                return;
            } finally {
                u$n u_n = new u$n();
                messageObtainMessage.what = 1301;
                u_n.b = bp.c(this.a);
                u_n.a = bp.d(this.a);
                messageObtainMessage.obj = u_n;
                messageObtainMessage.setData(bundle);
                bp.e(this.a).sendMessage(messageObtainMessage);
            }
        }
        if (bp.a(bpVar).getType() == 2) {
            try {
                bp bpVar2 = this.a;
                bp.a(bpVar2, bp.f(bpVar2));
                bundle.putInt(MyLocationStyle.ERROR_CODE, 1000);
            } catch (AMapException e3) {
                bundle.putInt(MyLocationStyle.ERROR_CODE, e3.getErrorCode());
                j.a(e3, "WeatherSearch", "searchWeatherAsyn");
            } catch (Throwable th2) {
                j.a(th2, "WeatherSearch", "searchWeatherAnsyThrowable");
            } finally {
                u$m u_m = new u$m();
                messageObtainMessage.what = 1302;
                u_m.b = bp.c(this.a);
                u_m.a = bp.g(this.a);
                messageObtainMessage.obj = u_m;
                messageObtainMessage.setData(bundle);
                bp.e(this.a).sendMessage(messageObtainMessage);
            }
        }
    }
}
