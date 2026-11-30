package com.amap.api.col.s;

import android.os.Bundle;
import android.os.Message;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.district.DistrictResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class bf$1 implements Runnable {
    final /* synthetic */ bf a;

    public bf$1(bf bfVar) {
        this.a = bfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Message messageObtainMessage = u.a().obtainMessage();
        DistrictResult districtResult = new DistrictResult();
        districtResult.setQuery(bf.a(this.a));
        try {
            districtResult = this.a.searchDistrict();
            if (districtResult != null) {
                districtResult.setAMapException(new AMapException());
            }
        } catch (AMapException e) {
            districtResult.setAMapException(e);
        } catch (Throwable th) {
            j.a(th, "DistrictSearch", "searchDistrictAnsyThrowable");
        } finally {
            messageObtainMessage.arg1 = 4;
            messageObtainMessage.obj = bf.b(this.a);
            Bundle bundle = new Bundle();
            bundle.putParcelable("result", districtResult);
            messageObtainMessage.setData(bundle);
            if (bf.c(this.a) != null) {
                bf.c(this.a).sendMessage(messageObtainMessage);
            }
        }
    }
}
