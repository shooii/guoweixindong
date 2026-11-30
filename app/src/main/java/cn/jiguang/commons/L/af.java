package cn.jiguang.commons.L;

import android.text.TextUtils;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class af {
    private static List a(List list) {
        ArrayList arrayList = new ArrayList();
        List listC = cn.jiguang.commons.p005g.n.a().c(AMapException.CODE_AMAP_ENGINE_CONNECT_TIMEOUT, false);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            cn.jiguang.commons.p001c.e eVar = (cn.jiguang.commons.p001c.e) it.next();
            if (eVar != null && !TextUtils.isEmpty(eVar.c)) {
                long jA = a(listC, eVar.c);
                if (jA > 0) {
                    cn.jiguang.commons.p001c.o oVar = new cn.jiguang.commons.p001c.o();
                    oVar.d = eVar.c;
                    oVar.g = jA;
                    arrayList.add(oVar);
                }
            }
        }
        return arrayList;
    }

    public static HashMap a() {
        HashMap map = new HashMap();
        try {
            List listC = cn.jiguang.commons.p005g.n.a().c(AMapException.CODE_AMAP_ENGINE_RESPONSE_ERROR, false);
            if (listC != null) {
                listC.isEmpty();
            }
        } catch (Throwable unused) {
        }
        return map;
    }

    private static long a(List list, String str) {
        long j = 0;
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                cn.jiguang.commons.p001c.l lVar = (cn.jiguang.commons.p001c.l) it.next();
                try {
                    if (!TextUtils.isEmpty(lVar.e) && lVar.e.contains(str)) {
                        long j2 = lVar.h;
                        if (j2 > j) {
                            j = j2;
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return j;
    }
}
