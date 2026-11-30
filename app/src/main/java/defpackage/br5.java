package defpackage;

import android.content.Context;
import android.util.Log;
import com.huawei.hms.framework.common.ContainerUtils;
import com.umeng.analytics.pro.cl;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class br5 {
    public static volatile br5$d a = br5$d.Unknow;
    public static volatile br5$f b = br5$f.Unknow;
    public static volatile String c = "";
    public static volatile String d = "";
    public static volatile long e = -1;
    public static volatile br5$c f = br5$c.Unknow;
    public static volatile long g = -1;
    public static volatile String h = "";
    public static volatile String i = "";
    public static volatile long j = 0;
    public static volatile long k = 0;
    public static volatile boolean l = false;
    public static volatile boolean m = true;

    public static /* synthetic */ String a(long j2) {
        return l(j2);
    }

    public static /* synthetic */ String b(Context context) {
        return t(context);
    }

    public static /* synthetic */ ArrayList c(String str) {
        return m(str);
    }

    public static synchronized cr5 d(Context context, er5 er5Var) {
        boolean z;
        Context context2;
        try {
            if (context == null || er5Var == null) {
                return new cr5(br5$e.IllegalArgument, er5Var);
            }
            if (!l) {
                s(context);
                l = true;
            }
            cr5 cr5Var = null;
            if (b != br5$f.DidShow) {
                if (b == br5$f.Unknow) {
                    cr5Var = new cr5(br5$e.ShowUnknowCode, er5Var);
                } else if (b == br5$f.NotShow) {
                    cr5Var = new cr5(br5$e.ShowNoShowCode, er5Var);
                }
                z = false;
            } else {
                z = true;
            }
            if (z && a != br5$d.DidContain) {
                if (a == br5$d.Unknow) {
                    cr5Var = new cr5(br5$e.InfoUnknowCode, er5Var);
                } else if (a == br5$d.NotContain) {
                    cr5Var = new cr5(br5$e.InfoNotContainCode, er5Var);
                }
                z = false;
            }
            if (z && f != br5$c.DidAgree) {
                if (f == br5$c.Unknow) {
                    cr5Var = new cr5(br5$e.AgreeUnknowCode, er5Var);
                } else if (f == br5$c.NotAgree) {
                    cr5Var = new cr5(br5$e.AgreeNotAgreeCode, er5Var);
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
                    jm5.f().d(new br5$b(m, context2, j2, jSONObject));
                } catch (Throwable unused) {
                    context2 = context;
                }
            } else {
                context2 = context;
                if (m) {
                    jm5.f().d(new br5$a(context2));
                }
            }
            m = false;
            String strJ = tq5.j(context2);
            if (strJ == null || strJ.length() <= 0) {
                cr5Var = new cr5(br5$e.InvaildUserKeyCode, er5Var);
                Log.e(er5Var.a(), String.format("获取apikey失败：\nerrorCode : %d\n原因：%s", Integer.valueOf(cr5Var.a.a()), cr5Var.b));
            }
            if (z) {
                cr5Var = new cr5(br5$e.SuccessCode, er5Var);
            } else {
                Log.e(er5Var.a(), String.format("隐私合规校验失败：\nerrorCode : %d\n原因：%s", Integer.valueOf(cr5Var.a.a()), cr5Var.b));
            }
            return cr5Var;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static /* synthetic */ void e(Context context, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            File file = new File(t(context) + "/" + str);
            if (file.exists()) {
                File file2 = new File(u(context) + "/" + str);
                if (!file2.getParentFile().exists()) {
                    file2.getParentFile().mkdirs();
                }
                file.renameTo(file2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static /* synthetic */ void f(Context context, JSONObject jSONObject, long j2) {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                byte[] bArrN = gk5.n(context, jSONObject.toString().getBytes());
                String strL = l(j2);
                File file = new File(t(context) + "/" + strL);
                if (!file.getParentFile().exists()) {
                    file.getParentFile().mkdirs();
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    fileOutputStream2.write(bArrN);
                    fileOutputStream2.close();
                } catch (Throwable th) {
                    fileOutputStream = fileOutputStream2;
                    th = th;
                    try {
                        th.printStackTrace();
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } catch (Throwable th2) {
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th5.printStackTrace();
        }
    }

    public static synchronized void g(Context context, br5$c br5_c, er5 er5Var) {
        if (context == null || er5Var == null) {
            return;
        }
        try {
            if (!l) {
                s(context);
                l = true;
            }
            if (br5_c != f) {
                f = br5_c;
                h = er5Var.a();
                i = er5Var.e();
                long jCurrentTimeMillis = System.currentTimeMillis();
                g = jCurrentTimeMillis;
                j = jCurrentTimeMillis;
                r(context);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void h(Context context, br5$f br5_f, br5$d br5_d, er5 er5Var) {
        if (context == null || er5Var == null) {
            return;
        }
        try {
            if (!l) {
                s(context);
                l = true;
            }
            Boolean bool = Boolean.FALSE;
            if (br5_f != b) {
                bool = Boolean.TRUE;
                b = br5_f;
            }
            if (br5_d != a) {
                bool = Boolean.TRUE;
                a = br5_d;
            }
            if (bool.booleanValue()) {
                c = er5Var.a();
                d = er5Var.e();
                long jCurrentTimeMillis = System.currentTimeMillis();
                e = jCurrentTimeMillis;
                j = jCurrentTimeMillis;
                r(context);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static void i(Context context, boolean z, er5 er5Var) {
        g(context, z ? br5$c.DidAgree : br5$c.NotAgree, er5Var);
    }

    public static void j(Context context, boolean z, boolean z2, er5 er5Var) {
        h(context, z2 ? br5$f.DidShow : br5$f.NotShow, z ? br5$d.DidContain : br5$d.NotContain, er5Var);
    }

    public static /* synthetic */ boolean k(Context context, JSONObject jSONObject) {
        return p(context, jSONObject);
    }

    public static String l(long j2) {
        return String.format("%d-%s", Long.valueOf(j2), "privacy.data");
    }

    public static ArrayList m(String str) {
        ArrayList arrayList = new ArrayList();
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

    public static /* synthetic */ void n(Context context) {
        String[] strArrSplit;
        try {
            ArrayList arrayListM = m(u(context));
            int size = arrayListM.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayListM.get(i2);
                i2++;
                File file = (File) obj;
                try {
                    String name = file.getName();
                    if (name.endsWith("-privacy.data") && (((strArrSplit = name.split("-")) != null || strArrSplit.length == 2) && Long.parseLong(strArrSplit[0]) > 0)) {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        byte[] bArr = new byte[fileInputStream.available()];
                        fileInputStream.read(bArr);
                        if (p(context, new JSONObject(new String(gk5.q(context, bArr))))) {
                            file.delete();
                        }
                    } else {
                        file.delete();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static /* synthetic */ void o(Context context, String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        try {
            File file = new File(t(context) + "/" + str);
            if (file.exists()) {
                file.delete();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static boolean p(Context context, JSONObject jSONObject) {
        try {
            ck5 ck5Var = new ck5();
            ck5Var.m = context;
            ck5Var.l = jSONObject;
            new al5();
            gl5 gl5VarC = al5.c(ck5Var);
            if (gl5VarC != null) {
                JSONObject jSONObject2 = new JSONObject(fr5.f(gl5VarC.a));
                if (jSONObject2.has(cl.i) && jSONObject2.getInt(cl.i) == 1) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static /* synthetic */ void q(Context context) {
        r(context);
    }

    public static synchronized void r(Context context) {
        if (context == null) {
            return;
        }
        if (!l) {
            s(context);
            l = true;
        }
        try {
            gk5.e(context, "AMap.privacy.data", "AMap.privacy.data", String.format("%d&%d&%d&%s&%s&%d&%d&%s&%s&%d&%d", Integer.valueOf(a.a()), Integer.valueOf(b.a()), Long.valueOf(e), c, d, Integer.valueOf(f.a()), Long.valueOf(g), h, i, Long.valueOf(j), Long.valueOf(k)));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void s(Context context) {
        String strD;
        if (context == null) {
            return;
        }
        try {
            strD = gk5.d(context, "AMap.privacy.data", "AMap.privacy.data");
        } catch (Throwable th) {
            th.printStackTrace();
            strD = null;
        }
        if (strD == null) {
            return;
        }
        String[] strArrSplit = strD.split(ContainerUtils.FIELD_DELIMITER);
        if (strArrSplit.length != 11) {
            return;
        }
        try {
            a = br5$d.a(Integer.parseInt(strArrSplit[0]));
            b = br5$f.a(Integer.parseInt(strArrSplit[1]));
            e = Long.parseLong(strArrSplit[2]);
            d = strArrSplit[3];
            d = strArrSplit[4];
            f = br5$c.a(Integer.parseInt(strArrSplit[5]));
            g = Long.parseLong(strArrSplit[6]);
            h = strArrSplit[7];
            i = strArrSplit[8];
            j = Long.parseLong(strArrSplit[9]);
            k = Long.parseLong(strArrSplit[10]);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static String t(Context context) {
        return context.getFilesDir().getAbsolutePath() + "/AMap/Privacy/Upload";
    }

    public static String u(Context context) {
        return context.getFilesDir().getAbsolutePath() + "/AMap/Privacy/Reload";
    }
}
