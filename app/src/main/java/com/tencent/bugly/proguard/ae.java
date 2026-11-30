package com.tencent.bugly.proguard;

import android.text.TextUtils;
import com.huawei.hms.android.SystemUtils;
import com.tencent.bugly.crashreport.biz.UserInfoBean;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class ae {
    public static bq a(int i, byte[] bArr) {
        String strC;
        String str;
        aa aaVarB = aa.b();
        StrategyBean strategyBeanC = ac.a().c();
        if (aaVarB == null || strategyBeanC == null) {
            al.e("Can not create request pkg for parameters is invalid.", new Object[0]);
            return null;
        }
        try {
            bq bqVar = new bq();
            synchronized (aaVarB) {
                try {
                    bqVar.a = aaVarB.c;
                    bqVar.b = aaVarB.f();
                    bqVar.c = aaVarB.d;
                    bqVar.d = aaVarB.p;
                    bqVar.e = aaVarB.t;
                    bqVar.f = aaVarB.i;
                    bqVar.g = i;
                    if (bArr == null) {
                        bArr = "".getBytes();
                    }
                    bqVar.h = bArr;
                    bqVar.i = aaVarB.k();
                    bqVar.j = aaVarB.c();
                    bqVar.k = new HashMap();
                    bqVar.l = aaVarB.e();
                    bqVar.m = strategyBeanC.o;
                    bqVar.o = aaVarB.j();
                    if (aa.o) {
                        strC = ab.c(aaVarB.a);
                    } else {
                        al.c("not allow collect personal info, network type use default value", new Object[0]);
                        strC = SystemUtils.UNKNOWN;
                    }
                    bqVar.p = strC;
                    bqVar.q = System.currentTimeMillis();
                    bqVar.s = aaVarB.l();
                    bqVar.v = aaVarB.j();
                    bqVar.w = bqVar.p;
                    bqVar.n = "com.tencent.bugly";
                    bqVar.k.put("A26", aaVarB.v());
                    Map<String, String> map = bqVar.k;
                    StringBuilder sb = new StringBuilder();
                    sb.append(aa.F());
                    map.put("A62", sb.toString());
                    Map<String, String> map2 = bqVar.k;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(aa.G());
                    map2.put("A63", sb2.toString());
                    Map<String, String> map3 = bqVar.k;
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(aaVarB.K);
                    map3.put("F11", sb3.toString());
                    Map<String, String> map4 = bqVar.k;
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(aaVarB.J);
                    map4.put("F12", sb4.toString());
                    bqVar.k.put("D3", aaVarB.r);
                    List<o> list = p.b;
                    if (list != null) {
                        for (o oVar : list) {
                            String str2 = oVar.versionKey;
                            if (str2 != null && (str = oVar.version) != null) {
                                bqVar.k.put(str2, str);
                            }
                        }
                    }
                    bqVar.k.put("G15", ap.d("G15", ""));
                    bqVar.k.put("G10", ap.d("G10", ""));
                    bqVar.k.put("D4", ap.d("D4", "0"));
                } catch (Throwable th) {
                    throw th;
                }
            }
            Map<String, String> mapA = aaVarB.A();
            if (mapA != null) {
                for (Map$Entry<String, String> map$Entry : mapA.entrySet()) {
                    if (!TextUtils.isEmpty(map$Entry.getValue())) {
                        bqVar.k.put(map$Entry.getKey(), map$Entry.getValue());
                    }
                }
            }
            return bqVar;
        } catch (Throwable th2) {
            if (!al.b(th2)) {
                th2.printStackTrace();
            }
            return null;
        }
    }

    public static <T extends m> T a(byte[] bArr, Class<T> cls) {
        if (bArr != null && bArr.length > 0) {
            try {
                T tNewInstance = cls.newInstance();
                k kVar = new k(bArr);
                kVar.a("utf-8");
                tNewInstance.a(kVar);
                return tNewInstance;
            } catch (Throwable th) {
                if (!al.b(th)) {
                    th.printStackTrace();
                }
            }
        }
        return null;
    }

    public static bu a(UserInfoBean userInfoBean) {
        if (userInfoBean == null) {
            return null;
        }
        bu buVar = new bu();
        buVar.a = userInfoBean.e;
        buVar.e = userInfoBean.j;
        buVar.d = userInfoBean.c;
        buVar.c = userInfoBean.d;
        buVar.h = userInfoBean.o == 1;
        int i = userInfoBean.b;
        if (i == 1) {
            buVar.b = (byte) 1;
        } else if (i == 2) {
            buVar.b = (byte) 4;
        } else if (i == 3) {
            buVar.b = (byte) 2;
        } else if (i == 4) {
            buVar.b = (byte) 3;
        } else if (i == 8) {
            buVar.b = (byte) 8;
        } else if (i >= 10 && i < 20) {
            buVar.b = (byte) i;
        } else {
            al.e("unknown uinfo type %d ", Integer.valueOf(i));
            return null;
        }
        HashMap map = new HashMap();
        buVar.f = map;
        if (userInfoBean.p >= 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(userInfoBean.p);
            map.put("C01", sb.toString());
        }
        if (userInfoBean.q >= 0) {
            Map<String, String> map2 = buVar.f;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(userInfoBean.q);
            map2.put("C02", sb2.toString());
        }
        Map<String, String> map3 = userInfoBean.r;
        if (map3 != null && map3.size() > 0) {
            for (Map$Entry<String, String> map$Entry : userInfoBean.r.entrySet()) {
                buVar.f.put("C03_" + map$Entry.getKey(), map$Entry.getValue());
            }
        }
        Map<String, String> map4 = userInfoBean.s;
        if (map4 != null && map4.size() > 0) {
            for (Map$Entry<String, String> map$Entry2 : userInfoBean.s.entrySet()) {
                buVar.f.put("C04_" + map$Entry2.getKey(), map$Entry2.getValue());
            }
        }
        Map<String, String> map5 = buVar.f;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(true ^ userInfoBean.l);
        map5.put("A36", sb3.toString());
        Map<String, String> map6 = buVar.f;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(userInfoBean.g);
        map6.put("F02", sb4.toString());
        Map<String, String> map7 = buVar.f;
        StringBuilder sb5 = new StringBuilder();
        sb5.append(userInfoBean.h);
        map7.put("F03", sb5.toString());
        buVar.f.put("F04", userInfoBean.j);
        Map<String, String> map8 = buVar.f;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(userInfoBean.i);
        map8.put("F05", sb6.toString());
        buVar.f.put("F06", userInfoBean.m);
        Map<String, String> map9 = buVar.f;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(userInfoBean.k);
        map9.put("F10", sb7.toString());
        al.c("summary type %d vm:%d", Byte.valueOf(buVar.b), Integer.valueOf(buVar.f.size()));
        return buVar;
    }

    public static byte[] a(Object obj) {
        try {
            e eVar = new e();
            eVar.b();
            eVar.a("utf-8");
            eVar.c();
            eVar.b("RqdServer");
            eVar.c("sync");
            eVar.a("detail", obj);
            return eVar.a();
        } catch (Throwable th) {
            if (al.b(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }

    public static br a(byte[] bArr) {
        if (bArr != null) {
            try {
                e eVar = new e();
                eVar.b();
                eVar.a("utf-8");
                eVar.a(bArr);
                Object objB = eVar.b("detail", new br());
                if (br.class.isInstance(objB)) {
                    return (br) br.class.cast(objB);
                }
                return null;
            } catch (Throwable th) {
                if (!al.b(th)) {
                    th.printStackTrace();
                }
            }
        }
        return null;
    }

    public static byte[] a(m mVar) {
        try {
            l lVar = new l();
            lVar.a("utf-8");
            mVar.a(lVar);
            byte[] bArr = new byte[lVar.a.position()];
            System.arraycopy(lVar.a.array(), 0, bArr, 0, lVar.a.position());
            return bArr;
        } catch (Throwable th) {
            if (al.b(th)) {
                return null;
            }
            th.printStackTrace();
            return null;
        }
    }
}
