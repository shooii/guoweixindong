package defpackage;

import com.alibaba.fastjson.JSONObject;
import net.bitdynamic.bitdynamicapp.view.DeviceListActivity$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class e01 implements Runnable {
    public final /* synthetic */ DeviceListActivity$a a;
    public final /* synthetic */ JSONObject b;
    public final /* synthetic */ int c;

    public /* synthetic */ e01(DeviceListActivity$a deviceListActivity$a, JSONObject jSONObject, int i) {
        this.a = deviceListActivity$a;
        this.b = jSONObject;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DeviceListActivity$a.c(this.a, this.b, this.c);
    }
}
