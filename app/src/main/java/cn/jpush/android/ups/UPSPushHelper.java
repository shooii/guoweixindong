package cn.jpush.android.ups;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import cn.jpush.android.ad.l;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.local.JPushConstants;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class UPSPushHelper {
    public static final String ACTION_UPS = ".ups.receiver";
    public static final String KEY_ACTION = "ups.action";
    public static final String KEY_CODE = "ups.code";
    public static final String KEY_RID = "ups.rid";
    public static final String KEY_TTOKEN = "ups.ttoken";
    private static final String TAG = "UPSPushHelper";
    private static Map<Long, Object> cacheMap = new ConcurrentHashMap();
    private static AtomicInteger rid = new AtomicInteger(0);
    private static UPSPushHelper$a upsReceiver;

    public static /* synthetic */ Map access$000() {
        return cacheMap;
    }

    public static /* synthetic */ ICallbackResult access$100(Object obj) {
        return objectToCallBack(obj);
    }

    public static void callResult(Context context, String str, Bundle bundle, ICallbackResult iCallbackResult) {
        int nextRid = getNextRid();
        createMapping(context, nextRid, iCallbackResult);
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putInt(KEY_RID, nextRid);
        JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, str, bundle);
    }

    public static void createMapping(Context context, long j, ICallbackResult iCallbackResult) {
        init(context);
        if (iCallbackResult == null) {
            Logger.e(TAG, "requestParams is null");
            return;
        }
        if (cacheMap.containsKey(Long.valueOf(j))) {
            Logger.v(TAG, "rid " + j + " has exist.");
            return;
        }
        if (!(iCallbackResult instanceof Activity)) {
            cacheMap.put(Long.valueOf(j), iCallbackResult);
        } else {
            cacheMap.put(Long.valueOf(j), new WeakReference(iCallbackResult));
        }
    }

    public static int getNextRid() {
        int iIncrementAndGet = rid.incrementAndGet();
        if (iIncrementAndGet == Integer.MAX_VALUE) {
            rid.set(0);
        }
        return iIncrementAndGet;
    }

    public static String getReceiverPermission(Context context) {
        return context.getPackageName() + ".permission.JPUSH_MESSAGE";
    }

    public static void init(Context context) {
        if (upsReceiver == null) {
            upsReceiver = new UPSPushHelper$a();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(context.getPackageName() + ACTION_UPS);
            l.a(context, upsReceiver, intentFilter, getReceiverPermission(context), null);
        }
    }

    private static ICallbackResult objectToCallBack(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof WeakReference) {
            return (ICallbackResult) ((WeakReference) obj).get();
        }
        if (obj instanceof ICallbackResult) {
            return (ICallbackResult) obj;
        }
        return null;
    }

    public static ICallbackResult removeMapping(long j) {
        return objectToCallBack(cacheMap.remove(Long.valueOf(j)));
    }

    public static void upsCallBack(Context context, int i, String str, int i2, String str2) {
        try {
            Intent intent = new Intent();
            intent.setAction(context.getPackageName() + ACTION_UPS);
            intent.setPackage(context.getPackageName());
            intent.putExtra(KEY_RID, i);
            intent.putExtra(KEY_CODE, i2);
            intent.putExtra(KEY_TTOKEN, str2);
            intent.putExtra(KEY_ACTION, str);
            context.sendBroadcast(intent, getReceiverPermission(context));
        } catch (Throwable th) {
            Logger.ee(TAG, "[upsCallBack] failed:" + th.getMessage());
        }
    }
}
