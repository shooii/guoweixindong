package cn.jiguang.ad;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.api.JDispatchAction;
import cn.jiguang.internal.ActionManager;
import cn.jiguang.internal.JConstants;
import cn.jiguang.l.a$a;
import cn.jpush.android.api.JPushInterface;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map$Entry;
import org.json.JSONArray;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    public static HashMap<String, JDispatchAction> a;

    private b() {
        a = ActionManager.getDispatchActionMap();
        cn.jiguang.w.f.c("DispatchActionManager", "actiom map :" + a);
        cn.jiguang.w.f.c("DispatchActionManager", "actiom map size :" + a.size());
        a(JConstants.SDK_TYPE, cn.jiguang.c.a.class.getCanonicalName());
    }

    private void b(Context context, int i, int i2, String str) {
        Intent intent;
        try {
            if (i == 0 && i2 == 0) {
                intent = new Intent(JPushInterface.ACTION_REGISTRATION_ID);
                intent.putExtra(JPushInterface.EXTRA_REGISTRATION_ID, str);
            } else if (i == -1 || i == 1) {
                Intent intent2 = new Intent(JPushInterface.ACTION_CONNECTION_CHANGE);
                if (i == -1) {
                    intent2.putExtra(JPushInterface.EXTRA_CONNECTION_CHANGE, false);
                } else {
                    intent2.putExtra(JPushInterface.EXTRA_CONNECTION_CHANGE, true);
                }
                intent = intent2;
            } else {
                intent = null;
            }
            if (intent != null) {
                String packageName = context.getPackageName();
                intent.addCategory(packageName);
                intent.setPackage(packageName);
                cn.jiguang.av.a.a(context, intent);
            }
        } catch (Throwable th) {
            cn.jiguang.w.f.i("DispatchActionManager", "sendToOldPushUser failed:" + th.getMessage());
        }
    }

    public void a(Context context, cn.jiguang.af.c cVar, ByteBuffer byteBuffer) {
        if (cVar == null) {
            cn.jiguang.w.f.i("DispatchActionManager", "Action - dispatchMessage unexcepted - head was null");
            return;
        }
        d dVarA = i.a().a(cVar.e);
        if (dVarA == null) {
            for (Map$Entry<String, JDispatchAction> map$Entry : a.entrySet()) {
                JDispatchAction value = map$Entry.getValue();
                if (value != null && value.isSupportedCMD(map$Entry.getKey(), cVar.c)) {
                    value.dispatchMessage(context, map$Entry.getKey(), cVar.c, cVar.b, cVar.e, -1L, byteBuffer);
                }
            }
            return;
        }
        cn.jiguang.w.f.c("DispatchActionManager", "dispacth msg with reuqest :" + dVarA);
        JDispatchAction jDispatchAction = a.get(dVarA.c);
        if (jDispatchAction != null) {
            jDispatchAction.dispatchMessage(context, dVarA.c, cVar.c, cVar.b, cVar.e, dVarA.b, byteBuffer);
        }
        Bundle bundle = new Bundle();
        bundle.putLong("rid", cVar.e);
        g.a().a(context, "tcp_a7", bundle);
    }

    public String c(Context context) {
        for (Map$Entry<String, JDispatchAction> map$Entry : a.entrySet()) {
            JDispatchAction value = map$Entry.getValue();
            if (value != null) {
                Object objBeforLogin = value.beforLogin(context, map$Entry.getKey(), 28, "platformregid");
                if (objBeforLogin instanceof String) {
                    return (String) objBeforLogin;
                }
            }
        }
        return "";
    }

    public Map<Integer, Bundle> d() {
        int i;
        HashMap map = new HashMap();
        for (Map$Entry<String, JDispatchAction> map$Entry : a.entrySet()) {
            Bundle pInfo = map$Entry.getValue().getPInfo(map$Entry.getKey());
            if (pInfo != null && (i = pInfo.getInt("pid", 0)) > 0) {
                map.put(Integer.valueOf(i), pInfo);
            }
        }
        return map;
    }

    public String e() {
        String sdkVersion;
        StringBuilder sb = new StringBuilder();
        short s = 3;
        for (Map$Entry<String, JDispatchAction> map$Entry : a.entrySet()) {
            short regPriority = map$Entry.getValue().getRegPriority(map$Entry.getKey());
            if (s < regPriority) {
                s = regPriority;
            }
        }
        cn.jiguang.w.f.c("DispatchActionManager", "max reg priority: " + ((int) s));
        for (int i = 0; i <= s; i++) {
            if (i == 3) {
                sdkVersion = cn.jiguang.a.a.c;
            } else {
                for (Map$Entry<String, JDispatchAction> map$Entry2 : a.entrySet()) {
                    JDispatchAction value = map$Entry2.getValue();
                    if (value.getRegPriority(map$Entry2.getKey()) == i) {
                        sdkVersion = value.getSdkVersion(map$Entry2.getKey());
                    }
                }
            }
            sb.append(sdkVersion);
            sb.append("|");
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public String f() {
        StringBuilder sb = new StringBuilder();
        sb.append(b(cn.jiguang.a.a.c));
        sb.append("|");
        short sMax = 0;
        for (Map$Entry<String, JDispatchAction> map$Entry : a.entrySet()) {
            sMax = (short) Math.max((int) sMax, (int) map$Entry.getValue().getLogPriority(map$Entry.getKey()));
        }
        cn.jiguang.w.f.c("DispatchActionManager", "max login priority: " + ((int) sMax));
        for (int i = 1; i <= sMax; i++) {
            for (Map$Entry<String, JDispatchAction> map$Entry2 : a.entrySet()) {
                JDispatchAction value = map$Entry2.getValue();
                if (value.getLogPriority(map$Entry2.getKey()) == i) {
                    sb.append(b(value.getSdkVersion(map$Entry2.getKey())));
                    sb.append("|");
                    break;
                }
            }
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }

    public short c() {
        short loginFlag;
        short s = 0;
        for (Map$Entry<String, JDispatchAction> map$Entry : a.entrySet()) {
            JDispatchAction value = map$Entry.getValue();
            if (value != null && (loginFlag = value.getLoginFlag(map$Entry.getKey())) != 0) {
                s = (short) (s | loginFlag);
            }
        }
        return s;
    }

    public /* synthetic */ b(b$1 b_1) {
        this();
    }

    private static int b(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        String[] strArrSplit = str.split("\\.");
        return (Integer.parseInt(strArrSplit[0]) << 16) + (Integer.parseInt(strArrSplit[1]) << 8) + Integer.parseInt(strArrSplit[2]);
    }

    public String b(int i) {
        for (Map$Entry<String, JDispatchAction> map$Entry : a.entrySet()) {
            JDispatchAction value = map$Entry.getValue();
            if (value != null && value.getRegPriority(map$Entry.getKey()) == i) {
                return value.getSdkVersion(map$Entry.getKey());
            }
        }
        return "";
    }

    public String b(String str, String str2) {
        String str3;
        JDispatchAction jDispatchAction = a.get(str);
        if (jDispatchAction != null) {
            String sdkVersion = jDispatchAction.getSdkVersion(str);
            if (!TextUtils.isEmpty(sdkVersion)) {
                return sdkVersion;
            }
            str3 = str + " sdk action sdkversion:" + sdkVersion;
        } else {
            str3 = str + " sdk action is null";
        }
        cn.jiguang.w.f.a("DispatchActionManager", str3);
        return str2;
    }

    public short b() {
        short regFlag;
        short s = 0;
        for (Map$Entry<String, JDispatchAction> map$Entry : a.entrySet()) {
            JDispatchAction value = map$Entry.getValue();
            if (value != null && (regFlag = value.getRegFlag(map$Entry.getKey())) != 0) {
                s = (short) (s | regFlag);
            }
        }
        return s;
    }

    public byte b(Context context) {
        for (Map$Entry<String, JDispatchAction> map$Entry : a.entrySet()) {
            JDispatchAction value = map$Entry.getValue();
            if (value != null) {
                Object objBeforLogin = value.beforLogin(context, map$Entry.getKey(), 28, "platformtype");
                if (objBeforLogin instanceof Byte) {
                    return ((Byte) objBeforLogin).byteValue();
                }
            }
        }
        return (byte) 0;
    }

    public Object a(Context context, String str, int i) {
        String str2;
        if (JConstants.SDK_VERSION_INT <= 284) {
            return null;
        }
        JDispatchAction jDispatchAction = a.get(str);
        if (jDispatchAction != null) {
            Object dataByCmd = jDispatchAction.getDataByCmd(context, i);
            if (dataByCmd != null) {
                return dataByCmd;
            }
            str2 = str + " sdk action data:" + dataByCmd + ", actionType: " + i;
        } else {
            str2 = str + " sdk action is null";
        }
        cn.jiguang.w.f.a("DispatchActionManager", str2);
        return null;
    }

    public JSONArray a(Context context) {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(a$a.a(1, cn.jiguang.l.a.d(), cn.jiguang.l.a.e()));
        if (JConstants.SDK_VERSION_INT > 284) {
            Iterator<Map$Entry<String, JDispatchAction>> it = a.entrySet().iterator();
            while (it.hasNext()) {
                try {
                    JDispatchAction value = it.next().getValue();
                    Object dataByCmd = value.getDataByCmd(context, 30003);
                    if (dataByCmd instanceof Integer) {
                        Object dataByCmd2 = value.getDataByCmd(context, 30004);
                        Object dataByCmd3 = value.getDataByCmd(context, 30005);
                        if ((dataByCmd2 instanceof Integer) && (dataByCmd3 instanceof Integer)) {
                            jSONArray.put(a$a.a(((Integer) dataByCmd).intValue(), ((Integer) dataByCmd2).intValue(), ((Integer) dataByCmd3).intValue()));
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return jSONArray;
    }

    public void a(Context context, int i, int i2, String str) {
        Context context2;
        int i3;
        int i4;
        String str2;
        for (Map$Entry<String, JDispatchAction> map$Entry : a.entrySet()) {
            JDispatchAction value = map$Entry.getValue();
            if (value != null) {
                context2 = context;
                i3 = i;
                i4 = i2;
                str2 = str;
                value.onEvent(context2, map$Entry.getKey(), i3, i4, str2);
            } else {
                context2 = context;
                i3 = i;
                i4 = i2;
                str2 = str;
            }
            context = context2;
            i = i3;
            i2 = i4;
            str = str2;
        }
        b(context, i, i2, str);
    }

    public static b a() {
        return b$a.a();
    }

    public void a(Context context, String str, long j, int i) {
        if (TextUtils.isEmpty(str) || !str.equals(JConstants.SDK_TYPE)) {
            JDispatchAction jDispatchAction = a.get(str);
            if (jDispatchAction != null) {
                jDispatchAction.dispatchTimeOutMessage(context, str, j, i);
                return;
            }
            cn.jiguang.w.f.i("DispatchActionManager", "not found dispatch action by sdktype:" + str);
            return;
        }
        if (i == 26) {
            j.a().b(context, j);
        } else {
            if (i != 41) {
                return;
            }
            cn.jiguang.w.f.d("DispatchActionManager", "setCountry time out");
            g.a().a(context, "tcp_a25", new Bundle());
        }
    }

    public void a(Context context, String str, Bundle bundle) {
        if (bundle == null) {
            cn.jiguang.w.f.j("DispatchActionManager", "run action bundle is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            cn.jiguang.w.f.j("DispatchActionManager", "run action sdktype is empty");
            return;
        }
        if (JConstants.SDK_TYPE.contains(str)) {
            str = JConstants.SDK_TYPE;
        }
        JDispatchAction jDispatchAction = a.get(str);
        if (jDispatchAction != null) {
            jDispatchAction.onActionRun(context, str, bundle.getString("internal_action"), bundle);
            return;
        }
        cn.jiguang.w.f.j("DispatchActionManager", "dispacth action is null by sdktype:" + str);
    }

    public void a(String str, String str2) {
        cn.jiguang.w.f.c("DispatchActionManager", "addAction type:" + str + ",action:" + str2);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (a.containsKey(str)) {
            cn.jiguang.w.f.c("DispatchActionManager", "has same type action");
            return;
        }
        try {
            Object objNewInstance = Class.forName(str2).newInstance();
            if (!(objNewInstance instanceof JDispatchAction)) {
                cn.jiguang.w.f.i("DispatchActionManager", "this action is not a JDispatchAction,please check and extends JDispatchAction");
            } else {
                a.put(str, (JDispatchAction) objNewInstance);
                cn.jiguang.w.f.c("DispatchActionManager", "action init:".concat(objNewInstance.getClass().getName()));
            }
        } catch (Throwable th) {
            cn.jiguang.w.f.j("DispatchActionManager", "#unexcepted - instance " + str2 + " class failed:" + th);
        }
    }

    public boolean a(int i) {
        for (Map$Entry<String, JDispatchAction> map$Entry : a.entrySet()) {
            JDispatchAction value = map$Entry.getValue();
            if (value != null) {
                try {
                    cn.jiguang.w.f.d("DispatchActionManager", "isAllowAction actionType:" + i + ",sdktype:" + map$Entry.getKey() + ",action:" + value.checkAction(map$Entry.getKey(), i));
                    if (!value.checkAction(map$Entry.getKey(), i)) {
                        return false;
                    }
                } catch (Throwable th) {
                    cn.jiguang.w.f.i("DispatchActionManager", "isAllowAction error:" + th.getMessage());
                }
            }
        }
        return true;
    }

    public boolean a(String str) {
        return a.get(str) != null;
    }
}
