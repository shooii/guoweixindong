package cn.jiguang.y;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.av.i;
import cn.jiguang.av.i$a;
import cn.jiguang.av.m;
import cn.jiguang.internal.ActionManager;
import java.io.File;
import java.io.FileFilter;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e {
    private static String a;
    private static String b;
    private static ConcurrentHashMap<File, Boolean> c = new ConcurrentHashMap<>();
    private static final AtomicBoolean d = new AtomicBoolean(false);
    private static boolean e = false;

    private static int a(Context context, File file) {
        if (((Long) cn.jiguang.e.b.a(context, cn.jiguang.e.a.M())).longValue() == 0) {
            cn.jiguang.w.f.c("ReportHistory", "can't get uid, skip upload history");
            return -2;
        }
        File[] fileArrA = i.a(file, i$a.a);
        if (fileArrA != null && fileArrA.length != 0) {
            LinkedList<File> linkedList = new LinkedList();
            for (File file2 : fileArrA) {
                if (!Boolean.TRUE.equals(c.get(file2))) {
                    linkedList.add(file2);
                }
            }
            if (linkedList.isEmpty()) {
                return 0;
            }
            cn.jiguang.w.f.c("ReportHistory", "process space=" + e(file) + " history[" + linkedList.size() + "]");
            Collections.sort(linkedList, new e$4());
            for (File file3 : linkedList) {
                try {
                    JSONObject jSONObjectA = d.a(file3);
                    if (jSONObjectA == null) {
                        i.b(file3);
                    } else {
                        b(file3);
                        Set<String> setA = g.a(jSONObjectA);
                        cn.jiguang.w.f.c("ReportHistory", "report history types=" + setA);
                        int iA = g.a(context, setA, jSONObjectA, file3, null);
                        if (iA != 0 && iA != 1) {
                            return iA;
                        }
                    }
                } catch (Throwable th) {
                    cn.jiguang.w.f.i("ReportHistory", "upload e:" + th);
                }
            }
        }
        return 0;
    }

    private static void b(Context context, File file) {
        try {
            JSONObject jSONObjectA = g.a(context);
            if (m.c(jSONObjectA)) {
                return;
            }
            File[] fileArrA = i.a(new File(file, "nowrap"), i$a.a);
            if (fileArrA != null && fileArrA.length != 0) {
                cn.jiguang.w.f.c("ReportHistory", "process space=" + e(file) + " nowrap[" + fileArrA.length + "]");
                File file2 = new File(file, "tmp");
                d dVarA = d.a(fileArrA[0], jSONObjectA);
                for (int i = 1; i < fileArrA.length; i++) {
                    d dVarA2 = d.a(fileArrA[i], jSONObjectA);
                    if (dVarA2 != null && (dVarA == null || !dVarA.a(dVarA2, file2))) {
                        dVarA = dVarA2;
                    }
                }
                if (dVarA != null) {
                    dVarA.a((d) null, file2);
                }
            }
        } catch (Throwable th) {
            cn.jiguang.w.f.i("ReportHistory", "processNowrap e:" + th);
        }
    }

    private static void c(File file) {
        int length = 0;
        File[] fileArrA = i.a(file, i$a.a);
        if (fileArrA == null || fileArrA.length <= 1) {
            return;
        }
        List<File> listAsList = Arrays.asList(fileArrA);
        Collections.sort(listAsList, new e$5());
        for (File file2 : listAsList) {
            length = (int) (((long) length) + file2.length());
            if (length > 1048576) {
                i.b(file2);
            }
        }
        if (listAsList.size() < fileArrA.length) {
            cn.jiguang.w.f.c("ReportHistory", "trim space history=" + e(file) + "," + fileArrA.length + " to " + listAsList.size());
        }
    }

    private static void d(File file) {
        try {
            File[] fileArrA = i.a(new File(file, "tmp"), i$a.a);
            if (fileArrA != null && fileArrA.length != 0) {
                LinkedList linkedList = new LinkedList();
                for (File file2 : fileArrA) {
                    if (!Boolean.TRUE.equals(c.get(file2))) {
                        linkedList.add(file2);
                    }
                }
                if (linkedList.isEmpty()) {
                    return;
                }
                cn.jiguang.w.f.c("ReportHistory", "process space=" + e(file) + " tmp[" + linkedList.size() + "]");
                Set<String> setC = c();
                HashMap map = new HashMap();
                d dVarA = d.a(i.a(i.a(file, i$a.a)), setC);
                if (dVarA != null) {
                    map.put(String.valueOf(dVarA.b), dVarA);
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    d dVarA2 = d.a((File) it.next(), setC);
                    if (dVarA2 != null) {
                        String strValueOf = String.valueOf(dVarA2.b);
                        d dVar = (d) map.get(strValueOf);
                        if (dVar == null || !dVar.a(dVarA2, file)) {
                            map.put(strValueOf, dVarA2);
                        }
                    }
                }
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    ((d) it2.next()).a((d) null, file);
                }
            }
        } catch (Throwable th) {
            cn.jiguang.w.f.i("ReportHistory", "processTmp e:" + th);
        }
    }

    private static String e(File file) {
        try {
            File parentFile = file.getParentFile();
            StringBuilder sb = new StringBuilder();
            sb.append(parentFile.getParentFile().getName());
            String str = File.separator;
            sb.append(str);
            sb.append(parentFile.getName());
            sb.append(str);
            sb.append(file.getName());
            return sb.toString();
        } catch (Throwable unused) {
            return file.getAbsolutePath();
        }
    }

    private static void f(Context context) {
        String str;
        try {
            d.set(true);
            File[] fileArrA = i.a(e(context), i$a.b);
            if (fileArrA != null) {
                for (File file : fileArrA) {
                    if (!b()) {
                        int iC = c(context, file);
                        if (iC != 0 && iC != 1) {
                            break;
                        }
                    } else {
                        str = "history, report is Tcp and http Fail";
                    }
                }
            }
            str = "no history, no report";
            cn.jiguang.w.f.c("ReportHistory", str);
            break;
        } catch (Throwable th) {
            try {
                cn.jiguang.w.f.l("ReportHistory", "run upload exception=" + th);
            } finally {
                d.set(false);
            }
        }
    }

    private static String e(Context context) {
        String strE = cn.jiguang.d.a.e(context);
        if (TextUtils.isEmpty(strE)) {
            strE = "0";
        }
        return d(context) + File.separator + strE;
    }

    private static Set<String> c() {
        HashSet hashSet = new HashSet();
        hashSet.add("uid");
        hashSet.add("app_key");
        hashSet.add("sdk_ver");
        hashSet.add("channel");
        hashSet.add("app_version");
        JSONObject jSONObject = new JSONObject();
        ActionManager.getInstance().wrapSdkVersionInfo(jSONObject);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            hashSet.add(itKeys.next());
        }
        return hashSet;
    }

    public static /* synthetic */ void c(Context context) {
        f(context);
    }

    private static int c(Context context, File file) {
        cn.jiguang.w.f.c("ReportHistory", "upload space=" + e(file));
        b(context, file);
        d(file);
        int iA = a(context, file);
        c(file);
        return iA;
    }

    public static void b(Context context) {
        if (d.get()) {
            cn.jiguang.w.f.c("ReportHistory", "isRunning, no need report");
            return;
        }
        a(false);
        if (TextUtils.isEmpty(cn.jiguang.v.d.c(context)) || !context.getPackageName().equals(cn.jiguang.av.a.a(context))) {
            cn.jiguang.au.d.a("NORMAL_TASK", new e$3("ReportHistory#submitReportAll", context));
        } else {
            cn.jiguang.au.d.a("MAJOR_TASK", new e$2("ReportHistory#submitReportAll", context));
        }
    }

    private static void b(File file) {
        if (file != null) {
            c.put(file, Boolean.TRUE);
        }
    }

    private static boolean b() {
        return e;
    }

    public static File a(Context context, String str) {
        return new File(e(context) + str + File.separator + UUID.randomUUID().toString());
    }

    public static File a(Context context, String str, JSONObject jSONObject, boolean z) {
        File fileA = a(context, str);
        if (z) {
            b(fileA);
        }
        i.b(fileA, jSONObject.toString());
        return fileA;
    }

    public static FileFilter a() {
        return new e$1();
    }

    public static void a(Context context) {
        i$a i_a = new i$a(false, true, "jpush_stat_history", 1);
        String strE = cn.jiguang.d.a.e(context);
        File[] fileArrA = i.a(context.getFilesDir(), i_a, a());
        if (fileArrA != null) {
            for (File file : fileArrA) {
                try {
                    i.b(new File(file, "nowrap"));
                    StringBuilder sb = new StringBuilder();
                    sb.append(file.getParent());
                    String str = File.separator;
                    sb.append(str);
                    sb.append(strE);
                    sb.append(str);
                    sb.append(file.getName());
                    File file2 = new File(sb.toString());
                    if (!file2.getParentFile().exists()) {
                        file2.getParentFile().mkdirs();
                    }
                    file.renameTo(file2);
                } catch (Throwable th) {
                    cn.jiguang.w.f.c("updateByAppKey", "e=" + th);
                }
            }
        }
    }

    public static void a(Context context, String... strArr) {
        FileFilter[] fileFilterArr;
        if (strArr == null || strArr.length == 0) {
            fileFilterArr = new FileFilter[1];
        } else {
            fileFilterArr = new FileFilter[strArr.length + 1];
            int i = 0;
            while (i < strArr.length) {
                int i2 = i + 1;
                fileFilterArr[i2] = i$a.a(strArr[i]);
                i = i2;
            }
        }
        fileFilterArr[0] = new i$a(false, true, "jpush_stat_history", 1);
        File[] fileArrA = i.a(context.getFilesDir(), fileFilterArr);
        if (fileArrA != null) {
            for (File file : fileArrA) {
                i.b(file);
            }
        }
    }

    public static void a(File file) {
        if (file != null) {
            c.remove(file);
        }
    }

    public static void a(boolean z) {
        e = z;
    }

    private static synchronized String d(Context context) {
        String str;
        String strReplaceFirst;
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        if (a == null) {
            String strA = cn.jiguang.av.a.a(context);
            if (!TextUtils.isEmpty(strA)) {
                if (strA.equals(context.getPackageName())) {
                    strReplaceFirst = "";
                } else {
                    strReplaceFirst = strA.replaceFirst(context.getPackageName() + ":", "_");
                }
                a = strReplaceFirst;
            }
        }
        if (a != null) {
            str = "jpush_stat_history" + a;
        } else {
            str = "jpush_stat_history";
        }
        File fileC = i.c(str);
        if (fileC != null) {
            String absolutePath = fileC.getAbsolutePath();
            b = absolutePath;
            return absolutePath;
        }
        return "jpush_stat_history" + a;
    }
}
