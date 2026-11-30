package cn.jiguang.c;

import android.content.Context;
import android.content.Intent;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.w.f;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$b extends cn.jiguang.au.b {
    final /* synthetic */ b a;
    private Context b;
    private Intent c;
    private String d;

    public b$b(b bVar, Context context, Intent intent, String str) {
        this.a = bVar;
        this.b = context;
        this.d = str;
        this.c = intent;
        this.h = "JCoreHelper#PushReceiverAction";
    }

    @Override // cn.jiguang.au.b
    public void a() {
        try {
            ActionManager.getInstance().handleMessage(this.b, this.d, this.c);
            b.a(this.a, this.b, this.c);
        } catch (Throwable th) {
            f.l("JCoreHelper", "[PushReceiverAction failed:]" + th.getMessage());
        }
    }
}
