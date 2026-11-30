package cn.jpush.android.o;

import android.content.Context;
import cn.jpush.android.ad.h;
import cn.jpush.android.d.d;
import cn.jpush.android.helper.Logger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$a extends h {
    Context a;
    d b;

    public a$a(Context context, d dVar) {
        this.a = context;
        this.b = dVar;
    }

    @Override // cn.jpush.android.ad.h
    public void a() {
        cn.jpush.android.q.a aVarA;
        Context context;
        d dVar;
        String str;
        try {
            if (a.h(this.a, this.b)) {
                aVarA = cn.jpush.android.q.a.a();
                context = this.a;
                dVar = this.b;
                str = "cn.jpush.android.intent.NOTIFY_INAPP_MESSAGE_ARRIVED";
            } else {
                cn.jpush.android.q.a.a().a(this.a, false);
                aVarA = cn.jpush.android.q.a.a();
                context = this.a;
                dVar = this.b;
                str = "handle_message_failed";
            }
            aVarA.b(context, dVar, str);
        } catch (Throwable th) {
            Logger.ww("InAppManager", "notify inapp handle failed, " + th.getMessage());
        }
    }
}
