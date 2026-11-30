package cn.jiguang.commons.H;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import cn.jiguang.commons.C.a$g;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h$a extends BroadcastReceiver {
    final /* synthetic */ h a;

    public h$a(h hVar) {
        this.a = hVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        cn.jiguang.commons.C.a.c().a(new h$a$a(this, action), a$g.LIGHT_TASK);
    }
}
