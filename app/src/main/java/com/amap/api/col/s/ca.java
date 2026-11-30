package com.amap.api.col.s;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class ca {
    private static volatile ca$b a = ca$b.Unknow;
    private static volatile ca$d b = ca$d.Unknow;
    private static volatile String c = "";
    private static volatile String d = "";
    private static volatile long e = -1;
    private static volatile ca$a f = ca$a.Unknow;
    private static volatile long g = -1;
    private static volatile String h = "";
    private static volatile String i = "";
    private static volatile long j = 0;
    private static volatile long k = 0;
    private static volatile boolean l = false;
    private static volatile boolean m = true;

    public static synchronized cb a(Context context, cc ccVar) {
        boolean z;
        Context context2;
        try {
            if (context == null || ccVar == null) {
                return new cb(ca$c.IllegalArgument, ccVar);
            }
            if (!l) {
                e(context);
                l = true;
            }
            cb cbVar = null;
            if (b != ca$d.DidShow) {
                if (b == ca$d.Unknow) {
                    cbVar = new cb(ca$c.ShowUnknowCode, ccVar);
                } else if (b == ca$d.NotShow) {
                    cbVar = new cb(ca$c.ShowNoShowCode, ccVar);
                }
                z = false;
            } else {
                z = true;
            }
            if (z && a != ca$b.DidContain) {
                if (a == ca$b.Unknow) {
                    cbVar = new cb(ca$c.InfoUnknowCode, ccVar);
                } else if (a == ca$b.NotContain) {
                    cbVar = new cb(ca$c.InfoNotContainCode, ccVar);
                }
                z = false;
            }
            if (z && f != ca$a.DidAgree) {
                if (f == ca$a.Unknow) {
                    cbVar = new cb(ca$c.AgreeUnknowCode, ccVar);
                } else if (f == ca$a.NotAgree) {
                    cbVar = new cb(ca$c.AgreeNotAgreeCode, ccVar);
                }
                z = false;
            }
            if (k != j) {
                long j2 = j;
                k = j;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("privacyInfo", a.a());
                    jSONObject.put("privacyShow", b.a());
                    jSONObject.put("showTime", e);
                    jSONObject.put("show2SDK", c);
                    jSONObject.put("show2SDKVer", d);
                    jSONObject.put("privacyAgree", f.a());
                    jSONObject.put("agreeTime", g);
                    jSONObject.put("agree2SDK", h);
                    jSONObject.put("agree2SDKVer", i);
                    context2 = context;
                    ek.a().b(new ca$2(m, context2, j2, jSONObject));
                } catch (Throwable unused) {
                    context2 = context;
                }
            } else {
                context2 = context;
                if (m) {
                    ek.a().b(new ca$1(context2));
                }
            }
            m = false;
            String strF = br.f(context2);
            if (strF == null || strF.length() <= 0) {
                cbVar = new cb(ca$c.InvaildUserKeyCode, ccVar);
                Log.e(ccVar.b(), String.format("获取apikey失败：\nerrorCode : %d\n原因：%s", Integer.valueOf(cbVar.a.a()), cbVar.b));
            }
            if (z) {
                cbVar = new cb(ca$c.SuccessCode, ccVar);
            } else {
                Log.e(ccVar.b(), String.format("隐私合规校验失败：\nerrorCode : %d\n原因：%s", Integer.valueOf(cbVar.a.a()), cbVar.b));
            }
            return cbVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ void b(Context context) {
        try {
            ArrayList<File> arrayListB = b(g(context));
            int size = arrayListB.size();
            int i2 = 0;
            while (i2 < size) {
                File file = arrayListB.get(i2);
                i2++;
                File file2 = file;
                try {
                    String name = file2.getName();
                    if (name.endsWith("-privacy.data")) {
                        String[] strArrSplit = name.split("-");
                        if (strArrSplit == null && strArrSplit.length != 2) {
                            file2.delete();
                        } else if (Long.parseLong(strArrSplit[0]) <= 0) {
                            file2.delete();
                        } else {
                            FileInputStream fileInputStream = new FileInputStream(file2);
                            byte[] bArr = new byte[fileInputStream.available()];
                            fileInputStream.read(bArr);
                            if (b(context, new JSONObject(new String(cv.b(context, bArr))))) {
                                file2.delete();
                            }
                        }
                    } else {
                        file2.delete();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static /* synthetic */ void c(Context context) {
        d(context);
    }

    private static synchronized void d(Context context) {
        if (context == null) {
            return;
        }
        if (!l) {
            e(context);
            l = true;
        }
        try {
            cv.a(context, "AMap.privacy.data", "AMap.privacy.data", String.format("%d&%d&%d&%s&%s&%d&%d&%s&%s&%d&%d", Integer.valueOf(a.a()), Integer.valueOf(b.a()), Long.valueOf(e), c, d, Integer.valueOf(f.a()), Long.valueOf(g), h, i, Long.valueOf(j), Long.valueOf(k)));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static void e(Context context) {
        String strA;
        if (context == null) {
            return;
        }
        try {
            strA = cv.a(context, "AMap.privacy.data", "AMap.privacy.data");
        } catch (Throwable th) {
            th.printStackTrace();
            strA = null;
        }
        if (strA == null) {
            return;
        }
        String[] strArrSplit = strA.split("&");
        if (strArrSplit.length != 11) {
            return;
        }
        try {
            a = ca$b.a(Integer.parseInt(strArrSplit[0]));
            b = ca$d.a(Integer.parseInt(strArrSplit[1]));
            e = Long.parseLong(strArrSplit[2]);
            d = strArrSplit[3];
            d = strArrSplit[4];
            f = ca$a.a(Integer.parseInt(strArrSplit[5]));
            g = Long.parseLong(strArrSplit[6]);
            h = strArrSplit[7];
            i = strArrSplit[8];
            j = Long.parseLong(strArrSplit[9]);
            k = Long.parseLong(strArrSplit[10]);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private static String f(Context context) {
        return context.getFilesDir().getAbsolutePath() + "/AMap/Privacy/Upload";
    }

    private static String g(Context context) {
        return context.getFilesDir().getAbsolutePath() + "/AMap/Privacy/Reload";
    }

    private static String b(long j2) {
        return String.format("%d-%s", Long.valueOf(j2), "privacy.data");
    }

    private static ArrayList<File> b(String str) {
        ArrayList<File> arrayList = new ArrayList<>();
        if (str != null && str.length() != 0) {
            File file = new File(str);
            if (file.exists()) {
                File[] fileArrListFiles = file.listFiles();
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        arrayList.add(file2);
                    }
                }
            }
        }
        return arrayList;
    }

    private static boolean b(Context context, JSONObject jSONObject) throws JSONException, bq {
        try {
            cu cuVar = new cu();
            cuVar.b = context;
            cuVar.a = jSONObject;
            new dg();
            dn dnVarA = dg.a(cuVar);
            if (dnVarA != null) {
                JSONObject jSONObject2 = new JSONObject(cd.a(dnVarA.a));
                if (jSONObject2.has("status") && jSONObject2.getInt("status") == 1) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static /* synthetic */ void b(Context context, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            File file = new File(f(context) + "/" + str);
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static /* synthetic */ String a(Context context) {
        return f(context);
    }

    public static /* synthetic */ ArrayList a(String str) {
        return b(str);
    }

    public static /* synthetic */ boolean a(Context context, JSONObject jSONObject) throws JSONException, bq {
        return b(context, jSONObject);
    }

    public static void a(Context context, boolean z, boolean z2, cc ccVar) {
        ca$d ca_d;
        ca$b ca_b;
        if (z2) {
            ca_d = ca$d.DidShow;
        } else {
            ca_d = ca$d.NotShow;
        }
        if (z) {
            ca_b = ca$b.DidContain;
        } else {
            ca_b = ca$b.NotContain;
        }
        a(context, ca_d, ca_b, ccVar);
    }

    private static synchronized void a(Context context, ca$d ca_d, ca$b ca_b, cc ccVar) {
        if (context == null || ccVar == null) {
            return;
        }
        try {
            if (!l) {
                e(context);
                l = true;
            }
            Boolean bool = Boolean.FALSE;
            if (ca_d != b) {
                bool = Boolean.TRUE;
                b = ca_d;
            }
            if (ca_b != a) {
                bool = Boolean.TRUE;
                a = ca_b;
            }
            if (bool.booleanValue()) {
                c = ccVar.b();
                d = ccVar.c();
                long jCurrentTimeMillis = System.currentTimeMillis();
                e = jCurrentTimeMillis;
                j = jCurrentTimeMillis;
                d(context);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void a(Context context, boolean z, cc ccVar) {
        ca$a ca_a;
        if (z) {
            ca_a = ca$a.DidAgree;
        } else {
            ca_a = ca$a.NotAgree;
        }
        a(context, ca_a, ccVar);
    }

    private static synchronized void a(Context context, ca$a ca_a, cc ccVar) {
        if (context == null || ccVar == null) {
            return;
        }
        try {
            if (!l) {
                e(context);
                l = true;
            }
            if (ca_a != f) {
                f = ca_a;
                h = ccVar.b();
                i = ccVar.c();
                long jCurrentTimeMillis = System.currentTimeMillis();
                g = jCurrentTimeMillis;
                j = jCurrentTimeMillis;
                d(context);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ String a(long j2) {
        return b(j2);
    }

    public static /* synthetic */ void a(Context context, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            File file = new File(f(context) + "/" + str);
            if (file.exists()) {
                File file2 = new File(g(context) + "/" + str);
                if (!file2.getParentFile().exists()) {
                    file2.getParentFile().mkdirs();
                }
                file.renameTo(file2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static /* synthetic */ void a(Context context, JSONObject jSONObject, long j2) throws IOException {
        FileOutputStream fileOutputStream = null;
        try {
            byte[] bArrA = cv.a(context, jSONObject.toString().getBytes());
            String strB = b(j2);
            File file = new File(f(context) + "/" + strB);
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                fileOutputStream2.write(bArrA);
                try {
                    fileOutputStream2.close();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            } catch (Throwable th2) {
                fileOutputStream = fileOutputStream2;
                th = th2;
                try {
                    th.printStackTrace();
                } finally {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
