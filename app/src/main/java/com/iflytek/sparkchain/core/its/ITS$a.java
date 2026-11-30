package com.iflytek.sparkchain.core.its;

import com.iflytek.sparkchain.utils.log.LogUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ITS$a implements Runnable {
    final /* synthetic */ int a;
    final /* synthetic */ ITS b;

    public ITS$a(ITS its, int i) {
        this.b = its;
        this.a = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        LogUtil.v("ITS", "rtasrDestroy:index:" + this.a);
        ITS.access$000(this.b, this.a);
    }
}
