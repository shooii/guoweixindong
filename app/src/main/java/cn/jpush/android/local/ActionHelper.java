package cn.jpush.android.local;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import cn.jiguang.api.JCoreManager;
import cn.jiguang.internal.JConstants;
import cn.jpush.android.api.CallBackParams;
import cn.jpush.android.api.CustomMessage;
import cn.jpush.android.api.NotificationMessage;
import cn.jpush.android.api.TagAliasCallback;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.service.JPushMessageReceiver;
import cn.jpush.android.y.a;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ActionHelper {
    private static final String TAG = "ActionHelper";
    private static volatile ActionHelper actionHelper;
    private static final Object locker = new Object();
    private JPushAction jPushAction;
    private a loadedResource;
    int sequence = 10;

    private ActionHelper() {
    }

    public static /* synthetic */ void access$000(ActionHelper actionHelper2, Context context) {
        actionHelper2.initLoad(context);
    }

    public static /* synthetic */ JPushAction access$100(ActionHelper actionHelper2) {
        return actionHelper2.jPushAction;
    }

    public static ActionHelper getInstance() {
        if (actionHelper == null) {
            synchronized (locker) {
                try {
                    if (actionHelper == null) {
                        actionHelper = new ActionHelper();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return actionHelper;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0073 A[Catch: all -> 0x0082, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0005, B:18:0x006f, B:20:0x0073, B:17:0x005a, B:8:0x000b, B:10:0x000f, B:12:0x0015, B:14:0x0043), top: B:28:0x0005, inners: #1 }] */
    private synchronized void initLoad(Context context) {
        if (this.jPushAction != null) {
            return;
        }
        try {
            if (!JPushConstants.SUPPORT_DY || JConstants.SDK_VERSION_INT < 220) {
                if (this.jPushAction == null) {
                    Logger.d(TAG, "load from local");
                    this.jPushAction = new cn.jpush.android.l.a();
                }
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.loadedResource = a.a(context);
            Logger.d(TAG, "load use time:" + (System.currentTimeMillis() - jCurrentTimeMillis) + ",lr:" + this.loadedResource);
            a aVar = this.loadedResource;
            if (aVar != null) {
                Class clsB = aVar.b("cn.p.jpush.JPushActionImpl");
                Logger.d(TAG, "load from cloud");
                this.jPushAction = (JPushAction) clsB.newInstance();
            }
            if (this.jPushAction == null) {
                Logger.d(TAG, "load from local");
                this.jPushAction = new cn.jpush.android.l.a();
            }
            return;
        } catch (Throwable th) {
            Logger.ww(TAG, "try l p failed:" + th.getMessage());
        }
        throw th;
    }

    public void addCallBack(Context context, Class<? extends ActionHelper$CallBack> cls) {
        JCoreHelper.majorExecutor(context, TAG, new ActionHelper$a(this, context, "add_callback", cls.getName()));
    }

    public Object beforLogin(Context context, String str, int i, String str2) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            return jPushAction.beforLogin(context, str, i, str2);
        }
        return null;
    }

    public void doAction(Context context, String str, Object obj) {
        Logger.dd(TAG, "doAction:" + str);
        JCoreHelper.majorExecutor(context, TAG, new ActionHelper$a(this, context, str, obj));
    }

    public void doSingleAction(Context context, String str, Object obj) {
        Logger.dd(TAG, "doSingleAction: " + str);
        JCoreHelper.futureExecutor(context, TAG, new ActionHelper$a(this, context, str, obj));
    }

    public Class getClassInPlugin(String str) {
        try {
            a aVar = this.loadedResource;
            if (aVar == null) {
                return null;
            }
            Class clsB = aVar.b(str);
            Logger.d(TAG, "load class from p");
            if (clsB != null) {
                return clsB;
            }
            return null;
        } catch (Throwable th) {
            Logger.w(TAG, "[getClassInPlugin] error:" + th);
            return null;
        }
    }

    public Object getDataByCmd(Context context, int i) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            return jPushAction.getDataByCmd(context, i);
        }
        return null;
    }

    public ProxyActivityAction getPopWinActivity(Context context) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            return jPushAction.getPopWinActivity(context);
        }
        return null;
    }

    public ProxyActivityAction getPushActivity(Context context) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            return jPushAction.getPushActivity(context);
        }
        return null;
    }

    public int getResourceID(Context context, String str, String str2, String str3) {
        int identifier;
        StringBuilder sb;
        a aVar = this.loadedResource;
        if (aVar != null) {
            identifier = aVar.a(str2, str);
            sb = new StringBuilder("[getResourceID] try load:");
        } else {
            identifier = context.getResources().getIdentifier(str, str2, str3);
            sb = new StringBuilder("[getResourceID]:");
        }
        sb.append(identifier);
        Logger.d(TAG, sb.toString());
        return identifier;
    }

    public String getSdkVersion(String str) {
        JPushAction jPushAction = this.jPushAction;
        return jPushAction != null ? jPushAction.getSdkVersion(str) : JPushConstants.SDK_VERSION_NAME;
    }

    public void handleNotificationIntent(Context context, Intent intent) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            jPushAction.handleNotificationIntent(context, intent);
        }
    }

    public boolean isSupportedCMD(String str, int i) {
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            return jPushAction.isSupportedCMD(str, i);
        }
        return i == 3 || i == 29 || i == 28 || i == 27 || i == 10 || i == 26 || i == 25 || i == 34 || i == 36 || i == 37;
    }

    public void onActivityLifeCallback(Activity activity, String str) {
        JPushAction jPushAction;
        if (activity == null || (jPushAction = this.jPushAction) == null) {
            return;
        }
        jPushAction.onActivityLifeCallback(activity, str);
    }

    public void onEvent(Thread thread, Throwable th) {
        JCoreManager.onEvent(null, JPushConstants.SDK_TYPE, 93, null, null, thread, th);
    }

    public void onInAppMessageClick(Context context, NotificationMessage notificationMessage) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            jPushAction.onInAppMessageClick(context, notificationMessage);
        }
    }

    public void onInAppMessageShow(Context context, NotificationMessage notificationMessage) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            jPushAction.onInAppMessageShow(context, notificationMessage);
        }
    }

    public void onJPushMessageReceive(Context context, JPushMessageReceiver jPushMessageReceiver, Intent intent) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            jPushAction.onJPushMessageReceive(context, jPushMessageReceiver, intent);
        }
    }

    public void onMessage(Context context, CustomMessage customMessage) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            jPushAction.onMessage(context, customMessage);
        }
    }

    public void onMultiAction(Context context, Intent intent) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            jPushAction.onMultiAction(context, intent);
        }
    }

    public void onNotifyMessageArrived(Context context, NotificationMessage notificationMessage) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            jPushAction.onNotifyMessageArrived(context, notificationMessage);
        }
    }

    public void onNotifyMessageOpened(Context context, NotificationMessage notificationMessage) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            jPushAction.onNotifyMessageOpened(context, notificationMessage);
        }
    }

    public void onTagAliasResponse(Context context, long j, int i, Intent intent) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            jPushAction.onTagAliasResponse(context, j, i, intent);
        }
    }

    public void setAliasAndTagsWithCallBack(Context context, String str, Set<String> set, TagAliasCallback tagAliasCallback, int i, int i2) {
        JCoreHelper.majorExecutor(context, TAG, new ActionHelper$b(this, context, str, set, 0, new CallBackParams(str, set, tagAliasCallback, System.currentTimeMillis(), i, i2)));
    }

    public void setAliasWithCallBack(Context context, int i, String str, int i2, int i3) {
        JCoreHelper.majorExecutor(context, TAG, new ActionHelper$b(this, context, str, null, i, new CallBackParams(i, str, System.currentTimeMillis(), i2, i3)));
    }

    public void setPropertyWithCallBack(Context context, int i, Map<String, Object> map, int i2, int i3) {
        JCoreHelper.majorExecutor(context, TAG, new ActionHelper$b(this, context, null, null, i, new CallBackParams(i, map, System.currentTimeMillis(), i2, i3)));
    }

    public void setPushStatusWithCallBack(Context context, int i, int i2) {
        int i3 = this.sequence + 1;
        this.sequence = i3;
        JCoreHelper.majorExecutor(context, TAG, new ActionHelper$b(this, context, null, null, this.sequence, new CallBackParams(i3, System.currentTimeMillis(), i, i2)));
    }

    public void setTagsWithCallBack(Context context, int i, Set<String> set, int i2, int i3) {
        JCoreHelper.majorExecutor(context, TAG, new ActionHelper$b(this, context, null, set, i, new CallBackParams(i, set, System.currentTimeMillis(), i2, i3)));
    }

    public void onJPushMessageReceive(Context context, String str, String str2, Bundle bundle) {
        initLoad(context);
        JPushAction jPushAction = this.jPushAction;
        if (jPushAction != null) {
            jPushAction.onJPushMessageReceive(context, str, str2, bundle);
        }
    }
}
