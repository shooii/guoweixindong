package cn.jiguang.commons.E;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import cn.jiguang.commons.C.a$g;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g$a extends BroadcastReceiver {
    final /* synthetic */ g a;

    public g$a(g gVar) {
        this.a = gVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        cn.jiguang.commons.C.a.c().a(new g$a$a(this, intent, action), a$g.APP_COLLECTION);
    }
}
