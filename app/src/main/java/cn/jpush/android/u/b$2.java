package cn.jpush.android.u;

import android.graphics.Point;
import android.view.View;
import cn.jpush.android.ad.p;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.s.c$a;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b$2 implements c$a {
    final /* synthetic */ View a;
    final /* synthetic */ b b;

    public b$2(b bVar, View view) {
        this.b = bVar;
        this.a = view;
    }

    @Override // cn.jpush.android.s.c$a
    public void a() {
        try {
            Logger.d("BaseInAppWrapper", "dismiss timer reach, dismiss notify inapp message");
            cn.jpush.android.r.a.a(this.a, new Point(0, -p.a(this.b.d, 94)), (long) this.b.c.g(), new b$2$1(this));
        } catch (Throwable th) {
            Logger.w("BaseInAppWrapper", "in-app slide to dismiss error." + th.getMessage());
        }
    }
}
