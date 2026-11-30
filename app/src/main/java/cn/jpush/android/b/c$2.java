package cn.jpush.android.b;

import cn.jiguang.api.ReportCallBack;
import cn.jpush.android.helper.Logger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c$2 implements ReportCallBack {
    final /* synthetic */ c a;

    public c$2(c cVar) {
        this.a = cVar;
    }

    @Override // cn.jiguang.api.ReportCallBack
    public void onFinish(int i) {
        Logger.d("GeofenceAction", "report with callback:" + i);
    }
}
