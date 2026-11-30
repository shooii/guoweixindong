package cn.jiguang.dy;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.u.e;
import cn.jiguang.u.g;
import cn.jiguang.u.i;
import java.io.File;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private static Map<Integer, String> a = new ConcurrentHashMap();
    public static final /* synthetic */ int b = 0;

    private b() {
    }

    public static Object a(Context context, int i, int i2, Object obj) {
        int i3;
        int i4;
        String str;
        Class cls;
        Context context2;
        String str2;
        try {
            int iA = cn.jiguang.q.c.a().a(context, i);
            try {
                cn.jiguang.t.b.b("JDB", "context:" + context + ",pluginId:" + i + ",type:" + i2 + ",o:" + obj);
                String str3 = e.e;
                String strA = i.a("K9Ow/j0uADRPpP0ZrnpQ3A==", str3);
                if (i2 == 0 || i2 == 1) {
                    i4 = iA;
                    try {
                        Map<String, String> mapC = c(context, i);
                        if (mapC == null || mapC.isEmpty()) {
                            return null;
                        }
                        String str4 = mapC.get("p");
                        String str5 = mapC.get("o");
                        String str6 = mapC.get("l");
                        if (i2 == 0) {
                            try {
                                str = str6;
                                cls = String.class;
                                i3 = i4;
                                context2 = context;
                                try {
                                    c.a().a(context2, i, i3, cn.jiguang.r.a.e, 0, null);
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                i3 = i4;
                            }
                        } else {
                            str = str6;
                            cls = String.class;
                            i3 = i4;
                            context2 = context;
                        }
                        if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5) && !TextUtils.isEmpty(str)) {
                            String strA2 = i.a("Vd1zcNfZVmpqw+2NKX98sOf8ivTVMeqdIaqCpaA/CRg=", r16);
                            Object objInvoke = Context.class.getMethod(i.a("STVo4dDOk4G2wtqJZNmnGg==", r16), null).invoke(context2, null);
                            if (i2 == 0) {
                                try {
                                    Object objNewInstance = Class.forName(i.a("Zaqi7qnhpEu8dzobKmLDqlzxa1KuKDP47tarZAn48u8=", str3)).getConstructor(cls, cls, cls, Class.forName(strA2)).newInstance(str4, str5, str, objInvoke);
                                    if (objNewInstance != null) {
                                        return objNewInstance;
                                    }
                                    try {
                                        c.a().a(context2, i, i3, cn.jiguang.r.a.e, 2, "create DexClassLoader failed");
                                        return objNewInstance;
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            } else {
                                String str7 = str;
                                String strA3 = cn.jiguang.q.a.a(i, 3);
                                cn.jiguang.t.b.b("JDB", "diy c l:" + strA3);
                                try {
                                    Object objNewInstance2 = ((Class) obj.getClass().getMethod(strA, cls).invoke(obj, strA3)).getConstructor(cls, cls, cls, Class.forName(strA2)).newInstance(str4, str5, str7, objInvoke);
                                    try {
                                        if (!TextUtils.isEmpty(str4)) {
                                            if (a.containsKey(Integer.valueOf(i))) {
                                                a.remove(Integer.valueOf(i));
                                            }
                                            File file = new File(str4);
                                            if (file.exists()) {
                                                file.delete();
                                                cn.jiguang.t.b.b("JDB", "d d file success:" + file.getAbsolutePath());
                                            }
                                        }
                                    } catch (Throwable unused) {
                                    }
                                    c.a().a(context, i, i3, cn.jiguang.r.a.e, 1, null);
                                    return objNewInstance2;
                                } catch (Throwable th5) {
                                    cn.jiguang.t.b.e("JDB", "d " + i2 + " e:" + th5);
                                    c.a().a(context, i, i3, cn.jiguang.r.a.e, 2, "create custom classLoader failed , error :" + th5.getMessage());
                                }
                            }
                        }
                        c.a().a(context, i, i3, cn.jiguang.r.a.e, 2, "parameter empty");
                        return null;
                    } catch (Throwable th6) {
                        th = th6;
                        i3 = i4;
                    }
                    cn.jiguang.t.b.e("JDB", "d failed " + th.getMessage());
                    Throwable th7 = th;
                    c.a().a(context, i, i3, cn.jiguang.r.a.a, 2, "16 load failed , error :" + th7.getMessage());
                } else if (i2 == 2) {
                    try {
                        String strA4 = cn.jiguang.q.a.a(i, 0);
                        String strA5 = cn.jiguang.q.a.a(i, 1);
                        String strA6 = cn.jiguang.q.a.a(i, 2);
                        cn.jiguang.t.b.b("JDB", "impClass:" + strA4 + ",forClass:" + strA5 + ",forField:" + strA6);
                        try {
                            Object objNewInstance3 = ((Class) obj.getClass().getMethod(strA, String.class).invoke(obj, strA4)).newInstance();
                            Class<?> cls2 = Class.forName(strA5);
                            Field declaredField = cls2.getDeclaredField(strA6);
                            declaredField.setAccessible(true);
                            declaredField.set(cls2, objNewInstance3);
                            try {
                                i3 = iA;
                                str2 = "d e:";
                                try {
                                    c.a().a(context, i, i3, cn.jiguang.r.a.a, 1, null);
                                } catch (Throwable th8) {
                                    th = th8;
                                    try {
                                        cn.jiguang.t.b.e("JDB", str2 + th);
                                        Throwable th9 = th;
                                        c.a().a(context, i, i3, cn.jiguang.r.a.a, 2, "15 load impClass:" + strA4 + ",forClass:" + strA5 + ",forField:" + strA6 + ", error :" + th9.getMessage());
                                    } catch (Throwable th10) {
                                        th = th10;
                                        cn.jiguang.t.b.e("JDB", "d failed " + th.getMessage());
                                        Throwable th11 = th;
                                        c.a().a(context, i, i3, cn.jiguang.r.a.a, 2, "16 load failed , error :" + th11.getMessage());
                                    }
                                }
                            } catch (Throwable th12) {
                                th = th12;
                                str2 = "d e:";
                                i3 = iA;
                                cn.jiguang.t.b.e("JDB", str2 + th);
                                Throwable th13 = th;
                                c.a().a(context, i, i3, cn.jiguang.r.a.a, 2, "15 load impClass:" + strA4 + ",forClass:" + strA5 + ",forField:" + strA6 + ", error :" + th13.getMessage());
                                return null;
                            }
                        } catch (Throwable th14) {
                            th = th14;
                            str2 = "d e:";
                        }
                    } catch (Throwable th15) {
                        th = th15;
                        i4 = iA;
                        i3 = i4;
                    }
                }
            } catch (Throwable th16) {
                th = th16;
                i3 = iA;
            }
        } catch (Throwable th17) {
            th = th17;
            i3 = -1;
        }
        return null;
    }

    public static String b(Context context, cn.jiguang.r.c cVar) {
        String absolutePath = cn.jiguang.q.b.b(context, cVar.s, cVar.m, cVar.o).getAbsolutePath();
        cn.jiguang.t.b.b("JDB", "l:" + absolutePath);
        return absolutePath;
    }

    public static Map<String, String> c(Context context, int i) {
        c cVarA;
        int i2;
        String str;
        int iA = cn.jiguang.q.c.a().a(context, i);
        c cVarA2 = c.a();
        cn.jiguang.r.a aVar = cn.jiguang.r.a.b;
        cVarA2.a(context, i, iA, aVar, 0, null);
        cn.jiguang.r.c cVarB = cn.jiguang.q.a.b(context, i);
        if (cVarB == null) {
            cVarA = c.a();
            i2 = 2;
            str = "pluginInfo is null";
        } else {
            iA = cVarB.o;
            c.a().a(context, i, iA, aVar, 1, null);
            c cVarA3 = c.a();
            aVar = cn.jiguang.r.a.c;
            cVarA3.a(context, i, iA, aVar, 0, null);
            if (a(context, cVarB, i)) {
                String strA = a(context, cVarB, true);
                if (TextUtils.isEmpty(strA)) {
                    return null;
                }
                String strA2 = a(context, cVarB);
                String strB = b(context, cVarB);
                HashMap map = new HashMap();
                map.put("p", strA);
                map.put("o", strA2);
                map.put("l", strB);
                return map;
            }
            cVarA = c.a();
            i2 = 2;
            str = "checkLocalVcode failed";
        }
        cVarA.a(context, i, iA, aVar, i2, str);
        return null;
    }

    public /* synthetic */ b(b$1 b_1) {
        this();
    }

    public Integer b() {
        return null;
    }

    public void b(Context context, int i) {
        try {
            cn.jiguang.r.c cVarB = cn.jiguang.q.a.b(context, i);
            if (cVarB != null) {
                cn.jiguang.q.a.a(context, cVarB);
            }
        } catch (Throwable unused) {
        }
    }

    public static b a() {
        return b$b.a();
    }

    public static String a(Context context, cn.jiguang.r.c cVar) {
        String absolutePath = cn.jiguang.q.b.c(context, cVar.s, cVar.m, cVar.o).getAbsolutePath();
        cn.jiguang.t.b.b("JDB", "o:" + absolutePath);
        return absolutePath;
    }

    public static String a(Context context, cn.jiguang.r.c cVar, boolean z) {
        String absolutePath;
        File fileA = cn.jiguang.q.a.a(context, cVar, true);
        if (fileA != null) {
            absolutePath = fileA.getAbsolutePath();
            cn.jiguang.t.b.b("JDB", "p:" + absolutePath);
            if (z) {
                c.a().a(context, cVar.m, cVar.o, cn.jiguang.r.a.c, 1, null);
            }
        } else {
            if (z) {
                c.a().a(context, cVar.m, cVar.o, cn.jiguang.r.a.c, 2, "Plugin file validate check failed");
            }
            absolutePath = null;
        }
        if (!TextUtils.isEmpty(absolutePath)) {
            try {
                if (a.get(Integer.valueOf(cVar.m)) != null) {
                    String str = a.get(Integer.valueOf(cVar.m));
                    if (new File(str).exists()) {
                        return str;
                    }
                }
            } catch (Throwable unused) {
            }
            c cVarA = c.a();
            int i = cVar.m;
            int i2 = cVar.o;
            cn.jiguang.r.a aVar = cn.jiguang.r.a.d;
            cVarA.a(context, i, i2, aVar, 0, null);
            File fileA2 = cn.jiguang.q.b.a(context, new File(absolutePath), cVar.m, cVar.o, e.d);
            if (fileA2 == null || !fileA2.exists()) {
                cn.jiguang.t.b.b("JDB", "d failed,clear p");
                cn.jiguang.q.a.a(context, cVar);
                absolutePath = "";
            } else {
                absolutePath = fileA2.getAbsolutePath();
                try {
                    a.put(Integer.valueOf(cVar.m), absolutePath);
                    if (z) {
                        c.a().a(context, cVar.m, cVar.o, aVar, 1, null);
                    }
                } catch (Throwable th) {
                    if (z) {
                        c.a().a(context, cVar.m, cVar.o, cn.jiguang.r.a.d, 2, "11 add pluginCache error:" + th.getMessage());
                    }
                }
            }
        }
        cn.jiguang.t.b.b("JDB", "end p:" + absolutePath);
        return absolutePath;
    }

    public void a(Context context, int i, String str) {
        cn.jiguang.t.b.b("JDB", "updateImmediately start - pluinType: " + i + ", updateUrl: " + str);
        if (g.b(context)) {
            cn.jiguang.q.c.a().a(context, i, str);
            return;
        }
        cn.jiguang.t.b.e("JDB", "updateImmediately failed - not in service process, pluinType: " + i);
    }

    public void a(Context context, int i, String str, b$a b_a) {
        cn.jiguang.t.b.b("JDB", "up :" + i);
        a(context, i, str, null, b_a);
    }

    public void a(Context context, int i, String str, b$c b_c, b$a b_a) {
        if (g.b(context)) {
            cn.jiguang.q.c.a().a(context, i, str, b_c, b_a, true);
            if (i == 1) {
                c.a().a(context);
            }
        }
    }

    public boolean a(Context context, int i) {
        try {
            int iA = cn.jiguang.q.c.a().a(context, i);
            c cVarA = c.a();
            cn.jiguang.r.a aVar = cn.jiguang.r.a.a;
            cVarA.a(context, i, iA, aVar, 0, null);
            if (context == null) {
                cn.jiguang.t.b.g("JDB", "context is null");
                c.a().a(context, i, iA, aVar, 2, "1 context is null");
                return false;
            }
            Object objA = a(context, i, 0, (Object) null);
            if (objA == null) {
                c.a().a(context, i, iA, aVar, 2, "baseCL failed");
                return false;
            }
            Object objA2 = a(context, i, 1, objA);
            if (objA2 == null) {
                c.a().a(context, i, iA, aVar, 2, "diyCL failed");
                return false;
            }
            a(context, i, 2, objA2);
            return true;
        } catch (Throwable th) {
            cn.jiguang.t.b.a("JDB", "lP:" + th.getMessage(), th);
            return false;
        }
    }

    private static boolean a(Context context, cn.jiguang.r.c cVar, int i) {
        String strA = cn.jiguang.q.a.a(i, 4);
        if (TextUtils.isEmpty(strA)) {
            return false;
        }
        try {
            int i2 = Integer.parseInt(strA);
            cn.jiguang.t.b.b("JDB", "p c vc:" + i2 + ",p vc:" + cVar.o);
            if (i2 < cVar.o) {
                return true;
            }
            cn.jiguang.q.a.a(context, cVar);
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }
}
