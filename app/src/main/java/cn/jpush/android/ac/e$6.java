package cn.jpush.android.ac;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.ad.h;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.helper.Logger;
import java.util.Map;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$6 extends h {
    final /* synthetic */ String a;
    final /* synthetic */ Bundle b;
    final /* synthetic */ Context c;
    final /* synthetic */ e d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e$6(e eVar, String str, String str2, Bundle bundle, Context context) {
        super(str);
        this.d = eVar;
        this.a = str2;
        this.b = bundle;
        this.c = context;
    }

    @Override // cn.jpush.android.ad.h
    public void a() {
        Map mapB;
        String str;
        try {
            if (TextUtils.isEmpty(this.a)) {
                return;
            }
            if (this.a.equals(JThirdPlatFormInterface.ACTION_NOTIFICATION_ARRIVED)) {
                e$b e_bA = e.a(this.d, this.b);
                if (e_bA != null) {
                    d.a(this.c, e_bA.c, e_bA.a, e_bA.b, e_bA.d, 1);
                    return;
                }
                return;
            }
            if (this.a.equals(JThirdPlatFormInterface.ACTION_NOTIFICATION_CLCKED)) {
                e$b e_bA2 = e.a(this.d, this.b);
                if (e_bA2 != null) {
                    d.a(this.c, e_bA2.c, e_bA2.a, e_bA2.b, e_bA2.d, 0);
                    return;
                }
                return;
            }
            if (this.a.equals(JThirdPlatFormInterface.ACTION_NOTIFICATION_CUSTOM_BUTTON_CLCKED)) {
                e$b e_bA3 = e.a(this.d, this.b);
                if (e_bA3 != null) {
                    d.b(this.c, e_bA3.c, e_bA3.a, e_bA3.b, e_bA3.d, 3);
                    return;
                }
                return;
            }
            if (this.a.equals(JThirdPlatFormInterface.ACTION_NOTIFICATION_UN_SHOW)) {
                e$b e_bA4 = e.a(this.d, this.b);
                if (e_bA4 != null) {
                    d.a(this.c, e_bA4.c, e_bA4.a, e_bA4.b, e_bA4.d, 2);
                    return;
                }
                return;
            }
            if (this.a.equals(JThirdPlatFormInterface.ACTION_NOTIFICATION_SHOW)) {
                return;
            }
            if (this.a.equals(JThirdPlatFormInterface.ACTION_RREGISTER_TTOKEN)) {
                if (e.a(this.d)) {
                    Bundle bundle = this.b;
                    if (bundle != null) {
                        this.d.a(this.c, this.b.getByte(JThirdPlatFormInterface.KEY_PLATFORM, (byte) -1).byteValue(), bundle.getString(JThirdPlatFormInterface.KEY_TTOKEN));
                        return;
                    }
                    return;
                }
                Logger.d("ThirdPushManager", "is not init cache action:" + this.a + ",bundle:" + this.b);
                mapB = e.b();
                str = this.a;
            } else {
                if (!this.a.equals(JThirdPlatFormInterface.ACTION_SEND_EXCEPTION)) {
                    return;
                }
                if (e.a(this.d)) {
                    Bundle bundle2 = this.b;
                    if (bundle2 != null) {
                        e.a(this.d, this.c, bundle2);
                        return;
                    }
                    return;
                }
                Logger.d("ThirdPushManager", "is not init cache action:" + this.a + ",bundle:" + this.b);
                mapB = e.b();
                str = this.a;
            }
            mapB.put(str, this.b);
        } catch (Throwable th) {
            Logger.ww("ThirdPushManager", "doAction failed internal:" + th.getMessage());
        }
    }
}
