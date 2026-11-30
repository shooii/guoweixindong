package cn.jpush.android.ab;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jpush.android.ad.j;
import cn.jpush.android.api.CallBackParams;
import cn.jpush.android.api.InAppSlotParams$SLOT_KEY;
import cn.jpush.android.api.JPushInterface$ErrorCode;
import cn.jpush.android.api.JThirdPlatFormInterface;
import cn.jpush.android.helper.JCoreHelper;
import cn.jpush.android.helper.Logger;
import cn.jpush.android.helper.g;
import cn.jpush.android.local.JPushConstants;
import cn.jpush.android.service.TagAliasReceiver;
import defpackage.wt3;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static ConcurrentLinkedQueue<Long> a = new ConcurrentLinkedQueue<>();

    public static void a(Context context, Bundle bundle) {
        int i;
        int i2;
        int i3;
        ArrayList<String> arrayList;
        String strA;
        String str;
        int i4;
        int i5;
        int i6;
        String string = bundle.getString("alias");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("tags");
        CallBackParams callBackParams = (CallBackParams) bundle.getSerializable("callback");
        long j = bundle.getLong("seq", 0L);
        try {
            i = Integer.parseInt(bundle.getString("proto_type"));
        } catch (Throwable th) {
            Logger.w("TagAliasHelper", "load tag/alias proto type failed - error:" + th);
            a(context, 0, JPushInterface$ErrorCode.UNKNOWN_ERROR, j);
            i = 0;
        }
        try {
            i2 = Integer.parseInt(bundle.getString("action_type"));
        } catch (Throwable th2) {
            Logger.w("TagAliasHelper", "load tag/alias action type failed - error:" + th2);
            a(context, i, JPushInterface$ErrorCode.UNKNOWN_ERROR, j);
            i2 = 0;
        }
        if (i == 4 && cn.jpush.android.cache.a.b(context, 0)) {
            a.a(context, 1, i2);
            return;
        }
        if (cn.jpush.android.cache.a.d(context)) {
            a(context, i, JPushInterface$ErrorCode.PUSH_STOPED, j, i2);
            return;
        }
        int i7 = i2;
        int i8 = i;
        int iA = a(System.currentTimeMillis());
        if (iA != 0) {
            Logger.w("TagAliasHelper", iA == 1 ? "set tags/alias too soon,over 10 times in 10s" : "set tags/alias failed,time shaft error，please try again");
            a(context, i8, iA == 1 ? JPushInterface$ErrorCode.INVOKE_TOO_SOON : JPushInterface$ErrorCode.INCORRECT_TIME, j, i7);
            return;
        }
        long j2 = j;
        if (c.a().a(context, i8, j, i7)) {
            a(context, i8, JPushInterface$ErrorCode.ERROR_CODE_SERVER_UNAVAILABLE, j2, i7);
            return;
        }
        if (i8 == 0) {
            Logger.d("TagAliasHelper", "old tag/alias proto");
            i3 = i7;
            strA = a(context, stringArrayList, string, j2);
            arrayList = stringArrayList;
        } else if (i8 == 1) {
            arrayList = stringArrayList;
            strA = a(context, arrayList, j2, i7, -1, -1);
            i3 = i7;
            j2 = j2;
        } else {
            i3 = i7;
            arrayList = stringArrayList;
            if (i8 == 2) {
                strA = a(context, string, j2, i3);
            } else {
                strA = i8 == 3 ? a(context, callBackParams.pros, j2, i3) : null;
            }
        }
        Logger.d("TagAliasHelper", "onPushServiceTagAliasAction request=" + strA);
        if (strA == null || !(i8 == 1 || i8 == 2)) {
            str = string;
            i4 = i8;
        } else {
            if (!c.a().a(i8)) {
                Logger.w("TagAliasHelper", (i8 == 1 ? "tag" : "alias").concat(" is operatoring, please wait last operator complete"));
                a(context, i8, i8 == 1 ? JPushInterface$ErrorCode.ERROR_CODE_TAG_OPERATORING : JPushInterface$ErrorCode.ERROR_CODE_ALIAS_OPERATORING, j2);
                return;
            }
            long j3 = j2;
            ArrayList<String> arrayList2 = arrayList;
            int i9 = i3;
            str = string;
            i4 = i8;
            c.a().a(i4, i9, j3, arrayList2, str, null);
            i3 = i9;
            arrayList = arrayList2;
            j2 = j3;
        }
        if (strA == 0 || i4 != 3) {
            i5 = i3;
        } else {
            if (!c.a().a(i4)) {
                Logger.w("TagAliasHelper", "pros is operatoring, please wait last operator complete");
                a(context, i4, JPushInterface$ErrorCode.ERROR_CODE_PROPERTIES_OPERATORING, j2);
                return;
            }
            long j4 = j2;
            ArrayList<String> arrayList3 = arrayList;
            int i10 = i3;
            c.a().a(i4, i10, j4, arrayList3, str, callBackParams.pros);
            i5 = i10;
            j2 = j4;
        }
        if (i4 != 4) {
            i6 = i4;
        } else if (!c.a().a(i4)) {
            Logger.w("TagAliasHelper", "push status is operatoring, please wait last operator complete");
            a((Context) r1, i4, JPushInterface$ErrorCode.ERROR_CODE_PROPERTIES_OPERATORING, j2, i5);
            return;
        } else {
            i6 = i4;
            c.a().a(i6, i5, j2, null, null, null);
        }
        if (i6 == 3) {
            a((Context) r1, j2, strA, callBackParams.action);
        } else if (i6 == 4) {
            a(r1, j2, callBackParams.action);
        } else {
            a((Context) r1, i6, j2, strA);
        }
    }

    public static String b(Set<String> set) {
        String str = null;
        if (set == null) {
            return null;
        }
        if (set.isEmpty()) {
            return "";
        }
        int i = 0;
        for (String str2 : set) {
            if (TextUtils.isEmpty(str2) || !j.a(str2)) {
                Logger.ee("TagAliasHelper", "Invalid tag: " + str2);
            } else {
                if (str != null) {
                    str2 = str + "," + str2;
                }
                i++;
                if (i >= 1000) {
                    return str2;
                }
                str = str2;
            }
        }
        return str;
    }

    private static boolean c(int i) {
        return i == 2 || i == 3 || i == 5;
    }

    private static boolean d(int i) {
        return i == 0 || i == 1 || i == 2;
    }

    private static String b(int i) {
        switch (i) {
            case 1:
                return "add";
            case 2:
                return "set";
            case 3:
                return "del";
            case 4:
                return "clean";
            case 5:
                return "get";
            case 6:
                return "valid";
            default:
                return null;
        }
    }

    private static boolean b(int i, int i2) {
        return i == 2 && i2 == 2;
    }

    private static boolean b(Context context, String str, long j, int i) {
        if (str != null) {
            if (!a(str.replaceAll(",", ""), i != 0)) {
                a(context, i, JPushInterface$ErrorCode.TOO_LONG_TAGALIAS, j);
                StringBuilder sb = new StringBuilder("The length of tags should be less than ");
                sb.append(i != 0 ? 5000 : wt3.ERROR_CODE_VIDEO_FRAME_PROCESSOR_INIT_FAILED);
                sb.append(" bytes.");
                Logger.ww("TagAliasHelper", sb.toString());
                return false;
            }
        }
        return true;
    }

    public static long a(Context context, String str, int i, long j, int i2) {
        return a(context, str, i, j, i2, -1000);
    }

    public static long a(Context context, String str, int i, long j, int i2, int i3) {
        long j2;
        int i4;
        JSONObject jSONObject;
        Context context2;
        Intent intentA;
        Logger.d("TagAliasHelper", "action - onRecvTagAliasCallBack");
        try {
            if (i == 4) {
                a.a(context, j, i2, i3);
                return j;
            }
            if (i != 3) {
                JSONObject jSONObject2 = new JSONObject(str);
                int iOptInt = jSONObject2.optInt(JThirdPlatFormInterface.KEY_CODE, JPushInterface$ErrorCode.UNKNOWN_ERROR);
                if (i == 0) {
                    j = jSONObject2.optLong(InAppSlotParams$SLOT_KEY.SEQ);
                }
                j2 = j;
                jSONObject = jSONObject2;
                i4 = iOptInt;
            } else {
                j2 = j;
                i4 = i2;
                jSONObject = null;
            }
            Intent intent = new Intent();
            if (i == 0) {
                intent.setAction(TagAliasReceiver.ACTION_TAG_ALIAS_CALLBACK);
            } else {
                String messageReceiverClass = JPushConstants.getMessageReceiverClass(context);
                if (!TextUtils.isEmpty(messageReceiverClass)) {
                    intent = new Intent(context, Class.forName(messageReceiverClass));
                }
                intent.setAction("tag_alias_message");
                if (i == 1) {
                    intent.putExtra("message_type", 1);
                } else if (i == 3) {
                    intent.putExtra("message_type", 3);
                    intent.putExtra("message_des", str);
                } else {
                    intent.putExtra("message_type", 2);
                }
            }
            Intent intent2 = intent;
            intent2.addCategory(context.getPackageName());
            intent2.putExtra("proto_type", i);
            intent2.setPackage(context.getPackageName());
            intent2.putExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_CALLBACKCODE, i4);
            intent2.putExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_SEQID, j2);
            if (i != 3) {
                context2 = context;
                intentA = c.a().a(context2, j2, i4, jSONObject, intent2);
            } else {
                context2 = context;
                intentA = c.a().a(context2, j2, i4, intent2);
            }
            if (intentA != null) {
                cn.jpush.android.helper.b.a(context2, intentA);
            }
            return j2;
        } catch (Throwable unused) {
            Logger.w("TagAliasHelper", "tagalias msgContent:" + str);
            return -1L;
        }
    }

    public static String a(Context context, String str, long j, int i) {
        if (c(i)) {
            try {
                JSONObject jSONObjectA = a(i);
                if (b(2, i)) {
                    if (TextUtils.isEmpty(str)) {
                        Logger.ee("TagAliasHelper", "alias was empty. Give up action.");
                        a(context, 2, JPushInterface$ErrorCode.NULL_TAGANDALIAS, j);
                        return null;
                    }
                    if (!a(context, 2, str, j)) {
                        return null;
                    }
                    jSONObjectA.put("alias", str);
                }
                String string = jSONObjectA.toString();
                Logger.d("TagAliasHelper", "alias str:" + string);
                if (!TextUtils.isEmpty(string)) {
                    return string;
                }
                Logger.d("TagAliasHelper", "alias request action was empty");
                return null;
            } catch (Throwable th) {
                Logger.w("TagAliasHelper", "alias exception:" + th);
                a(context, 2, JPushInterface$ErrorCode.UNKNOWN_ERROR, j);
            }
        } else {
            Logger.e("TagAliasHelper", "unsupport alias action type");
        }
        a(context, 2, JPushInterface$ErrorCode.UNKNOWN_ERROR, j);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4, types: [org.json.JSONArray] */
    public static String a(Context context, List<String> list, long j, int i, int i2, int i3) {
        if (i != 0) {
            try {
                JSONObject jSONObjectA = a(i);
                if (a(1, i)) {
                    if (list != null && !list.isEmpty()) {
                        HashSet hashSet = new HashSet(list);
                        if (!a(context, 1, hashSet, j)) {
                            return null;
                        }
                        Object objB = b(hashSet);
                        if (!b(context, objB, j, 1)) {
                            return null;
                        }
                        if (i != 6) {
                            objB = new JSONArray();
                            Iterator<String> it = list.iterator();
                            while (it.hasNext()) {
                                objB.put(it.next());
                            }
                        } else if (TextUtils.isEmpty(objB)) {
                            Logger.ee("TagAliasHelper", "stags was empty. Give up action.");
                            a(context, 1, JPushInterface$ErrorCode.NULL_TAGANDALIAS, j);
                            return null;
                        }
                        jSONObjectA.put("tags", objB);
                    }
                    Logger.ee("TagAliasHelper", "tags was empty. Give up action.");
                    a(context, 1, JPushInterface$ErrorCode.NULL_TAGANDALIAS, j);
                    return null;
                }
                if (i == 5) {
                    if (i3 == -1) {
                        i3 = 1;
                    }
                    jSONObjectA.put("curr", i3);
                }
                String string = jSONObjectA.toString();
                Logger.d("TagAliasHelper", "tag str:" + string);
                if (!TextUtils.isEmpty(string)) {
                    return string;
                }
                Logger.d("TagAliasHelper", "tag request action was empty");
                return null;
            } catch (Throwable th) {
                Logger.w("TagAliasHelper", "tag exception:" + th);
                a(context, 1, JPushInterface$ErrorCode.UNKNOWN_ERROR, j);
            }
        } else {
            Logger.e("TagAliasHelper", "unsupport tag action type");
        }
        a(context, 1, JPushInterface$ErrorCode.UNKNOWN_ERROR, j);
        return null;
    }

    private static String a(Context context, List<String> list, String str, long j) {
        HashSet hashSet = list != null ? new HashSet(list) : null;
        if (str != null && !a(context, 0, str, j)) {
            return null;
        }
        if (hashSet != null && !a(context, 0, hashSet, j)) {
            return null;
        }
        String strB = b(hashSet);
        if (!b(context, strB, j, 0)) {
            return null;
        }
        if (strB == null && str == null) {
            Logger.ee("TagAliasHelper", "NULL alias and tags. Give up action.");
            a(context, 0, JPushInterface$ErrorCode.NULL_TAGANDALIAS, j);
            return null;
        }
        Logger.dd("TagAliasHelper", "action:setAliasAndTags - alias:" + str + ", tags:" + strB);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, "a");
            if (str != null) {
                jSONObject.put("alias", str);
            }
            if (hashSet != null) {
                jSONObject.put("tags", strB);
            }
            String string = jSONObject.toString();
            Logger.d("TagAliasHelper", "tagalias str:" + string);
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            Logger.d("TagAliasHelper", "tagalias request action was empty");
        } catch (Throwable th) {
            Logger.w("TagAliasHelper", "tagalias exception:" + th);
            a(context, 0, JPushInterface$ErrorCode.UNKNOWN_ERROR, j);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v7, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v8, types: [long] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static String a(Context context, Map<String, Object> map, long j, int i) {
        ?? jSONObject;
        ?? r7;
        Object obj;
        ?? r8;
        ?? r4;
        StringBuilder sb;
        ?? r9;
        ?? r5;
        if (d(i)) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject = new JSONObject();
                try {
                    if (i == 2) {
                        return jSONObject2.toString();
                    }
                    if (map.isEmpty()) {
                        Logger.ee("TagAliasHelper", "pros was empty. Give up action.");
                        a(context, 3, JPushInterface$ErrorCode.NULL_TAGANDALIAS, j);
                        return null;
                    }
                    for (Map$Entry<String, Object> map$Entry : map.entrySet()) {
                        String key = map$Entry.getKey();
                        if (TextUtils.isEmpty(key)) {
                            Logger.ee("TagAliasHelper", "pros key was empty. Give up action.");
                            a(context, 3, JPushInterface$ErrorCode.NULL_TAGANDALIAS, j);
                            return null;
                        }
                        Object value = map$Entry.getValue();
                        r7 = "";
                        if ((value instanceof Integer) || (value instanceof Boolean)) {
                            sb = new StringBuilder();
                            sb.append(value);
                            sb.append("");
                        } else if (value instanceof Date) {
                            sb = new StringBuilder();
                            sb.append(((Date) value).getTime());
                            sb.append("");
                        } else if (value instanceof String) {
                            jSONObject2.put(key, value);
                        } else {
                            jSONObject.put(key, value);
                        }
                        value = sb.toString();
                        jSONObject2.put(key, value);
                    }
                    String string = jSONObject.toString();
                    try {
                        if (!TextUtils.isEmpty(string) && !string.equals("{}")) {
                            a(context, string, 3, j, JPushInterface$ErrorCode.ERROR_CODE_PROPERTY_ERROR);
                            return null;
                        }
                        if (!TextUtils.isEmpty(jSONObject2.toString())) {
                            return jSONObject2.toString();
                        }
                        Logger.d("TagAliasHelper", "pros request action was empty");
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        obj = th;
                        r4 = jSONObject;
                        r8 = r7;
                        Logger.w("TagAliasHelper", "pros exception:" + obj);
                        r5 = r4;
                        r9 = r8;
                        a((Context) r5, 3, JPushInterface$ErrorCode.UNKNOWN_ERROR, (long) r9);
                    }
                } catch (Throwable th2) {
                    obj = th2;
                    r4 = context;
                    r8 = j;
                    Logger.w("TagAliasHelper", "pros exception:" + obj);
                    r5 = r4;
                    r9 = r8;
                    a((Context) r5, 3, JPushInterface$ErrorCode.UNKNOWN_ERROR, (long) r9);
                }
            } catch (Throwable th3) {
                th = th3;
                jSONObject = context;
                r7 = j;
            }
            obj = th;
            r4 = jSONObject;
            r8 = r7;
            Logger.w("TagAliasHelper", "pros exception:" + obj);
            r5 = r4;
            r9 = r8;
        } else {
            r5 = context;
            r9 = j;
            Logger.e("TagAliasHelper", "unsupport pros action type");
        }
        a((Context) r5, 3, JPushInterface$ErrorCode.UNKNOWN_ERROR, (long) r9);
        return null;
    }

    public static Set<String> a(Set<String> set) {
        if (set == null) {
            return null;
        }
        if (set.isEmpty()) {
            return set;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i = 0;
        for (String str : set) {
            if (TextUtils.isEmpty(str) || !j.a(str)) {
                Logger.ee("TagAliasHelper", "Invalid tag : " + str);
            } else {
                linkedHashSet.add(str);
                i++;
                if (i >= 1000) {
                    Logger.ww("TagAliasHelper", "The lenght of tags maybe more than 1000.");
                    return linkedHashSet;
                }
            }
        }
        return linkedHashSet;
    }

    private static JSONObject a(int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(JThirdPlatFormInterface.KEY_PLATFORM, "a");
        jSONObject.put("op", b(i));
        return jSONObject;
    }

    public static void a(Context context, int i, int i2, long j) {
        a(context, i, i2, j, -1);
    }

    public static void a(Context context, int i, int i2, long j, int i3) {
        try {
            if (i == 4) {
                a.a(context, i2, i3);
                return;
            }
            Intent intent = new Intent();
            intent.addCategory(context.getPackageName());
            intent.setPackage(context.getPackageName());
            if (i == 0) {
                intent.setAction(TagAliasReceiver.ACTION_TAG_ALIAS_CALLBACK);
            } else {
                intent.setAction("tag_alias_message");
                intent.setClass(context, Class.forName(JPushConstants.getMessageReceiverClass(context)));
                int i4 = 1;
                if (i == 1) {
                    intent.putExtra("message_type", i4);
                } else {
                    i4 = 3;
                    if (i == 3) {
                        intent.putExtra("message_type", i4);
                    } else {
                        intent.putExtra("message_type", 2);
                    }
                }
            }
            intent.putExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_CALLBACKCODE, i2);
            intent.putExtra(TagAliasReceiver.KEY_TAGALIASOPERATOR_SEQID, j);
            cn.jpush.android.helper.b.a(context, intent);
        } catch (Throwable th) {
            Logger.ww("TagAliasHelper", "NotifyTagAliasError:" + th.getMessage());
        }
    }

    public static void a(Context context, int i, long j, String str) {
        int i2;
        Logger.dd("TagAliasHelper", "tagalias:" + str);
        if (str == null) {
            Logger.w("TagAliasHelper", "tagaliasRequest was null");
            return;
        }
        int i3 = 1;
        if (i == 0) {
            i2 = 10;
        } else {
            i2 = i == 1 ? 28 : 29;
        }
        int i4 = i2;
        if (i == 0) {
            i3 = 4;
        } else if (i != 1) {
            i3 = 2;
        }
        JCoreHelper.sendRequest(context, JPushConstants.SDK_TYPE, i4, i3, j, 20000L, cn.jpush.android.z.b.a(JCoreHelper.getAppKey(context), i4, str));
    }

    public static void a(Context context, long j, int i) {
        Logger.dd("TagAliasHelper", " protoType=" + i);
        JCoreHelper.sendRequest(context, JPushConstants.SDK_TYPE, 40, 2, j, 20000L, cn.jpush.android.z.b.a(i));
    }

    public static void a(Context context, long j, String str, int i) {
        Logger.dd("TagAliasHelper", "pros:" + str + " protoType=" + i);
        if (str != null) {
            JCoreHelper.sendRequest(context, JPushConstants.SDK_TYPE, 38, 0, j, 20000L, cn.jpush.android.z.b.a(i, str));
        } else {
            Logger.w("TagAliasHelper", "prosRequest was null");
        }
    }

    private static int a(long j) {
        if (a.size() >= 10) {
            long jLongValue = j - a.element().longValue();
            if (jLongValue < 0) {
                a.clear();
                return 2;
            }
            if (jLongValue <= 10000) {
                return 1;
            }
            while (a.size() >= 10) {
                a.poll();
            }
        }
        a.offer(Long.valueOf(j));
        return 0;
    }

    public static void a(Context context, String str, Set<String> set, CallBackParams callBackParams) {
        int i;
        long jA = g.a();
        if (callBackParams != null) {
            d.a().a(context, Long.valueOf(jA), callBackParams);
        }
        if (!(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        if (callBackParams != null && callBackParams.protoType == 0) {
            d.a().a(context);
        }
        Bundle bundle = new Bundle();
        bundle.putString("alias", str);
        bundle.putStringArrayList("tags", set != null ? new ArrayList<>(set) : null);
        if (callBackParams != null && (((i = callBackParams.protoType) == 3 && callBackParams.pros != null) || i == 4)) {
            bundle.putSerializable("callback", callBackParams);
        }
        bundle.putLong("seq", jA);
        StringBuilder sb = new StringBuilder();
        sb.append(callBackParams != null ? callBackParams.protoType : 0);
        sb.append("");
        bundle.putString("proto_type", sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(callBackParams != null ? callBackParams.action : 0);
        sb2.append("");
        bundle.putString("action_type", sb2.toString());
        Logger.d("TagAliasHelper", "setAliasAndTags bundle=" + bundle);
        JCoreHelper.runActionWithService(context, JPushConstants.SDK_TYPE, "tagalis", bundle);
    }

    private static boolean a(int i, int i2) {
        if (i == 1) {
            return i2 == 1 || i2 == 2 || i2 == 3 || i2 == 6;
        }
        return false;
    }

    private static boolean a(Context context, int i, String str, long j) {
        int iB = j.b(str);
        if (iB == 0) {
            return true;
        }
        Logger.dd("TagAliasHelper", "Invalid alias: " + str + ", will not set alias this time.");
        a(context, i, iB, j);
        return false;
    }

    private static boolean a(Context context, int i, Set<String> set, long j) {
        int iA = j.a(set);
        if (iA == 0) {
            return true;
        }
        Logger.dd("TagAliasHelper", "Invalid tags, will not set tags this time.");
        a(context, i, iA, j);
        return false;
    }

    private static boolean a(String str, boolean z) {
        int length = !TextUtils.isEmpty(str) ? str.getBytes().length : 0;
        Logger.v("TagAliasHelper", "tags length:" + length);
        if (z) {
            return length <= 5000;
        }
        return length <= 7000;
    }
}
