package cn.jiguang.commons.o;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.commons.L.ad;
import cn.jpush.android.api.JThirdPlatFormInterface;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class a {
    public static String a(Context context, Uri uri) {
        try {
            String strD = ad.d("Oi3ZFT8+schQHSyFZbsdUg==");
            if (TextUtils.isEmpty(strD)) {
                return "";
            }
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uri);
            Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(strD, null, null);
            contentProviderClientAcquireUnstableContentProviderClient.close();
            if (bundleCall.getInt(JThirdPlatFormInterface.KEY_CODE, -1) != 0) {
                return bundleCall.getString("message");
            }
            String string = bundleCall.getString("id");
            cn.jiguang.commons.w.a.a("NubiaIdManager", "succeed:" + string);
            return string;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.f("NubiaIdManager", "get ids-o err:" + e.getMessage());
            return null;
        }
    }
}
