package cn.jpush.android.q;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import cn.jpush.android.ad.b;
import cn.jpush.android.d.d;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import com.amap.api.services.core.AMapException;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a$a extends Handler {
    public a$a(Looper looper) {
        super(looper);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0032  */
    @Override // android.os.Handler
    public void handleMessage(Message message) {
        d dVarB;
        String str;
        super.handleMessage(message);
        try {
            Logger.d("InAppConnect", "send message to handle, what: " + message.what);
            Bundle data = message.getData();
            if (data != null) {
                String string = data.getString("n_content");
                if (TextUtils.isEmpty(string)) {
                    dVarB = null;
                } else {
                    dVarB = d.b(string);
                }
            } else {
                dVarB = null;
            }
            Context context = JPushConstants.mApplicationContext;
            switch (message.what) {
                case 1001:
                    cn.jpush.android.o.a.a().a(context, dVarB);
                    break;
                case 1002:
                    cn.jpush.android.o.a.a().b(context, dVarB);
                    break;
                case 1003:
                    cn.jpush.android.o.a.a().a(context);
                    break;
                case 1004:
                    cn.jpush.android.o.a.a().c(context, dVarB);
                    break;
                case AMapException.CODE_AMAP_ACCESS_TOO_FREQUENT /* 1005 */:
                    cn.jpush.android.o.a.a().g(context, dVarB);
                    break;
                case AMapException.CODE_AMAP_INVALID_USER_IP /* 1006 */:
                    if (!b.j(context)) {
                        str = " inapp message do not show in background,do nothing";
                    } else if (!cn.jpush.android.o.a.a().c()) {
                        Logger.d("InAppConnect", "no message is showing,start to handle cache message");
                        a.a().a(context, (Bundle) null, "handle_cache_message");
                    } else {
                        str = "inapp message is showing,do nothing ";
                    }
                    Logger.d("InAppConnect", str);
                    break;
                case AMapException.CODE_AMAP_INVALID_USER_DOMAIN /* 1007 */:
                    cn.jpush.android.o.a.a().e(context, dVarB);
                    break;
            }
        } catch (Throwable th) {
            Logger.w("InAppConnect", "handleMessage failed, " + th.getMessage());
        }
    }
}
