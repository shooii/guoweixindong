package cn.jpush.android.thirdpush.huawei.a;

import android.content.Context;
import android.text.TextUtils;
import cn.jpush.android.helper.Logger;
import com.huawei.hms.aaid.HmsInstanceId;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$a extends b {
    Context c;
    boolean d;

    public a$a(Context context, boolean z) {
        this.c = context;
        this.a = "TokenTask";
        this.d = z;
    }

    @Override // cn.jpush.android.thirdpush.huawei.a.b
    public void a() {
        try {
            Context context = this.c;
            if (context == null) {
                Logger.d("HWPushHelper", "context is null");
                return;
            }
            String strC = a.c(context);
            Logger.ki("HWPushHelper", "get huawei appId:" + strC);
            String token = HmsInstanceId.getInstance(this.c).getToken(strC, "HCM");
            Logger.ki("HWPushHelper", "get huawei token:" + token);
            Logger.ki("HWPushHelper", "isNeedReport:" + this.d);
            a.a(this.c, "0");
            if (!this.d || TextUtils.isEmpty(token)) {
                return;
            }
            a.d(this.c, token);
        } catch (Throwable th) {
            String strA = a.a(th);
            if (!TextUtils.isEmpty(strA)) {
                a.a(this.c, strA);
            }
            Logger.kw("HWPushHelper", "get huawei token error:" + th.getMessage());
        }
    }
}
