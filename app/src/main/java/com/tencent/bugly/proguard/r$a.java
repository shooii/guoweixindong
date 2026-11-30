package com.tencent.bugly.proguard;

import com.tencent.bugly.crashreport.biz.UserInfoBean;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class r$a implements Runnable {
    final /* synthetic */ r a;
    private boolean b;
    private UserInfoBean c;

    public r$a(r rVar, UserInfoBean userInfoBean, boolean z) {
        this.a = rVar;
        this.c = userInfoBean;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (r.a(this.a)) {
            try {
                UserInfoBean userInfoBean = this.c;
                if (userInfoBean != null) {
                    r.a(userInfoBean);
                    al.c("[UserInfo] Record user info.", new Object[0]);
                    r.a(this.a, this.c, false);
                }
                if (this.b) {
                    this.a.b();
                }
            } catch (Throwable th) {
                if (al.a(th)) {
                    return;
                }
                th.printStackTrace();
            }
        }
    }
}
