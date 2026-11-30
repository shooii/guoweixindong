package cn.jiguang.p;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri$Builder;
import android.os.Bundle;
import android.text.TextUtils;
import cn.jiguang.av.i;
import cn.jiguang.av.x;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c {
    private static final Object a = new Object();
    private static HashMap<String, cn.jiguang.n.c> b;

    private static JSONArray a(Context context, JSONArray jSONArray) {
        JSONArray jSONArray2;
        HashMap map;
        int i;
        Map map2;
        HashMap map3;
        JSONArray jSONArray3;
        Map map4;
        JSONArray jSONArray4 = jSONArray;
        Integer num = 103;
        Integer num2 = 102;
        Integer num3 = 101;
        boolean z = true;
        Integer num4 = 1;
        if (jSONArray4 != null) {
            try {
                if (jSONArray4.length() > 0) {
                    HashMap map5 = new HashMap();
                    int i2 = 0;
                    while (i2 < jSONArray4.length()) {
                        JSONObject jSONObject = jSONArray4.getJSONObject(i2);
                        boolean z2 = z;
                        String strOptString = jSONObject.optString("type");
                        if ("aa3".equals(strOptString)) {
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("target");
                            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                                break;
                            }
                            long jOptLong = jSONObject.optLong("itime");
                            Iterator it = map5.entrySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    map = map5;
                                    i = i2;
                                    jSONArray2 = null;
                                    map2 = null;
                                    break;
                                }
                                Map$Entry map$Entry = (Map$Entry) it.next();
                                long jLongValue = ((Long) map$Entry.getKey()).longValue();
                                i = i2;
                                map = map5;
                                jSONArray2 = null;
                                if (x.a(jOptLong * 1000, jLongValue * 1000)) {
                                    map2 = (Map) map$Entry.getValue();
                                    jOptLong = jLongValue;
                                    break;
                                }
                                i2 = i;
                                map5 = map;
                            }
                            if (map2 == null) {
                                map2 = new HashMap();
                            }
                            int i3 = 0;
                            while (i3 < jSONArrayOptJSONArray.length()) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                                JSONArray jSONArray5 = jSONObjectOptJSONObject.getJSONArray(JThirdPlatFormInterface.KEY_DATA);
                                if (jSONArray5 != null && jSONArray5.length() > 0) {
                                    String strOptString2 = jSONObjectOptJSONObject.optString("package");
                                    int i4 = 0;
                                    while (i4 < jSONArray5.length()) {
                                        JSONObject jSONObject2 = jSONArray5.getJSONObject(i4);
                                        if (jSONObject2 != null) {
                                            int i5 = jSONObject2.getInt("wake_type");
                                            int i6 = jSONObject2.getInt("wake_status");
                                            if (map2.containsKey(strOptString2)) {
                                                Map map6 = (Map) map2.get(strOptString2);
                                                if (map6.containsKey(Integer.valueOf(i5))) {
                                                    map4 = (Map) map6.get(Integer.valueOf(i5));
                                                    jSONArray3 = jSONArrayOptJSONArray;
                                                    if (map4.containsKey(Integer.valueOf(i6))) {
                                                        map4.put(Integer.valueOf(i6), Integer.valueOf(((Integer) map4.get(Integer.valueOf(i6))).intValue() + 1));
                                                    } else {
                                                        map4.put(Integer.valueOf(i6), num4);
                                                    }
                                                } else {
                                                    jSONArray3 = jSONArrayOptJSONArray;
                                                    map4 = new HashMap();
                                                    map4.put(Integer.valueOf(i6), num4);
                                                }
                                                map6.put(Integer.valueOf(i5), map4);
                                                map2.put(strOptString2, map6);
                                            } else {
                                                jSONArray3 = jSONArrayOptJSONArray;
                                                i3 = i3;
                                                HashMap map7 = new HashMap();
                                                map7.put(Integer.valueOf(i6), num4);
                                                HashMap map8 = new HashMap();
                                                map8.put(Integer.valueOf(i5), map7);
                                                map2.put(strOptString2, map8);
                                            }
                                        } else {
                                            jSONArray3 = jSONArrayOptJSONArray;
                                            i3 = i3;
                                        }
                                        i4++;
                                        jSONArrayOptJSONArray = jSONArray3;
                                        i3 = i3;
                                    }
                                }
                                i3++;
                                jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                            }
                            map3 = map;
                            map3.put(Long.valueOf(jOptLong), map2);
                        } else {
                            cn.jiguang.w.f.i("JWakeHelper", "unkown type :" + strOptString);
                            map3 = map5;
                            i = i2;
                            jSONArray2 = null;
                        }
                        try {
                            i2 = i + 1;
                            jSONArray4 = jSONArray;
                            map5 = map3;
                            z = z2;
                        } catch (Throwable th) {
                            th = th;
                        }
                    }
                    HashMap map9 = map5;
                    jSONArray2 = null;
                    JSONArray jSONArray6 = new JSONArray();
                    Iterator it2 = map9.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map$Entry map$Entry2 = (Map$Entry) it2.next();
                        JSONArray jSONArray7 = new JSONArray();
                        Iterator it3 = ((Map) map$Entry2.getValue()).entrySet().iterator();
                        while (it3.hasNext()) {
                            Map$Entry map$Entry3 = (Map$Entry) it3.next();
                            JSONObject jSONObject3 = new JSONObject();
                            Iterator it4 = it2;
                            Map$Entry map$Entry4 = map$Entry2;
                            jSONObject3.put("p", map$Entry3.getKey());
                            JSONArray jSONArray8 = new JSONArray();
                            Iterator it5 = ((Map) map$Entry3.getValue()).entrySet().iterator();
                            while (it5.hasNext()) {
                                Map$Entry map$Entry5 = (Map$Entry) it5.next();
                                Iterator it6 = it5;
                                Integer num5 = (Integer) map$Entry5.getKey();
                                Map map10 = (Map) map$Entry5.getValue();
                                int iIntValue = map10.containsKey(num4) ? ((Integer) map10.get(num4)).intValue() : 0;
                                int iIntValue2 = map10.containsKey(num3) ? ((Integer) map10.get(num3)).intValue() : 0;
                                int iIntValue3 = map10.containsKey(num2) ? ((Integer) map10.get(num2)).intValue() : 0;
                                int iIntValue4 = map10.containsKey(num) ? ((Integer) map10.get(num)).intValue() : 0;
                                jSONArray8.put(num5 + "_" + (iIntValue + iIntValue2 + iIntValue3 + iIntValue4) + "_" + iIntValue + "_" + iIntValue2 + "_" + iIntValue3 + "_" + iIntValue4);
                                num4 = num4;
                                it5 = it6;
                                num3 = num3;
                                num2 = num2;
                                it3 = it3;
                                num = num;
                            }
                            jSONObject3.put("d", jSONArray8);
                            jSONArray7.put(jSONObject3);
                            it2 = it4;
                            map$Entry2 = map$Entry4;
                            num4 = num4;
                            num3 = num3;
                            num2 = num2;
                            it3 = it3;
                            num = num;
                        }
                        Integer num6 = num;
                        Integer num7 = num2;
                        Integer num8 = num3;
                        Iterator it7 = it2;
                        Integer num9 = num4;
                        Map$Entry map$Entry6 = map$Entry2;
                        if (jSONArray7.length() > 0) {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("t", jSONArray7);
                            jSONObject4.put("itime", ((Long) map$Entry6.getKey()).longValue());
                            jSONObject4.put("type", "aa3");
                            jSONArray6.put(jSONObject4);
                        }
                        it2 = it7;
                        num4 = num9;
                        num3 = num8;
                        num2 = num7;
                        num = num6;
                    }
                    return jSONArray6.length() > 0 ? jSONArray6 : jSONArray;
                }
            } catch (Throwable th2) {
                th = th2;
                jSONArray2 = null;
            }
            cn.jiguang.w.f.j("JWakeHelper", "merge wake json failed:" + th.getMessage());
            return jSONArray2;
        }
        return jSONArray;
    }

    private static JSONObject b(List<cn.jiguang.n.b> list) {
        if (list == null || list.size() == 0) {
            cn.jiguang.w.f.c("JWakeHelper", "wakeUpResult is empty, no need report");
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (cn.jiguang.n.b bVar : list) {
            try {
                HashMap<Integer, Integer> map = bVar.b;
                if (map != null && !map.isEmpty()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("package", bVar.a);
                    JSONArray jSONArray2 = new JSONArray();
                    HashMap<Integer, Integer> map2 = bVar.b;
                    for (Integer num : map2.keySet()) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("wake_type", num);
                        jSONObject2.put("wake_status", map2.get(num));
                        jSONArray2.put(jSONObject2);
                    }
                    jSONObject.put(JThirdPlatFormInterface.KEY_DATA, jSONArray2);
                    jSONArray.put(jSONObject);
                }
            } catch (Throwable th) {
                cn.jiguang.w.f.l("JWakeHelper", "formatReportData:" + th);
            }
        }
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("target", jSONArray);
        } catch (JSONException unused) {
        }
        return jSONObject3;
    }

    private static List<String> c(cn.jiguang.n.a aVar, List<String> list) {
        return a(aVar.p, list);
    }

    public static void c(Context context) {
        i.d("wake_cache_v2.json");
    }

    private static List<String> b(cn.jiguang.n.a aVar, List<String> list) {
        if (!TextUtils.isEmpty(aVar.n) && !aVar.n.equals("disable")) {
            List<String> list2 = aVar.o;
            String str = aVar.n;
            str.getClass();
            if (str.equals("exclude")) {
                return a(list2, list);
            }
            if (str.equals("include")) {
                return b(list2, list);
            }
        }
        return list;
    }

    private static List<String> b(List<String> list, List<String> list2) {
        return a(list, list2, true);
    }

    public static JSONArray b(Context context) {
        JSONObject jSONObjectA;
        synchronized (a) {
            jSONObjectA = i.a("wake_cache_v2.json");
        }
        if (jSONObjectA == null) {
            jSONObjectA = new JSONObject();
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectA.optJSONArray("content");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            return a(context, jSONArrayOptJSONArray);
        }
        cn.jiguang.w.f.c("JWakeHelper", "no save data");
        return null;
    }

    public static String b(HashMap<String, String> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        Uri$Builder uri$Builder = new Uri$Builder();
        for (String str : map.keySet()) {
            uri$Builder.appendQueryParameter(str, map.get(str));
        }
        return uri$Builder.toString();
    }

    public static cn.jiguang.n.c a(Context context, String str) {
        try {
            return new cn.jiguang.n.c(str, "", context.getPackageManager().getApplicationInfo(str, 0).targetSdkVersion);
        } catch (Throwable th) {
            cn.jiguang.w.f.i("JWakeHelper", "getWakeTarget throwable:" + th.getMessage());
            return null;
        }
    }

    public static String a(List<cn.jiguang.n.c> list) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i).a;
            String str2 = list.get(i).b;
            sb.append(str);
            sb.append("|");
            sb.append(str2);
            sb.append("$");
        }
        return sb.toString();
    }

    public static HashMap<String, cn.jiguang.n.c> a(Context context) {
        cn.jiguang.n.c cVarA;
        try {
            HashMap<String, cn.jiguang.n.c> map = new HashMap<>();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent();
            intent.setAction("cn.jpush.android.intent.DaemonService");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() != 0) {
                for (int i = 0; i < listQueryIntentServices.size(); i++) {
                    ServiceInfo serviceInfo = listQueryIntentServices.get(i).serviceInfo;
                    String str = serviceInfo.name;
                    String str2 = serviceInfo.packageName;
                    if (str != null && str2 != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && serviceInfo.exported && serviceInfo.enabled && !context.getPackageName().equals(str2) && (cVarA = a.a(context, packageManager, str2, str)) != null) {
                        cn.jiguang.w.f.c("JWakeHelper", "wakeTarget:" + cVarA.toString());
                        map.put(cVarA.a, cVarA);
                    }
                }
                return map;
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.w.f.i("JWakeHelper", "getWakeTargetMap throwable:" + th.getMessage());
            return null;
        }
    }

    public static HashMap<String, cn.jiguang.n.c> a(Context context, HashMap<String, cn.jiguang.n.c> map) {
        try {
            HashMap<String, cn.jiguang.n.c> map2 = b;
            if (map2 != null && !map2.isEmpty()) {
                return b;
            }
            HashMap<String, cn.jiguang.n.c> map3 = new HashMap<>();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent();
            intent.setAction("cn.jpush.android.intent.PushService");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() != 0) {
                for (int i = 0; i < listQueryIntentServices.size(); i++) {
                    ServiceInfo serviceInfo = listQueryIntentServices.get(i).serviceInfo;
                    String str = serviceInfo.name;
                    String str2 = serviceInfo.packageName;
                    if (str != null && str2 != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && ((map == null || !map.containsKey(str2)) && !context.getPackageName().equals(str2))) {
                        int iCheckPermission = packageManager.checkPermission(str2 + ".permission.JPUSH_MESSAGE", str2);
                        ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str2, 128);
                        if (applicationInfo != null && applicationInfo.metaData != null) {
                            String strA = cn.jiguang.v.a.a(context);
                            if (iCheckPermission == 0 && !TextUtils.isEmpty(strA) && strA.length() == 24 && !context.getPackageName().equals(applicationInfo.packageName)) {
                                cn.jiguang.n.c cVar = new cn.jiguang.n.c(str2, "", applicationInfo.targetSdkVersion);
                                cVar.d = str2 + ".DownloadProvider";
                                map3.put(cVar.a, cVar);
                            }
                        }
                    }
                }
                b = map3;
                cn.jiguang.w.f.c("JWakeHelper", "getWakeAppListWithoutDService:" + map3.toString());
                return map3;
            }
            return null;
        } catch (Throwable th) {
            cn.jiguang.w.f.i("JWakeHelper", "getWakeAppListWithoutDService throwable:" + th.getMessage());
            return null;
        }
    }

    public static List<cn.jiguang.n.c> a(Context context, List<cn.jiguang.n.c> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        for (int i = 0; i < list.size(); i++) {
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(list.get(i).a, 128);
                list.get(i).c = applicationInfo.targetSdkVersion;
            } catch (Throwable unused) {
            }
        }
        return list;
    }

    public static List<String> a(cn.jiguang.n.a aVar, List<String> list) {
        return aVar == null ? list : c(aVar, b(aVar, list));
    }

    public static List<cn.jiguang.n.c> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("\\$");
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split("\\|");
            if (strArrSplit2.length < 2) {
                cn.jiguang.w.f.c("JWakeHelper", "split.length < 2, data:".concat(str2));
            } else {
                String str3 = strArrSplit2[0];
                String str4 = strArrSplit2[1];
                cn.jiguang.n.c cVar = new cn.jiguang.n.c();
                cVar.a = str3;
                cVar.b = str4;
                cVar.j = 1;
                cVar.g = 4;
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    private static List<String> a(List<String> list, List<String> list2) {
        return a(list, list2, false);
    }

    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
        	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:42)
        */
    private static java.util.List<java.lang.String> a(
    /*  JADX ERROR: ConcurrentModificationException in pass: ConstructorVisitor
        java.util.ConcurrentModificationException
        	at java.base/java.util.ArrayList$Itr.checkForComodification(Unknown Source)
        	at java.base/java.util.ArrayList$Itr.next(Unknown Source)
        	at jadx.core.dex.visitors.ConstructorVisitor.insertPhiInsn(ConstructorVisitor.java:139)
        	at jadx.core.dex.visitors.ConstructorVisitor.processInvoke(ConstructorVisitor.java:91)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:56)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r5v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:215)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:150)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
        	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
        	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
        	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
        	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
        	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
        	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
        	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
        	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
        	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
        	at jadx.core.ProcessClass.process(ProcessClass.java:89)
        	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
        	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
        	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
        	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
        */

    public static Bundle a(HashMap<String, String> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (String str : map.keySet()) {
            bundle.putString(str, map.get(str));
        }
        return bundle;
    }

    public static void a(Context context, cn.jiguang.n.a aVar, List<cn.jiguang.n.b> list) {
        if (!aVar.w) {
            cn.jiguang.w.f.i("JWakeHelper", "server set do not report wake data,give up save");
            return;
        }
        JSONObject jSONObjectB = b(list);
        cn.jiguang.w.f.c("JWakeHelper", "wake json:" + jSONObjectB);
        a(context, jSONObjectB);
    }

    private static void a(Context context, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("itime", cn.jiguang.d.b.b(context));
            jSONObject.put("type", "aa3");
            synchronized (a) {
                try {
                    JSONObject jSONObjectA = i.a("wake_cache_v2.json");
                    if (jSONObjectA == null) {
                        jSONObjectA = new JSONObject();
                    }
                    JSONArray jSONArrayOptJSONArray = jSONObjectA.optJSONArray("content");
                    if (jSONArrayOptJSONArray == null) {
                        jSONArrayOptJSONArray = new JSONArray();
                    }
                    jSONArrayOptJSONArray.put(jSONObject);
                    jSONObjectA.put("content", jSONArrayOptJSONArray);
                    i.a("wake_cache_v2.json", jSONObjectA);
                    cn.jiguang.w.f.c("JWakeHelper", "save wake data : " + jSONObjectA.toString());
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            cn.jiguang.w.f.i("JWakeHelper", "saveWakeData failed:" + th2.getMessage());
        }
    }
}
