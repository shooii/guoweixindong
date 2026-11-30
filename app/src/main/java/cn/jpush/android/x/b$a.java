package cn.jpush.android.x;

import android.content.Context;
import cn.jpush.android.helper.Logger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$a extends cn.jpush.android.ad.h {
    private Context a;
    private cn.jpush.android.d.d b;

    public b$a(Context context, cn.jpush.android.d.d dVar) {
        this.a = context;
        this.b = dVar;
        this.e = "NotificationHelper#NotifyAction";
    }

    @Override // cn.jpush.android.ad.h
    public void a() {
        try {
            long jB = cn.jpush.android.ad.c.b(this.b.av);
            long jB2 = cn.jpush.android.ad.c.b(this.b.aw);
            if (jB > 0 && jB == jB2) {
                Logger.ww("NotificationHelper", "the beginTime == endTime,not deal this notification");
                cn.jpush.android.helper.d.a(this.b.d, 1714L, this.a);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jB2 > 0) {
                if (jB2 < jB) {
                    Logger.e("NotificationHelper", "illegal argument, endTime earlier than beginTime");
                    cn.jpush.android.helper.d.a(this.b.d, 1715L, this.a);
                    return;
                } else if (jB2 < jCurrentTimeMillis) {
                    Logger.w("NotificationHelper", this.b.d + " already end");
                    cn.jpush.android.helper.d.a(this.b.d, 1034L, this.a);
                    return;
                }
            }
            if (jB >= jCurrentTimeMillis) {
                e.a().a(this.a, new e$a(jB, this.b, false));
                cn.jpush.android.helper.d.a(this.b.d, 1035L, this.a);
            } else {
                a(this.a, this.b);
                if (jB2 > 0) {
                    e.a().a(this.a, new e$a(jB2, b.a(this.b)));
                }
            }
        } catch (Throwable th) {
            Logger.w("NotificationHelper", "run NotifyAction failed:" + th.getMessage());
            cn.jpush.android.helper.d.a(this.b.d, 1717L, this.a);
        }
    }

    public static void a(Context context, cn.jpush.android.d.d dVar) {
        b.d(context, dVar);
        int i = dVar.ad;
        if (i != 0 && i != 4) {
            b.e(context, dVar);
        } else {
            cn.jpush.android.helper.d.a(dVar.d, 995L, context);
            b.b(context, dVar);
        }
    }
}
