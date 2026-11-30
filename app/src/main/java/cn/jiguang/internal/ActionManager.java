package cn.jiguang.internal;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.a.a;
import cn.jiguang.api.JDispatchAction;
import cn.jiguang.v.c;
import cn.jiguang.v.i;
import cn.jiguang.w.f;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ActionManager {
    private static final String SDK_TYPE = "sdk_type";
    private static final String SDK_VERSION = "version";
    private static final String TAG = "ActionManager";
    public static final /* synthetic */ int a = 0;
    private static HashMap<String, JDispatchAction> actionMap = new HashMap<>();
    private static HashMap<String, String> actionStringMap = new HashMap<>();

    public ActionManager() {
        c.a();
    }

    public static void addAction(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (actionMap.containsKey(str)) {
            f.c(TAG, "has same type action");
            return;
        }
        try {
            Object objNewInstance = Class.forName(str2).newInstance();
            if (!(objNewInstance instanceof JDispatchAction)) {
                f.i(TAG, "this action is not a JDispatchAction,please check and extends JDispatchAction");
            } else {
                actionStringMap.put(str, str2);
                actionMap.put(str, (JDispatchAction) objNewInstance);
            }
        } catch (Throwable th) {
            f.j(TAG, "#unexcepted - instance " + str2 + " class failed:" + th);
        }
    }

    public static HashMap<String, String> getActionMap() {
        return actionStringMap;
    }

    public static HashMap<String, JDispatchAction> getDispatchActionMap() {
        return actionMap;
    }

    public static ActionManager getInstance() {
        return ActionManager$a.a();
    }

    public static JDispatchAction getJDispatchAction(String str) {
        return actionMap.get(str);
    }

    public static boolean wrapSdkTypeVersionInfo(JSONObject jSONObject) {
        boolean z = false;
        if (jSONObject == null) {
            f.i(TAG, "wrapSdkTypeVersionInfo failed ,container is null");
            return false;
        }
        try {
            if (i.a(i.b())) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(SDK_VERSION, a.c);
                jSONObject2.put(SDK_TYPE, i.b());
                try {
                    jSONObject.put("core_sdk_ver", jSONObject2);
                    z = true;
                } catch (JSONException unused) {
                    return true;
                }
            }
            for (Map$Entry<String, JDispatchAction> map$Entry : actionMap.entrySet()) {
                JDispatchAction value = map$Entry.getValue();
                if (i.a(value.getSdkType())) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put(SDK_VERSION, value.getSdkVersion(map$Entry.getKey()));
                    jSONObject3.put(SDK_TYPE, value.getSdkType());
                    jSONObject.put(value.getReportVersionKey(map$Entry.getKey()), jSONObject3);
                    z = true;
                }
            }
            return z;
        } catch (JSONException unused2) {
            return z;
        }
    }

    public void handleMessage(Context context, String str, Object obj) {
        f.a(TAG, "onSended type:" + str + ",actionMap size:" + actionMap.size());
        if (TextUtils.isEmpty(str)) {
            for (Map$Entry<String, JDispatchAction> map$Entry : actionMap.entrySet()) {
                map$Entry.getValue().handleMessage(context, map$Entry.getKey(), obj);
            }
            return;
        }
        JDispatchAction jDispatchAction = actionMap.get(str);
        if (jDispatchAction != null) {
            jDispatchAction.handleMessage(context, str, obj);
        }
    }

    public Map<Integer, Bundle> loadPInfo() {
        int i;
        HashMap map = new HashMap();
        for (Map$Entry<String, JDispatchAction> map$Entry : actionMap.entrySet()) {
            Bundle pInfo = map$Entry.getValue().getPInfo(map$Entry.getKey());
            if (pInfo != null && (i = pInfo.getInt("pid", 0)) > 0) {
                map.put(Integer.valueOf(i), pInfo);
            }
        }
        return map;
    }

    public boolean wrapSdkVersionInfo(JSONObject jSONObject) {
        Object dataByCmd;
        if (jSONObject == null) {
            f.i(TAG, "wrapSdkVersionInfo failed ,container is null");
            return false;
        }
        try {
            jSONObject.put("core_sdk_ver", a.c);
            for (Map$Entry<String, JDispatchAction> map$Entry : actionMap.entrySet()) {
                JDispatchAction value = map$Entry.getValue();
                jSONObject.put(value.getReportVersionKey(map$Entry.getKey()), value.getSdkVersion(map$Entry.getKey()));
                Object dataByCmd2 = value.getDataByCmd(null, 30001);
                if (dataByCmd2 != null && (dataByCmd2 instanceof String) && (dataByCmd = value.getDataByCmd(null, 30002)) != null && (dataByCmd instanceof String)) {
                    jSONObject.put((String) dataByCmd2, (String) dataByCmd);
                }
            }
            return true;
        } catch (JSONException unused) {
            return true;
        }
    }
}
