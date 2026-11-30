package cn.jiguang.commons.E;

import android.text.TextUtils;
import cn.jiguang.commons.L.m;
import cn.jiguang.commons.p005g.n;
import com.amap.api.services.core.AMapException;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.FileTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d extends c {
    private d() {
    }

    private void a(HashMap map) {
        cn.jiguang.commons.A.a aVarF;
        int i;
        try {
            HashMap mapE = cn.jiguang.commons.p004f.d.e(cn.jiguang.commons.p004f.d.g());
            if (mapE == null || mapE.isEmpty()) {
                cn.jiguang.commons.w.a.a("JAppActiveFile", "folder cfg empty");
                return;
            }
            cn.jiguang.commons.w.a.a("JAppActiveFile", "collect from folder cfg, size:" + mapE.size());
            int size = map.size();
            a(mapE, map);
            int size2 = map.size() - size;
            cn.jiguang.commons.w.a.a("JAppActiveFile", "folder result - collected:" + size2);
            if (size2 > 0) {
                aVarF = cn.jiguang.commons.A.a.f();
                i = 3047;
            } else {
                if (!map.isEmpty()) {
                    return;
                }
                cn.jiguang.commons.w.a.a("JAppActiveFile", "all sources failed");
                aVarF = cn.jiguang.commons.A.a.f();
                i = 3050;
            }
            aVarF.c(i);
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JAppActiveFile", "folder err:" + th.getMessage());
        }
    }

    private boolean c(boolean z, HashMap map) {
        try {
            List listC = n.a().c(1110, z);
            if (listC != null && !listC.isEmpty()) {
                cn.jiguang.commons.w.a.a("JAppActiveFile", "collect from pkg list, size:" + listC.size());
                int size = map.size();
                c(listC, map);
                int size2 = map.size() - size;
                cn.jiguang.commons.w.a.a("JAppActiveFile", "pkg list result - collected:" + size2);
                if (size2 > 0) {
                    cn.jiguang.commons.A.a.f().c((Object) 3051);
                    return true;
                }
            }
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JAppActiveFile", "pkg list err:" + th.getMessage());
        }
        cn.jiguang.commons.A.a.f().c((Object) 3046);
        cn.jiguang.commons.w.a.a("JAppActiveFile", "pkg list failed");
        return false;
    }

    public static d d() {
        return d$b.a();
    }

    private boolean e(List list) {
        return (list == null || list.isEmpty()) ? false : true;
    }

    private cn.jiguang.commons.p001c.d f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return a(str, m.a() + File.separator + str);
    }

    public /* synthetic */ d(d$a d_a) {
        this();
    }

    private List c(boolean z) {
        HashMap map = new HashMap();
        try {
            List listC = c();
            if (e(listC)) {
                cn.jiguang.commons.w.a.a("JAppActiveFile", "collect from app list, size:" + listC.size());
                a(listC, map);
            } else {
                cn.jiguang.commons.w.a.a("JAppActiveFile", "app list failed, try alternatives");
                a(z, map);
            }
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JAppActiveFile", "collect err:" + th.getMessage());
        }
        return new ArrayList(map.values());
    }

    private void c(List list, HashMap map) {
        String str;
        cn.jiguang.commons.p001c.d dVarF;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cn.jiguang.commons.p001c.e eVar = (cn.jiguang.commons.p001c.e) it.next();
            if (eVar != null && (dVarF = f((str = eVar.c))) != null) {
                map.put(str, dVarF);
            }
        }
    }

    private List c() {
        try {
            return n.a().c(AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR, false);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // cn.jiguang.commons.p000a.c
    public String a() {
        return "JAppActiveFile";
    }

    private cn.jiguang.commons.p001c.d a(String str, String str2) {
        try {
            FileTime fileTimeLastModifiedTime = Files.readAttributes(Paths.get(str2, new String[0]), BasicFileAttributes.class, new LinkOption[0]).lastModifiedTime();
            if (fileTimeLastModifiedTime == null) {
                return null;
            }
            cn.jiguang.commons.p001c.d dVar = new cn.jiguang.commons.p001c.d();
            dVar.a = str;
            dVar.f.add(Long.valueOf(fileTimeLastModifiedTime.toMillis()));
            dVar.e.add(8);
            return dVar;
        } catch (Throwable unused) {
            return null;
        }
    }

    private void a(HashMap map, HashMap map2) {
        cn.jiguang.commons.p001c.d dVarF;
        if (map == null || map.isEmpty()) {
            return;
        }
        for (String str : map.keySet()) {
            if (!TextUtils.isEmpty(str) && (dVarF = f(str)) != null) {
                map2.put(str, dVarF);
            }
        }
    }

    private void a(List list, HashMap map) {
        cn.jiguang.commons.p001c.d dVarF;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = list.size();
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            cn.jiguang.commons.p001c.e eVar = (cn.jiguang.commons.p001c.e) it.next();
            if (eVar != null && !TextUtils.isEmpty(eVar.c) && (dVarF = f(eVar.c)) != null) {
                map.put(eVar.c, dVarF);
                i++;
            }
        }
        cn.jiguang.commons.w.a.a("JAppActiveFile", "app list result - total:" + size + ", success:" + i);
        cn.jiguang.commons.A.a.f().c(Integer.valueOf(i > 0 ? 3048 : 3049));
    }

    @Override // cn.jiguang.commons.p000a.c
    public void a(boolean z) {
        cn.jiguang.commons.A.a aVarF;
        int iValueOf;
        try {
            List listC = c(z);
            cn.jiguang.commons.w.a.a("JAppActiveFile", "collected active info size:" + listC.size());
            if (listC.isEmpty()) {
                cn.jiguang.commons.w.a.a("JAppActiveFile", "no active file data");
                aVarF = cn.jiguang.commons.A.a.f();
                iValueOf = 3001;
            } else {
                c(listC);
                aVarF = cn.jiguang.commons.A.a.f();
                iValueOf = Integer.valueOf(AMapException.CODE_AMAP_ROUTE_OUT_OF_SERVICE);
            }
            aVarF.c(iValueOf);
        } catch (Throwable th) {
            cn.jiguang.commons.w.a.f("JAppActiveFile", "app active file err:" + th.getMessage());
            cn.jiguang.commons.A.a.f().c((Object) 3002);
        }
    }

    private void a(boolean z, HashMap map) {
        if (c(z, map)) {
            return;
        }
        a(map);
    }
}
