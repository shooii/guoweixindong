package com.amap.api.col.s;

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
public class ct {
    private static WeakReference<Cdo> a = null;
    private static boolean b = true;
    private static WeakReference<eh> c = null;
    private static WeakReference<eh> d = null;
    private static String[] e = new String[10];
    private static int f = 0;
    private static boolean g = false;
    private static int h;
    private static cc i;

    /* JADX WARN: Code duplicated, block: B:106:0x00b2 A[EXC_TOP_SPLITTER, PHI: r4
  0x00b2: PHI (r4v4 java.io.FileInputStream) = 
  (r4v2 java.io.FileInputStream)
  (r4v3 java.io.FileInputStream)
  (r4v7 java.io.FileInputStream)
  (r4v7 java.io.FileInputStream)
 binds: [B:65:0x00cd, B:85:0x00f2, B:51:0x00af, B:48:0x00aa] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fe A[RETURN] */
    private static String a(List<cc> list) {
        de deVar;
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
                deVar = new de(fileInputStream, dd.b);
                boolean z = false;
                while (true) {
                    try {
                        String strTrim = deVar.a().trim();
                        if (strTrim.contains("pid")) {
                            while (!strTrim.startsWith("\"main\"")) {
                                strTrim = deVar.a();
                            }
                            z = true;
                        }
                        if (strTrim.equals("") && z) {
                            break;
                        }
                        if (z) {
                            try {
                                int i2 = f;
                                if (i2 > 9) {
                                    f = 0;
                                    i2 = 0;
                                }
                                e[i2] = strTrim;
                                f = i2 + 1;
                            } catch (Throwable th) {
                                cs.c(th, "alg", "aDa");
                            }
                            int i3 = h;
                            if (i3 == 5) {
                                break;
                            }
                            if (!g) {
                                for (cc ccVar : list) {
                                    boolean zB = cq.b(ccVar.g(), strTrim);
                                    g = zB;
                                    if (zB) {
                                        i = ccVar;
                                        break;
                                    }
                                }
                            } else {
                                h = i3 + 1;
                            }
                        }
                    } catch (EOFException unused) {
                        break;
                    } catch (FileNotFoundException unused2) {
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            cs.c(th, "alg", "getA");
                            if (deVar != null) {
                                try {
                                    deVar.close();
                                } catch (Throwable th3) {
                                    cs.c(th3, "alg", "getA");
                                }
                            }
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            if (g) {
                                return b();
                            }
                            return null;
                        } catch (Throwable th4) {
                            if (deVar != null) {
                                try {
                                    deVar.close();
                                } catch (Throwable th5) {
                                    cs.c(th5, "alg", "getA");
                                }
                            }
                            if (fileInputStream == null) {
                                throw th4;
                            }
                            try {
                                fileInputStream.close();
                                throw th4;
                            } catch (Throwable th6) {
                                cs.c(th6, "alg", "getA");
                                throw th4;
                            }
                        }
                    }
                }
                try {
                    deVar.close();
                } catch (Throwable th7) {
                    cs.c(th7, "alg", "getA");
                }
            } catch (FileNotFoundException unused3) {
                deVar = null;
            } catch (Throwable th8) {
                th = th8;
                deVar = null;
            }
            try {
                fileInputStream.close();
            } catch (Throwable th9) {
                cs.c(th9, "alg", "getA");
            }
            if (g) {
                return b();
            }
            return null;
        } catch (FileNotFoundException unused4) {
            deVar = null;
            fileInputStream = null;
        } catch (Throwable th10) {
            th = th10;
            deVar = null;
            fileInputStream = null;
        }
        if (deVar != null) {
            try {
                deVar.close();
            } catch (Throwable th11) {
                cs.c(th11, "alg", "getA");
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
            cs.c(th, "alg", "gLI");
        }
        return sb.toString();
    }

    public static void c(Context context) {
        WeakReference<eh> weakReference = c;
        if (weakReference == null || weakReference.get() == null) {
            c = new WeakReference<>(new eg(context, 3600000, "hKey", new ei(context)));
        }
        a(context, c.get(), cq.d);
    }

    public static void d(Context context) {
        WeakReference<eh> weakReference = d;
        if (weakReference == null || weakReference.get() == null) {
            d = new WeakReference<>(new eg(context, 3600000, "gKey", new ei(context)));
        }
        a(context, d.get(), cq.b);
    }

    public static void b(Context context) {
        ef efVar = new ef(b);
        b = false;
        a(context, efVar, cq.c);
    }

    private static boolean a(cc ccVar) {
        return ccVar != null && ccVar.f();
    }

    private static void a(Context context, cc ccVar, int i2, String str, String str2) {
        String str3;
        String strA = du.a();
        String strA2 = du.a(context, ccVar);
        br.a(context);
        String strA3 = du.a(strA2, strA, i2, str, str2);
        if (strA3 == null || "".equals(strA3)) {
            return;
        }
        String strB = bz.b(str2);
        if (i2 == 1) {
            str3 = cq.b;
        } else if (i2 == 2) {
            str3 = cq.d;
        } else if (i2 != 0) {
            return;
        } else {
            str3 = cq.c;
        }
        String str4 = str3;
        Cdo cdoA = du.a(a);
        du.a(context, cdoA, str4, 1000, 4096000, WakedResultReceiver.CONTEXT_KEY);
        if (cdoA.e == null) {
            cdoA.e = new cx(new cy(new da(new db())));
        }
        try {
            dp.a(strB, cd.a(strA3.replaceAll("\n", "<br/>")), cdoA);
        } catch (Throwable unused) {
        }
    }

    public static void a(Context context) {
        String strA;
        cc ccVar;
        List<cc> listA = cq.a();
        if (listA == null || listA.size() == 0 || (strA = a(listA)) == null || "".equals(strA) || (ccVar = i) == null) {
            return;
        }
        a(context, ccVar, 2, "ANR", strA);
    }

    public static void a(Context context, Throwable th, int i2, String str, String str2) {
        String strA = cd.a(th);
        cc ccVarA = a(strA);
        if (a(ccVarA)) {
            String strReplaceAll = strA.replaceAll("\n", "<br/>");
            String string = th.toString();
            if (string == null || "".equals(string)) {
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
            a(context, ccVarA, i2, string, sb.toString());
        }
    }

    public static void a(cc ccVar, Context context, String str, String str2) {
        if (!a(ccVar) || str == null || "".equals(str)) {
            return;
        }
        a(context, ccVar, 1, str, str2);
    }

    private static void a(Context context, eh ehVar, String str) {
        ek.a().b(new ct$1(context, str, ehVar));
    }

    private static cc a(String str) {
        List<cc> listA = cq.a();
        if (listA == null) {
            listA = new ArrayList();
        }
        if (str != null && !"".equals(str)) {
            for (cc ccVar : listA) {
                if (cq.a(ccVar.g(), str)) {
                    return ccVar;
                }
            }
            if (str.contains("com.amap.api.col")) {
                try {
                    return cd.a();
                } catch (bq e2) {
                    e2.printStackTrace();
                }
            }
            if (str.contains("com.amap.co") || str.contains("com.amap.opensdk.co") || str.contains("com.amap.location")) {
                try {
                    cc ccVarB = cd.b();
                    ccVarB.a();
                    return ccVarB;
                } catch (bq e3) {
                    e3.printStackTrace();
                }
            }
        }
        return null;
    }

    public static /* synthetic */ WeakReference a() {
        return a;
    }
}
