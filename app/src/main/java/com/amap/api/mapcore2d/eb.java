package com.amap.api.mapcore2d;

import android.content.Context;
import android.text.TextUtils;
import com.iflytek.sparkchain.utils.DataUtil;
import dalvik.system.DexFile;
import java.io.File;
import java.io.FileInputStream;
import java.io.RandomAccessFile;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class eb {
    public static void a(Context context, dt dtVar, da daVar, String str, String str2) throws Throwable {
        eg$a eg_aA;
        RandomAccessFile randomAccessFile;
        FileInputStream fileInputStream = null;
        try {
            String strA = daVar.a();
            eg_aA = eg.b().a(daVar);
            if (eg_aA != null) {
                try {
                    if (eg_aA.a) {
                        synchronized (eg_aA) {
                            eg_aA.wait();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = null;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            eh.a(fileInputStream);
                        } catch (Throwable th3) {
                            th3.printStackTrace();
                        }
                        try {
                            eh.a(randomAccessFile);
                        } catch (Throwable th4) {
                            th4.printStackTrace();
                        }
                        if (eg_aA == null) {
                            throw th2;
                        }
                        try {
                            eg_aA.b = false;
                            throw th2;
                        } catch (Throwable unused) {
                            throw th2;
                        }
                    }
                }
            }
            eg_aA.b = true;
            String strA2 = a(context, strA, daVar.b());
            a(context, dtVar, strA2);
            FileInputStream fileInputStream2 = new FileInputStream(new File(str));
            try {
                fileInputStream2.read(new byte[32]);
                File file = new File(b(context, strA, daVar.b()));
                randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    byte[] bArr = new byte[DataUtil.SIZE_1K];
                    int i = 0;
                    while (true) {
                        int i2 = fileInputStream2.read(bArr);
                        if (i2 <= 0) {
                            break;
                        }
                        if (i2 == 1024) {
                            randomAccessFile.seek(i);
                            randomAccessFile.write(bArr);
                        } else {
                            byte[] bArr2 = new byte[i2];
                            System.arraycopy(bArr, 0, bArr2, 0, i2);
                            randomAccessFile.seek(i);
                            randomAccessFile.write(bArr2);
                        }
                        i += i2;
                    }
                    ee eeVarA = new ee$a(strA2, cx.a(file.getAbsolutePath()), strA, daVar.b(), str2).a("used").a();
                    eb$a.a(dtVar, eeVarA, ee.b(eeVarA.a()));
                    try {
                        eh.a(fileInputStream2);
                    } catch (Throwable th5) {
                        th5.printStackTrace();
                    }
                    try {
                        eh.a(randomAccessFile);
                    } catch (Throwable th6) {
                        th6.printStackTrace();
                    }
                    try {
                        eg_aA.b = false;
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable th7) {
                    th = th7;
                    fileInputStream = fileInputStream2;
                    throw th;
                }
            } catch (Throwable th8) {
                th = th8;
                randomAccessFile = null;
            }
        } catch (Throwable th9) {
            th = th9;
            eg_aA = null;
            randomAccessFile = null;
        }
    }

    public static void b(Context context, String str) {
        dt dtVar = new dt(context, ed.c());
        List<ee> listA = eb$a.a(dtVar, str, "copy");
        eh.a(listA);
        if (listA != null) {
            if (listA.size() > 1) {
                int size = listA.size();
                for (int i = 1; i < size; i++) {
                    c(context, dtVar, listA.get(i).a());
                }
            }
        }
    }

    private static void c(Context context, dt dtVar, String str) {
        File file = new File(a(context, str));
        if (file.exists()) {
            file.delete();
        }
        dtVar.a(ee.b(str), ee.class);
    }

    public static void c(Context context, String str, String str2) {
        try {
            eg.b().a().submit(new eb$1(context, str, str2));
        } catch (Throwable unused) {
        }
    }

    public static String b(Context context, String str, String str2) {
        return a(context, a(context, str, str2));
    }

    public static /* synthetic */ void b(Context context, dt dtVar, String str) {
        c(context, dtVar, str);
    }

    public static String a(Context context, String str, String str2) {
        return cx.b(str + str2 + cu.v(context)) + ".jar";
    }

    public static String a(Context context, String str) {
        return a(context) + File.separator + str;
    }

    public static String a(Context context) {
        return context.getFilesDir().getAbsolutePath() + File.separator + "pngex";
    }

    public static void a(Context context, da daVar) {
        try {
            eg$a eg_aA = eg.b().a(daVar);
            if (eg_aA != null && eg_aA.a) {
                synchronized (eg_aA) {
                    eg_aA.wait();
                }
            }
            eg_aA.b = true;
            String strB = b(context, daVar.a(), daVar.b());
            if (TextUtils.isEmpty(strB)) {
                return;
            }
            File file = new File(strB);
            File parentFile = file.getParentFile();
            if (!file.exists()) {
                if (parentFile == null || !parentFile.exists()) {
                    return;
                }
                c(context, daVar.a(), daVar.b());
                return;
            }
            String strA = a(context, a(file.getName()));
            DexFile dexFileLoadDex = DexFile.loadDex(strB, strA, 0);
            if (dexFileLoadDex != null) {
                dexFileLoadDex.close();
                a(context, file, strA, daVar);
            }
            eg_aA.b = false;
        } catch (Throwable th) {
            eh.a(th, "BaseLoader", "getInstanceByThread()");
        }
    }

    public static void a(Context context, dt dtVar, String str) {
        c(context, dtVar, a(str));
        c(context, dtVar, str);
    }

    public static void a(dt dtVar, Context context, String str) {
        List<ee> listA = eb$a.a(dtVar, str, "used");
        if (listA == null || listA.size() <= 0) {
            return;
        }
        for (ee eeVar : listA) {
            if (eeVar != null && eeVar.c().equals(str)) {
                a(context, dtVar, eeVar.a());
                List listB = dtVar.b(ee.a(str, eeVar.e()), ee.class);
                if (listB != null && listB.size() > 0) {
                    ee eeVar2 = (ee) listB.get(0);
                    eeVar2.c("errorstatus");
                    eb$a.a(dtVar, eeVar2, ee.b(eeVar2.a()));
                    File file = new File(a(context, eeVar2.a()));
                    if (file.exists()) {
                        file.delete();
                    }
                }
            }
        }
    }

    public static String a(String str) {
        return str + ".o";
    }

    public static String a(Context context, dt dtVar, da daVar) {
        List listB = dtVar.b(ee.b(daVar.a(), "copy"), ee.class);
        String strE = null;
        if (listB != null && listB.size() != 0) {
            eh.a((List<ee>) listB);
            for (int i = 0; i < listB.size(); i++) {
                ee eeVar = (ee) listB.get(i);
                if (eh.a(context, dtVar, eeVar.a(), daVar)) {
                    try {
                        a(context, dtVar, daVar, a(context, eeVar.a()), eeVar.e());
                        strE = eeVar.e();
                        break;
                    } catch (Throwable th) {
                        eh.a(th, "FileManager", "loadAvailableD");
                    }
                } else {
                    c(context, dtVar, eeVar.a());
                }
            }
        }
        return strE;
    }

    public static void a(Context context, File file, da daVar) {
        File parentFile = file.getParentFile();
        if (file.exists() || parentFile == null || !parentFile.exists()) {
            return;
        }
        c(context, daVar.a(), daVar.b());
    }

    private static void a(Context context, File file, String str, da daVar) {
        dt dtVar = new dt(context, ed.c());
        ee eeVarA = eb$a.a(dtVar, file.getName());
        String strE = eeVarA != null ? eeVarA.e() : null;
        File file2 = new File(str);
        if (TextUtils.isEmpty(strE) || !file2.exists()) {
            return;
        }
        String strA = cx.a(str);
        String name = file2.getName();
        eb$a.a(dtVar, new ee$a(name, strA, daVar.a(), daVar.b(), strE).a("useod").a(), ee.b(name));
    }
}
