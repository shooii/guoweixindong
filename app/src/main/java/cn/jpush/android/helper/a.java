package cn.jpush.android.helper;

import android.content.Context;
import cn.jpush.android.local.ActionHelper$CallBack;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a {
    private static final Map<String, ActionHelper$CallBack> a = new ConcurrentHashMap();
    private static final Map<String, Object> b = new ConcurrentHashMap();

    public static void a(Context context, String str) {
        Logger.d("AddCallBackHelper", "addCallBack context: " + context + ", clazz: " + str);
        Map<String, ActionHelper$CallBack> map = a;
        if (map.containsKey(str)) {
            return;
        }
        try {
            Class<?> cls = Class.forName(str);
            if (ActionHelper$CallBack.class.isAssignableFrom(cls)) {
                try {
                    ActionHelper$CallBack actionHelper$CallBack = (ActionHelper$CallBack) cls.newInstance();
                    map.put(str, actionHelper$CallBack);
                    Logger.d("AddCallBackHelper", "addCallBack success: " + actionHelper$CallBack);
                    actionHelper$CallBack.onData(context, ActionHelper$CallBack.TYPE_ADD_CALLBACK_SUCCESS, b);
                } catch (Throwable th) {
                    Logger.d("AddCallBackHelper", "addCallBack error: " + th.getMessage());
                }
            }
        } catch (Throwable th2) {
            Logger.d("AddCallBackHelper", "addCallBack error2: " + th2.getMessage());
        }
    }

    public static void b(Context context, String str) {
        Logger.d("AddCallBackHelper", "onRegister context: " + context + ", registrationId: " + str);
        try {
            a(context, ActionHelper$CallBack.TYPE_REGISTER, str);
        } catch (Throwable th) {
            Logger.d("AddCallBackHelper", "onRegister error: " + th.getMessage());
        }
    }

    public static /* synthetic */ Map b() {
        return a;
    }

    public static /* synthetic */ Map a() {
        return b;
    }

    private static void a(Context context, String str, Object obj) {
        Logger.d("AddCallBackHelper", "onData context: " + context + ", type: " + str + ", object: " + obj);
        JCoreHelper.futureExecutor(context, new a$1("add_call_back", str, obj, context));
    }

    public static void a(Context context, boolean z) {
        Logger.d("AddCallBackHelper", "onConnected context: " + context + ", isConnected: " + z);
        try {
            a(context, ActionHelper$CallBack.TYPE_TCP_CONNECTED, Boolean.valueOf(z));
        } catch (Throwable th) {
            Logger.d("AddCallBackHelper", "onConnected error: " + th.getMessage());
        }
    }
}
