package cn.jiguang.ad;

import android.os.Bundle;
import android.os.Message;
import cn.jiguang.api.JCoreManager;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class i$1 extends cn.jiguang.ah.a {
    final /* synthetic */ i a;

    public i$1(i iVar) {
        this.a = iVar;
    }

    @Override // cn.jiguang.ah.a
    public void a(Message message) {
        long j = message.what - 100000;
        Bundle bundle = new Bundle();
        bundle.putLong("rid", j);
        g.a().a(JCoreManager.getAppContext(null), "tcp_a6", bundle);
    }
}
