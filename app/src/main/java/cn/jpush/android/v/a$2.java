package cn.jpush.android.v;

import cn.jpush.android.helper.Logger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$2 implements Runnable {
    final /* synthetic */ long a;
    final /* synthetic */ a b;

    public a$2(a aVar, long j) {
        this.b = aVar;
        this.a = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            b bVarA = b.a(a.a(this.b));
            c cVarA = bVarA.a(this.a, 0);
            if (cVarA != null) {
                if (cVarA.c() == 1) {
                    Logger.d("JPushLocalNotificationCenter", "remove ");
                    bVarA.b(cVarA.a(), 0, 1, 0, cVarA.d(), cVarA.f(), cVarA.e());
                    return;
                }
                if (cVarA.b() > 1) {
                    Logger.d("JPushLocalNotificationCenter", "repeat add");
                    bVarA.b(cVarA.a(), cVarA.b() - 1, 0, 0, cVarA.d(), cVarA.f(), cVarA.e());
                    return;
                }
                if (cVarA.b() != 1) {
                    Logger.d("JPushLocalNotificationCenter", "already triggered");
                    return;
                }
                Logger.d("JPushLocalNotificationCenter", "send broadcast");
                if (cVarA.f() > System.currentTimeMillis()) {
                    Logger.d("JPushLocalNotificationCenter", "repeat add");
                    return;
                }
                a aVar = this.b;
                aVar.a(a.a(aVar), cVarA.d());
                bVarA.b(cVarA.a(), 0, 0, 0, cVarA.d(), cVarA.f(), cVarA.e());
            }
        } catch (Exception e) {
            Logger.e("JPushLocalNotificationCenter", "exception:" + e.getMessage());
        }
    }
}
