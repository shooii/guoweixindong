package cn.jiguang.aj;

import cn.jiguang.api.ReportCallBack;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h$3$1 implements ReportCallBack {
    final /* synthetic */ h$3 a;

    public h$3$1(h$3 h_3) {
        this.a = h_3;
    }

    @Override // cn.jiguang.api.ReportCallBack
    public void onFinish(int i) {
        if (i == 0) {
            cn.jiguang.av.i.d(this.a.c);
        }
    }
}
