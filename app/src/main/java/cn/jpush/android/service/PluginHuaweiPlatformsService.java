package cn.jpush.android.service;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.thirdpush.huawei.a.a;
import com.huawei.hms.push.HmsMessageService;
import com.huawei.hms.push.RemoteMessage;
import com.huawei.hms.push.RemoteMessage$Notification;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class PluginHuaweiPlatformsService extends HmsMessageService {
    private static final String TAG = "PluginHuaweiPlatformsService";
    private static WeakReference<Context> gContext;

    public void onDeletedMessages() {
        super.onDeletedMessages();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v4, types: [android.content.Context] */
    public void onMessageReceived(RemoteMessage remoteMessage) {
        super.onMessageReceived(remoteMessage);
        try {
            Logger.dd(TAG, "onMessageReceived:" + remoteMessage);
            if (remoteMessage == null) {
                Logger.dd(TAG, "remoteMessage was null");
                return;
            }
            WeakReference<Context> weakReference = gContext;
            ?? r5 = this;
            if (weakReference != null) {
                this = this;
                if (weakReference.get() != null) {
                    r5 = gContext.get();
                }
            }
            if (remoteMessage.getDataOfMap() != null) {
                Map dataOfMap = remoteMessage.getDataOfMap();
                if (dataOfMap == null || dataOfMap.isEmpty()) {
                    Logger.d(TAG, "data is null");
                }
                Bundle bundle = new Bundle();
                for (Map$Entry map$Entry : dataOfMap.entrySet()) {
                    bundle.putString((String) map$Entry.getKey(), (String) map$Entry.getValue());
                }
                bundle.putByte(JThirdPlatFormInterface.KEY_PLATFORM, (byte) 2);
                JThirdPlatFormInterface.sendActionByJCore(r5, bundle, JThirdPlatFormInterface.ACTION_PLUGIN_PALTFORM_ON_MESSAGING);
            }
            RemoteMessage$Notification notification = remoteMessage.getNotification();
            if (notification == null) {
                Logger.dd(TAG, "remoteMessage notification was null");
            } else if (TextUtils.isEmpty(notification.getIntentUri())) {
                Logger.dd(TAG, "notification intentUri is empty");
            } else {
                a.a((Context) r5, notification, JThirdPlatFormInterface.ACTION_NOTIFICATION_UN_SHOW);
            }
        } catch (Throwable th) {
            Logger.w(TAG, "[onMessageReceived] error." + th.getMessage());
        }
    }

    public void onMessageSent(String str) {
        super.onMessageSent(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    public void onNewToken(String str) {
        super.onNewToken(str);
        Logger.ii(TAG, "onNewToken:" + str);
        WeakReference<Context> weakReference = gContext;
        ?? r2 = this;
        if (weakReference != null) {
            this = this;
            if (weakReference.get() != null) {
                r2 = gContext.get();
            }
        }
        a.d(r2, str);
    }

    public void onSendError(String str, Exception exc) {
        super.onSendError(str, exc);
    }

    public void setContext(Context context) {
        if (gContext == null) {
            gContext = new WeakReference<>(context);
        }
    }
}
