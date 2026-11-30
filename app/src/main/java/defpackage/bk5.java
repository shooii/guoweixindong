package defpackage;

import android.content.Context;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class bk5 {
    public static WeakReference a = null;
    public static boolean b = true;
    public static WeakReference c = null;
    public static WeakReference d = null;
    public static String[] e = new String[10];
    public static int f = 0;
    public static boolean g = false;
    public static int h;
    public static er5 i;

    /* JADX WARN: Code duplicated, block: B:106:0x00b2 A[EXC_TOP_SPLITTER, PHI: r4
  0x00b2: PHI (r4v4 java.io.FileInputStream) = 
  (r4v2 java.io.FileInputStream)
  (r4v3 java.io.FileInputStream)
  (r4v7 java.io.FileInputStream)
  (r4v7 java.io.FileInputStream)
 binds: [B:65:0x00cd, B:85:0x00f2, B:51:0x00af, B:48:0x00aa] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fe A[RETURN] */
    public static String a(List list) {
        yk5 yk5Var;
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
                yk5Var = new yk5(fileInputStream, vk5.p);
                boolean z = false;
                while (true) {
                    try {
                        String strTrim = yk5Var.a().trim();
                        if (strTrim.contains("pid")) {
                            while (!strTrim.startsWith("\"main\"")) {
                                strTrim = yk5Var.a();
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
                                ak5.l(th, "alg", "aDa");
                            }
                            int i3 = h;
                            if (i3 == 5) {
                                break;
                            }
                            if (g) {
                                h = i3 + 1;
                            } else {
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    er5 er5Var = (er5) it.next();
                                    boolean zH = yj5.h(er5Var.i(), strTrim);
                                    g = zH;
                                    if (zH) {
                                        i = er5Var;
                                        break;
                                    }
                                }
                            }
                        }
                    } catch (EOFException unused) {
                        break;
                    } catch (FileNotFoundException unused2) {
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            ak5.l(th, "alg", "getA");
                            if (yk5Var != null) {
                                try {
                                    yk5Var.close();
                                } catch (Throwable th3) {
                                    ak5.l(th3, "alg", "getA");
                                }
                            }
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            if (g) {
                                return j();
                            }
                            return null;
                        } catch (Throwable th4) {
                            if (yk5Var != null) {
                                try {
                                    yk5Var.close();
                                } catch (Throwable th5) {
                                    ak5.l(th5, "alg", "getA");
                                }
                            }
                            if (fileInputStream == null) {
                                throw th4;
                            }
                            try {
                                fileInputStream.close();
                                throw th4;
                            } catch (Throwable th6) {
                                ak5.l(th6, "alg", "getA");
                                throw th4;
                            }
                        }
                    }
                }
                try {
                    yk5Var.close();
                } catch (Throwable th7) {
                    ak5.l(th7, "alg", "getA");
                }
            } catch (FileNotFoundException unused3) {
                yk5Var = null;
            } catch (Throwable th8) {
                th = th8;
                yk5Var = null;
            }
            try {
                fileInputStream.close();
            } catch (Throwable th9) {
                ak5.l(th9, "alg", "getA");
            }
            if (g) {
                return j();
            }
            return null;
        } catch (FileNotFoundException unused4) {
            yk5Var = null;
            fileInputStream = null;
        } catch (Throwable th10) {
            th = th10;
            yk5Var = null;
            fileInputStream = null;
        }
        if (yk5Var != null) {
            try {
                yk5Var.close();
            } catch (Throwable th11) {
                ak5.l(th11, "alg", "getA");
            }
        }
        if (fileInputStream != null) {
            fileInputStream.close();
        }
        if (g) {
            return j();
        }
        return null;
    }

    public static /* synthetic */ WeakReference b() {
        return a;
    }

    public static er5 c(String str) {
        List<er5> listB = yj5.b();
        if (listB == null) {
            listB = new ArrayList();
        }
        if (str != null && !"".equals(str)) {
            for (er5 er5Var : listB) {
                if (yj5.f(er5Var.i(), str)) {
                    return er5Var;
                }
            }
            if (str.contains("com.amap.api.col")) {
                try {
                    return fr5.h();
                } catch (sq5 e2) {
                    e2.printStackTrace();
                }
            }
            if (str.contains("com.amap.co") || str.contains("com.amap.opensdk.co") || str.contains("com.amap.location")) {
                try {
                    er5 er5VarQ = fr5.q();
                    er5VarQ.c(true);
                    return er5VarQ;
                } catch (sq5 e3) {
                    e3.printStackTrace();
                }
            }
        }
        return null;
    }

    public static void d(Context context) {
        String strA;
        er5 er5Var;
        List listB = yj5.b();
        if (listB == null || listB.size() == 0 || (strA = a(listB)) == null || "".equals(strA) || (er5Var = i) == null) {
            return;
        }
        g(context, er5Var, 2, "ANR", strA);
    }

    public static void e(Context context, gm5 gm5Var, String str) {
        jm5.f().d(new bk5$a(context, str, gm5Var));
    }

    public static void f(Context context, Throwable th, int i2, String str, String str2) {
        String strD = fr5.d(th);
        er5 er5VarC = c(strD);
        if (i(er5VarC)) {
            String strReplaceAll = strD.replaceAll("\n", "<br/>");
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
            g(context, er5VarC, i2, string, sb.toString());
        }
    }

    public static void g(Context context, er5 er5Var, int i2, String str, String str2) {
        String str3;
        String strB = pl5.b();
        String strC = pl5.c(context, er5Var);
        tq5.a(context);
        String strD = pl5.d(strC, strB, i2, str, str2);
        if (strD == null || "".equals(strD)) {
            return;
        }
        String strD2 = ar5.d(str2);
        if (i2 == 1) {
            str3 = yj5.b;
        } else if (i2 == 2) {
            str3 = yj5.d;
        } else if (i2 != 0) {
            return;
        } else {
            str3 = yj5.c;
        }
        String str4 = str3;
        hl5 hl5VarA = pl5.a(a);
        pl5.e(context, hl5VarA, str4, 1000, 4096000, SdkVersion.MINI_VERSION);
        if (hl5VarA.e == null) {
            hl5VarA.e = new mk5(new nk5(new pk5(new qk5())));
        }
        try {
            il5.c(strD2, fr5.n(strD.replaceAll("\n", "<br/>")), hl5VarA);
        } catch (Throwable unused) {
        }
    }

    public static void h(er5 er5Var, Context context, String str, String str2) {
        if (!i(er5Var) || str == null || "".equals(str)) {
            return;
        }
        g(context, er5Var, 1, str, str2);
    }

    public static boolean i(er5 er5Var) {
        return er5Var != null && er5Var.h();
    }

    public static String j() {
        StringBuilder sb = new StringBuilder();
        try {
            for (int i2 = f; i2 < 10 && i2 <= 9; i2++) {
                sb.append(e[i2]);
            }
            for (int i3 = 0; i3 < f; i3++) {
                sb.append(e[i3]);
            }
        } catch (Throwable th) {
            ak5.l(th, "alg", "gLI");
        }
        return sb.toString();
    }

    public static void k(Context context) {
        em5 em5Var = new em5(b);
        b = false;
        e(context, em5Var, yj5.c);
    }

    public static void l(Context context) {
        WeakReference weakReference = c;
        if (weakReference == null || weakReference.get() == null) {
            c = new WeakReference(new fm5(context, 3600000, "hKey", new hm5(context)));
        }
        e(context, (gm5) c.get(), yj5.d);
    }

    public static void m(Context context) {
        WeakReference weakReference = d;
        if (weakReference == null || weakReference.get() == null) {
            d = new WeakReference(new fm5(context, 3600000, "gKey", new hm5(context)));
        }
        e(context, (gm5) d.get(), yj5.b);
    }
}
