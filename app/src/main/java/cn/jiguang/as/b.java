package cn.jiguang.as;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import cn.jiguang.au.d;
import cn.jiguang.av.c;
import cn.jiguang.av.v;
import cn.jiguang.internal.JConstants;
import cn.jiguang.w.f;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.service.WakedResultReceiver;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static String c = "SubSDKAPiManager";
    private static ConcurrentHashMap<Integer, Object> d = new ConcurrentHashMap<>();
    private Context a;
    private volatile boolean b;

    private b() {
        Context contextA = c.a();
        this.a = contextA;
        this.b = ((Boolean) cn.jiguang.e.b.a(contextA, cn.jiguang.e.a.L())).booleanValue();
    }

    private String a(String str) {
        if ("init".equals(str)) {
            return "0";
        }
        if ("setSmartPushEnable".equals(str)) {
            return WakedResultReceiver.CONTEXT_KEY;
        }
        if ("setLinkMergeEnable".equals(str)) {
            return WakedResultReceiver.WAKE_TYPE_KEY;
        }
        if ("setGeofenceEnable".equals(str)) {
            return "3";
        }
        if ("setCollectControl".equals(str)) {
            return "4";
        }
        if ("setNotificationCallBackEnable".equals(str)) {
            return "5";
        }
        if ("resumePush".equals(str)) {
            return "6";
        }
        if ("stopPush".equals(str)) {
            return "7";
        }
        if ("isPushStopped".equals(str)) {
            return "8";
        }
        if ("setChannel".equals(str)) {
            return "9";
        }
        if ("setPushTime".equals(str)) {
            return "10";
        }
        if ("setSilenceTime".equals(str)) {
            return "11";
        }
        if ("getRegistrationID".equals(str)) {
            return "12";
        }
        if ("JPushActivityLifeCallBack".equals(str)) {
            return "13";
        }
        if ("getUdid".equals(str)) {
            return "14";
        }
        if ("JCoreInterface.setWakeEnable".equals(str)) {
            return "15";
        }
        if ("JCollectionAuth.setAuth".equals(str)) {
            return "16";
        }
        if ("JCollectionAuth.enableAutoWakeup".equals(str)) {
            return "17";
        }
        if ("JCollectionAuth.enableAppTerminate".equals(str)) {
            return "18";
        }
        if ("setLatestNotificationNumber".equals(str)) {
            return "19";
        }
        if ("clearAllNotifications".equals(str)) {
            return "20";
        }
        if ("clearNotificationById".equals(str)) {
            return "21";
        }
        if ("setDefaultPushNotificationBuilder".equals(str)) {
            return "22";
        }
        if ("setPushNotificationBuilder".equals(str)) {
            return "23";
        }
        if ("setProperties".equals(str)) {
            return "24";
        }
        if ("deleteProperties".equals(str)) {
            return "25";
        }
        if ("cleanProperties".equals(str)) {
            return "26";
        }
        if ("setTags".equals(str)) {
            return "27";
        }
        if ("addTags".equals(str)) {
            return "28";
        }
        if ("deleteTags".equals(str)) {
            return "29";
        }
        if ("cleanTags".equals(str)) {
            return "30";
        }
        if ("getAllTags".equals(str)) {
            return "31";
        }
        if ("checkTagBindState".equals(str)) {
            return "32";
        }
        if ("setAlias".equals(str)) {
            return "33";
        }
        if ("deleteAlias".equals(str)) {
            return "34";
        }
        if ("getAlias".equals(str)) {
            return "35";
        }
        if ("setMobileNumber".equals(str)) {
            return "36";
        }
        if ("reportNotificationOpened".equals(str)) {
            return "37";
        }
        if ("reportMessageOpened".equals(str)) {
            return "38";
        }
        if ("getConnectionState".equals(str)) {
            return "39";
        }
        if ("onResume".equals(str)) {
            return "40";
        }
        if ("onPause".equals(str)) {
            return "41";
        }
        if ("onFragmentResume".equals(str)) {
            return "42";
        }
        if ("onFragmentPause".equals(str)) {
            return "43";
        }
        if ("onKillProcess".equals(str)) {
            return "44";
        }
        if ("initCrashHandler".equals(str)) {
            return "45";
        }
        if ("stopCrashHandler".equals(str)) {
            return "46";
        }
        if ("addLocalNotification".equals(str)) {
            return "47";
        }
        if ("removeLocalNotification".equals(str)) {
            return "48";
        }
        if ("clearLocalNotifications".equals(str)) {
            return "49";
        }
        if ("setDefaultNotifactionNumber".equals(str)) {
            return "50";
        }
        if ("setGeofenceInterval".equals(str)) {
            return "51";
        }
        if ("setMaxGeofenceNumber".equals(str)) {
            return "52";
        }
        if ("deleteGeofence".equals(str)) {
            return "53";
        }
        if ("setBadgeNumber".equals(str)) {
            return "54";
        }
        if ("isNotificationEnabled".equals(str)) {
            return "55";
        }
        if ("setLbsEnable".equals(str)) {
            return "56";
        }
        if ("goToAppNotificationSettings".equals(str)) {
            return "57";
        }
        if ("reportWakedData".equals(str)) {
            return "58";
        }
        if ("pullInAppMessageWithType".equals(str)) {
            return "59";
        }
        if ("pullInAppMessageWithPosition".equals(str)) {
            return "60";
        }
        if ("pullInAppMessageWithParams".equals(str)) {
            return "61";
        }
        if ("pullInAppMessage".equals(str)) {
            return "62";
        }
        if ("triggerInAppMsgByEvent".equals(str)) {
            return "63";
        }
        if ("si".equals(str)) {
            return "64";
        }
        if ("checkSupportVasMessage".equals(str)) {
            return "65";
        }
        if ("setHbPeriodEnable".equals(str)) {
            return "66";
        }
        if ("setThirdToken".equals(str)) {
            return "67";
        }
        if ("setThirdPushEnable".equals(str)) {
            return "68";
        }
        if ("setAliasAndTags_setAlias_setTags".equals(str)) {
            return "69";
        }
        if ("normalExecutor".equals(str)) {
            return "70";
        }
        return "futureExecutor".equals(str) ? "71" : "";
    }

    private void b(String str, int i, String str2, Bundle bundle, Object[] objArr) {
        try {
            String strC = c(str, i, str2, bundle, objArr);
            if (TextUtils.isEmpty(strC)) {
                return;
            }
            String string = Arrays.toString(objArr);
            JSONObject jSONObjectA = v.a(bundle);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("m", strC);
            jSONObject.put("t", System.currentTimeMillis());
            int iHashCode = (str + i + str2 + jSONObjectA + string).hashCode();
            if (d.contains(Integer.valueOf(iHashCode))) {
                return;
            }
            d.put(Integer.valueOf(iHashCode), jSONObject);
        } catch (Throwable th) {
            f.c(c, "throwable=" + th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0173  */
    /* JADX WARN: Code duplicated, block: B:125:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:126:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:128:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:129:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:131:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:132:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:134:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:135:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:137:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:138:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:147:0x0202  */
    /* JADX WARN: Code duplicated, block: B:157:0x0225  */
    /* JADX WARN: Code duplicated, block: B:163:0x0238  */
    /* JADX WARN: Code duplicated, block: B:164:0x023e  */
    /* JADX WARN: Code duplicated, block: B:167:0x024e  */
    /* JADX WARN: Code duplicated, block: B:176:0x0271  */
    /* JADX WARN: Code duplicated, block: B:210:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:219:0x030b  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:472:0x0679  */
    /* JADX WARN: Code duplicated, block: B:474:0x067f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:478:0x068d  */
    /* JADX WARN: Code duplicated, block: B:480:0x0691  */
    /* JADX WARN: Code duplicated, block: B:483:0x069b  */
    /* JADX WARN: Code duplicated, block: B:485:0x06a3  */
    /* JADX WARN: Code duplicated, block: B:492:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:494:0x06bc  */
    /* JADX WARN: Code duplicated, block: B:501:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:503:0x06d7  */
    /* JADX WARN: Code duplicated, block: B:510:0x06ec  */
    /* JADX WARN: Code duplicated, block: B:512:0x06f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:516:0x06ff  */
    /* JADX WARN: Code duplicated, block: B:518:0x0705 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:522:0x0713  */
    /* JADX WARN: Code duplicated, block: B:524:0x0719 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:530:0x072e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:534:0x073c  */
    /* JADX WARN: Code duplicated, block: B:536:0x0742 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:540:0x0750  */
    /* JADX WARN: Code duplicated, block: B:542:0x0756 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:546:0x0764  */
    /* JADX WARN: Code duplicated, block: B:548:0x076a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:552:0x0778  */
    /* JADX WARN: Code duplicated, block: B:554:0x077e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:560:0x0790  */
    /* JADX WARN: Code duplicated, block: B:563:0x0798  */
    /* JADX WARN: Code duplicated, block: B:565:0x079e  */
    /* JADX WARN: Code duplicated, block: B:568:0x07a6  */
    /* JADX WARN: Code duplicated, block: B:570:0x07ac  */
    /* JADX WARN: Code duplicated, block: B:576:0x07c1  */
    /* JADX WARN: Code duplicated, block: B:70:0x010a  */
    /* JADX WARN: Code duplicated, block: B:79:0x012d  */
    /* JADX WARN: Code duplicated, block: B:8:0x002a  */
    /* JADX WARN: Code duplicated, block: B:94:0x015c  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:565:0x079e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private java.lang.String c(java.lang.String r26, int r27, java.lang.String r28, android.os.Bundle r29, java.lang.Object... r30) {
        /*
            Method dump skipped, instruction units count: 2007
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.jiguang.as.b.c(java.lang.String, int, java.lang.String, android.os.Bundle, java.lang.Object[]):java.lang.String");
    }

    public /* synthetic */ b(b$1 b_1) {
        this();
    }

    public void b() {
        try {
            Boolean bool = (Boolean) cn.jiguang.e.b.a(this.a, cn.jiguang.e.a.Y());
            f.c(c, "send mHadReport=" + this.b);
            f.c(c, "send SubApiSwitch=" + bool);
            if (!this.b && bool.booleanValue()) {
                if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                    c();
                } else {
                    d.a("NORMAL_TASK", (Runnable) new b$1(this), false);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static b a() {
        return b$a.a();
    }

    public static ArrayList<JSONArray> a(JSONArray jSONArray) {
        String str;
        StringBuilder sb;
        if (jSONArray != null && jSONArray.length() != 0) {
            try {
                JSONArray jSONArray2 = new JSONArray();
                ArrayList<JSONArray> arrayList = new ArrayList<>();
                int i = 0;
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() != 0) {
                        int length = jSONObjectOptJSONObject.toString().getBytes("UTF-8").length;
                        i += length;
                        if (i > 102400) {
                            if (jSONArray2.length() > 0) {
                                arrayList.add(jSONArray2);
                            }
                            jSONArray2 = new JSONArray();
                            jSONArray2.put(jSONObjectOptJSONObject);
                            i = length;
                        } else {
                            jSONArray2.put(jSONObjectOptJSONObject);
                        }
                    }
                }
                if (jSONArray2.length() > 0) {
                    arrayList.add(jSONArray2);
                }
                return arrayList;
            } catch (UnsupportedEncodingException e) {
                e = e;
                str = c;
                sb = new StringBuilder("partition exception:");
                sb.append(e.getMessage());
                f.i(str, sb.toString());
                return null;
            } catch (Throwable th) {
                e = th;
                str = c;
                sb = new StringBuilder("partition throwable:");
                sb.append(e.getMessage());
                f.i(str, sb.toString());
                return null;
            }
        }
        return null;
    }

    public static /* synthetic */ void a(b bVar) {
        bVar.c();
    }

    public static /* synthetic */ void a(b bVar, String str, int i, String str2, Bundle bundle, Object[] objArr) {
        bVar.b(str, i, str2, bundle, objArr);
    }

    public void a(String str, int i, String str2, Bundle bundle, Object[] objArr) {
        if (18 == i) {
            return;
        }
        if (!JConstants.SDK_TYPE.equals(str) || 70 == i || 71 == i) {
            try {
                if (cn.jiguang.av.a.b(this.a)) {
                    Boolean bool = (Boolean) cn.jiguang.e.b.a(this.a, cn.jiguang.e.a.Y());
                    f.c(c, "save mHadReport=" + this.b);
                    f.c(c, "save SubApiSwitch=" + bool);
                    if (!this.b && bool.booleanValue()) {
                        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                            b(str, i, str2, bundle, objArr);
                        } else {
                            d.a("NORMAL_TASK", new b$2(this, str, i, str2, bundle, objArr), !cn.jiguang.c.b.a.contains(Integer.valueOf(i)));
                        }
                    }
                }
            } catch (Throwable th) {
                f.c(c, "throwable=" + th);
            }
        }
    }

    private void c() {
        try {
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(d);
            if (concurrentHashMap.isEmpty()) {
                return;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = concurrentHashMap.values().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            ArrayList<JSONArray> arrayListA = a(jSONArray);
            if (arrayListA != null && !arrayListA.isEmpty()) {
                int size = arrayListA.size();
                int i = 0;
                while (i < size) {
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray2 = arrayListA.get(i);
                    JSONObject jSONObject2 = new JSONObject();
                    new JSONObject().put("api", jSONArray2);
                    jSONObject2.put(JThirdPlatFormInterface.EXCEPTION_TYPE, "5");
                    jSONObject2.put(JThirdPlatFormInterface.KEY_EXTRA, jSONArray2);
                    JSONArray jSONArray3 = new JSONArray();
                    jSONArray3.put(System.currentTimeMillis());
                    jSONObject2.put("exception_time", jSONArray3);
                    jSONObject2.put("result", "0_1");
                    JSONArray jSONArray4 = new JSONArray();
                    jSONArray4.put(jSONObject2);
                    i++;
                    jSONObject.put("slice_index", i);
                    jSONObject.put("slice_count", size);
                    jSONObject.put(JThirdPlatFormInterface.KEY_DATA, jSONArray4);
                    f.c(c, "reportJson=" + jSONObject);
                    cn.jiguang.z.b.b(this.a, jSONObject, "exception_stats");
                }
                this.b = true;
                cn.jiguang.e.b.a(this.a, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.L().a(Boolean.TRUE)});
                f.c(c, "set had report=" + this.b);
            }
        } catch (Throwable th) {
            f.c(c, "set had throwable=" + th);
        }
    }
}
