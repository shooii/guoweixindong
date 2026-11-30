package com.tencent.bugly.proguard;

import com.tencent.bugly.crashreport.biz.UserInfoBean;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class r$1 implements ah {
    final /* synthetic */ List a;
    final /* synthetic */ r b;

    public r$1(r rVar, List list) {
        this.b = rVar;
        this.a = list;
    }

    @Override // com.tencent.bugly.proguard.ah
    public final void a(boolean z, String str) {
        if (z) {
            al.c("[UserInfo] Successfully uploaded user info.", new Object[0]);
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (UserInfoBean userInfoBean : this.a) {
                userInfoBean.f = jCurrentTimeMillis;
                r.a(this.b, userInfoBean, true);
            }
        }
    }
}
