package cn.jiguang.commons.E;

import android.text.TextUtils;
import cn.jiguang.commons.p005g.n;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class a extends c {
    private List c() {
        cn.jiguang.commons.p001c.d dVarA;
        HashMap map = new HashMap();
        try {
            int i = 0;
            Object objA = n.a().a(1114, false);
            if (!(objA instanceof Map)) {
                cn.jiguang.commons.w.a.a("JAppActive", "uid data invalid");
                return new ArrayList();
            }
            Map map2 = (Map) objA;
            if (map2.isEmpty()) {
                cn.jiguang.commons.w.a.a("JAppActive", "uid map empty");
                return new ArrayList();
            }
            int size = map2.size();
            for (cn.jiguang.commons.p001c.d dVar : map2.values()) {
                if (!TextUtils.isEmpty(dVar.a) && (dVarA = a(dVar)) != null) {
                    map.put(dVar.a, dVarA);
                    i++;
                }
            }
            cn.jiguang.commons.w.a.a("JAppActive", "uid stats - total:" + size + ", success:" + i);
            return new ArrayList(map.values());
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JAppActive", "uid stats err:" + th.getMessage());
        }
    }

    public static a d() {
        return a$a.a();
    }

    private Map e() {
        try {
            Object objA = n.a().a(1113, false);
            if (objA instanceof Map) {
                return (Map) objA;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        cn.jiguang.commons.A.a aVarF;
        int i;
        cn.jiguang.commons.A.a aVarF2;
        List arrayList;
        cn.jiguang.commons.A.a aVarF3;
        int iValueOf;
        try {
            Map mapE = e();
            if (mapE == null || mapE.isEmpty()) {
                cn.jiguang.commons.w.a.a("JAppActive", "usage stats failed, try uid");
                cn.jiguang.commons.A.a.f().a((Object) 3043);
                List listC = c();
                int size = listC != null ? listC.size() : 0;
                cn.jiguang.commons.w.a.a("JAppActive", "uid stats result, size:" + size);
                if (size > 0) {
                    aVarF = cn.jiguang.commons.A.a.f();
                    i = 3044;
                } else {
                    aVarF = cn.jiguang.commons.A.a.f();
                    i = 3045;
                }
                aVarF2 = aVarF;
                arrayList = listC;
            } else {
                arrayList = new ArrayList(mapE.values());
                cn.jiguang.commons.w.a.a("JAppActive", "usage stats ok, size:" + arrayList.size());
                aVarF2 = cn.jiguang.commons.A.a.f();
                i = 3042;
            }
            aVarF2.a(i);
            if (arrayList == null || arrayList.isEmpty()) {
                cn.jiguang.commons.w.a.a("JAppActive", "no active data");
                aVarF3 = cn.jiguang.commons.A.a.f();
                iValueOf = 3001;
            } else {
                cn.jiguang.commons.w.a.a("JAppActive", "report active data, size:" + arrayList.size());
                c(arrayList);
                aVarF3 = cn.jiguang.commons.A.a.f();
                iValueOf = Integer.valueOf(AMapException.CODE_AMAP_ROUTE_OUT_OF_SERVICE);
            }
            aVarF3.a(iValueOf);
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JAppActive", "app active err:" + th.getMessage());
            cn.jiguang.commons.A.a.f().a((Object) 3002);
        }
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JAppActive";
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0063  */
    private cn.jiguang.commons.p001c.d a(cn.jiguang.commons.p001c.d dVar) {
        List list;
        if (dVar == null || TextUtils.isEmpty(dVar.a)) {
            return null;
        }
        cn.jiguang.commons.p001c.d dVar2 = new cn.jiguang.commons.p001c.d();
        dVar2.a = dVar.a;
        List list2 = dVar.h;
        if (list2 != null && !list2.isEmpty()) {
            dVar2.h = new ArrayList(dVar.h);
        }
        List list3 = dVar.f;
        if (list3 != null && !list3.isEmpty()) {
            Long l = (Long) dVar.f.get(0);
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                if (dVar2.f.isEmpty()) {
                    dVar2.f.add(l);
                    list = dVar.e;
                    if (list != null) {
                        dVar2.e.add((Integer) dVar.e.get(0));
                    }
                } else {
                    List list4 = dVar2.f;
                    if (((Long) list4.get(list4.size() - 1)).longValue() < jLongValue) {
                        dVar2.f.add(l);
                        list = dVar.e;
                        if (list != null && !list.isEmpty()) {
                            dVar2.e.add((Integer) dVar.e.get(0));
                        }
                    }
                }
            }
        }
        return dVar2;
    }
}
