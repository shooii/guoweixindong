package com.amap.api.mapcore2d;

import android.content.Context;
import cn.jpush.android.service.WakedResultReceiver;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dp {
    private static WeakReference<fa> a = null;
    private static boolean b = true;
    private static WeakReference<fu> c = null;
    private static WeakReference<fu> d = null;
    private static String[] e = new String[10];
    private static int f = 0;
    private static boolean g = false;
    private static int h;
    private static da i;

    /* JADX WARN: Code duplicated, block: B:81:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:86:0x009c A[EXC_TOP_SPLITTER, PHI: r4
  0x009c: PHI (r4v4 java.io.FileInputStream) = 
  (r4v2 java.io.FileInputStream)
  (r4v3 java.io.FileInputStream)
  (r4v7 java.io.FileInputStream)
  (r4v7 java.io.FileInputStream)
 binds: [B:58:0x00b9, B:77:0x00dc, B:44:0x0099, B:41:0x0094] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public static String a(List<da> list) {
        eo eoVar;
        FileInputStream fileInputStream;
        try {
            File file = new File("/data/anr/traces.txt");
            if (!file.exists()) {
                return null;
            }
            fileInputStream = new FileInputStream(file);
            try {
                int iAvailable = fileInputStream.available();
                if (iAvailable > 1024000) {
                    fileInputStream.skip(iAvailable - 1024000);
                }
                eoVar = new eo(fileInputStream, ep.a);
                boolean z = false;
                while (true) {
                    try {
                        String strTrim = eoVar.a().trim();
                        if (strTrim.contains("pid")) {
                            while (!strTrim.startsWith("\"main\"")) {
                                strTrim = eoVar.a();
                            }
                            z = true;
                        }
                        if (strTrim.equals("") && z) {
                            break;
                        }
                        if (z) {
                            a(strTrim);
                            int i2 = h;
                            if (i2 == 5) {
                                break;
                            }
                            if (!g) {
                                for (da daVar : list) {
                                    boolean zB = dm.b(daVar.g(), strTrim);
                                    g = zB;
                                    if (zB) {
                                        i = daVar;
                                        break;
                                    }
                                }
                            } else {
                                h = i2 + 1;
                            }
                        }
                    } catch (EOFException unused) {
                    } catch (FileNotFoundException unused2) {
                    } catch (Throwable th) {
                        th = th;
                        try {
                            Cdo.c(th, "alg", "getA");
                            if (eoVar != null) {
                                try {
                                    eoVar.close();
                                } catch (Throwable th2) {
                                    Cdo.c(th2, "alg", "getA");
                                }
                            }
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            if (g) {
                                return b();
                            }
                            return null;
                        } catch (Throwable th3) {
                            if (eoVar != null) {
                                try {
                                    eoVar.close();
                                } catch (Throwable th4) {
                                    Cdo.c(th4, "alg", "getA");
                                }
                            }
                            if (fileInputStream == null) {
                                throw th3;
                            }
                            try {
                                fileInputStream.close();
                                throw th3;
                            } catch (Throwable th5) {
                                Cdo.c(th5, "alg", "getA");
                                throw th3;
                            }
                        }
                    }
                }
                try {
                    eoVar.close();
                } catch (Throwable th6) {
                    Cdo.c(th6, "alg", "getA");
                }
            } catch (FileNotFoundException unused3) {
                eoVar = null;
            } catch (Throwable th7) {
                th = th7;
                eoVar = null;
            }
            try {
                fileInputStream.close();
            } catch (Throwable th8) {
                Cdo.c(th8, "alg", "getA");
            }
            if (g) {
                return b();
            }
            return null;
        } catch (FileNotFoundException unused4) {
            eoVar = null;
            fileInputStream = null;
        } catch (Throwable th9) {
            th = th9;
            eoVar = null;
            fileInputStream = null;
        }
        if (eoVar != null) {
            try {
                eoVar.close();
            } catch (Throwable th10) {
                Cdo.c(th10, "alg", "getA");
            }
        }
        if (fileInputStream != null) {
            fileInputStream.close();
        }
        if (g) {
            return b();
        }
        return null;
    }

    private static String b() {
        StringBuilder sb = new StringBuilder();
        try {
            for (int i2 = f; i2 < 10 && i2 <= 9; i2++) {
                sb.append(e[i2]);
            }
            for (int i3 = 0; i3 < f; i3++) {
                sb.append(e[i3]);
            }
        } catch (Throwable th) {
            Cdo.c(th, "alg", "gLI");
        }
        return sb.toString();
    }

    public static void c(Context context) {
        WeakReference<fu> weakReference = c;
        if (weakReference == null || weakReference.get() == null) {
            c = new WeakReference<>(new ft(context, 3600000, "hKey", new fv(context, false)));
        }
        a(context, c.get(), dm.d);
    }

    public static void d(Context context) {
        WeakReference<fu> weakReference = d;
        if (weakReference == null || weakReference.get() == null) {
            d = new WeakReference<>(new ft(context, 3600000, "gKey", new fv(context, false)));
        }
        a(context, d.get(), dm.b);
    }

    public static void b(Context context) {
        fs fsVar = new fs(b);
        b = false;
        a(context, fsVar, dm.c);
    }

    public static void b(da daVar, Context context, String str, String str2) {
        if (!a(daVar) || str == null || "".equals(str)) {
            return;
        }
        a(context, daVar, 1, str, str2);
    }

    private static boolean a(da daVar) {
        return daVar != null && daVar.f();
    }

    private static void a(Context context, da daVar, int i2, String str, String str2) {
        String str3;
        String strA = fh.a();
        String strA2 = fh.a(cq.a(context), fh.a(context, daVar), strA, i2, str, str2);
        if (strA2 == null || "".equals(strA2)) {
            return;
        }
        String strC = cx.c(str2);
        if (i2 == 1) {
            str3 = dm.b;
        } else if (i2 == 2) {
            str3 = dm.d;
        } else if (i2 != 0) {
            return;
        } else {
            str3 = dm.c;
        }
        a(context, strC, str3, strA2);
    }

    public static void a(Context context) {
        String strA;
        da daVar;
        List<da> listC = dm.c(context);
        if (listC == null || listC.size() == 0 || (strA = a(listC)) == null || "".equals(strA) || (daVar = i) == null) {
            return;
        }
        a(context, daVar, 2, "ANR", strA);
    }

    public static void a(Context context, Throwable th, int i2, String str, String str2) {
        String strA = db.a(th);
        da daVarA = a(context, strA);
        if (a(daVarA)) {
            String strReplaceAll = strA.replaceAll("\n", "<br/>");
            String strA2 = a(th);
            if (strA2 == null || "".equals(strA2)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            if (str != null) {
                sb.append("class:");
                sb.append(str);
            }
            if (str2 != null) {
                sb.append(" method:");
                sb.append(str2);
                sb.append("$<br/>");
            }
            sb.append(strReplaceAll);
            a(context, daVarA, i2, strA2, sb.toString());
        }
    }

    public static void a(da daVar, Context context, String str, String str2) {
        if (!a(daVar) || str == null || "".equals(str)) {
            return;
        }
        a(context, daVar, 0, str, str2);
    }

    private static void a(Context context, String str, String str2, String str3) {
        fa faVarA = fh.a(a);
        fh.a(context, faVarA, str2, 1000, 40960, WakedResultReceiver.CONTEXT_KEY);
        if (faVarA.e == null) {
            faVarA.e = new dd(new de(new dg(new di())));
        }
        try {
            fb.a(str, db.a(str3.replaceAll("\n", "<br/>")), faVarA);
        } catch (Throwable unused) {
        }
    }

    private static void a(Context context, fu fuVar, String str) {
        Cdo.d().submit(new dp$1(context, str, fuVar));
    }

    public static da a(Context context, String str) {
        List<da> listC = dm.c(context);
        if (listC == null) {
            listC = new ArrayList();
        }
        if (str != null && !"".equals(str)) {
            for (da daVar : listC) {
                if (dm.a(daVar.g(), str)) {
                    return daVar;
                }
            }
            if (str.contains("com.amap.api.col")) {
                try {
                    return db.a();
                } catch (cp e2) {
                    e2.printStackTrace();
                }
            }
            if (str.contains("com.amap.co") || str.contains("com.amap.opensdk.co") || str.contains("com.amap.location")) {
                try {
                    da daVarB = db.b();
                    daVarB.a(true);
                    return daVarB;
                } catch (cp e3) {
                    e3.printStackTrace();
                }
            }
        }
        return null;
    }

    private static String a(Throwable th) {
        return th.toString();
    }

    public static /* synthetic */ WeakReference a() {
        return a;
    }

    private static void a(String str) {
        try {
            int i2 = f;
            if (i2 > 9) {
                i2 = 0;
                f = 0;
            }
            e[i2] = str;
            f = i2 + 1;
        } catch (Throwable th) {
            Cdo.c(th, "alg", "aDa");
        }
    }
}
