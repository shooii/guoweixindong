package cn.jiguang.commons.I;

import android.telephony.CellInfo;
import android.text.TextUtils;
import cn.jiguang.commons.L.f;
import cn.jiguang.commons.p001c.h;
import cn.jiguang.commons.p005g.n;
import com.amap.api.services.core.AMapException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class c {
    private c() {
    }

    public List a(boolean z) {
        Integer numValueOf;
        cn.jiguang.commons.A.a aVarF;
        h hVarA;
        cn.jiguang.commons.w.a.a("JLocationCell", "collect:cmd=" + z);
        ArrayList arrayList = new ArrayList();
        try {
            List<CellInfo> listC = n.a().c(1501, z);
            StringBuilder sb = new StringBuilder("ret:");
            sb.append(listC == null ? 0 : listC.size());
            cn.jiguang.commons.w.a.a("JLocationCell", sb.toString());
            if (listC != null && !listC.isEmpty()) {
                String strD = n.a().d(1506, z);
                String strD2 = n.a().d(1507, z);
                cn.jiguang.commons.w.a.a("JLocationCell", "opr:" + strD);
                for (CellInfo cellInfo : listC) {
                    if (cellInfo != null && (hVarA = f.a(cellInfo)) != null) {
                        if (TextUtils.equals(hVarA.f, strD)) {
                            hVarA.g = strD2;
                        }
                        arrayList.add(hVarA);
                    }
                }
                if (arrayList.isEmpty()) {
                    numValueOf = 3001;
                    aVarF = cn.jiguang.commons.A.a.f();
                } else {
                    aVarF = cn.jiguang.commons.A.a.f();
                    numValueOf = Integer.valueOf(AMapException.CODE_AMAP_ROUTE_OUT_OF_SERVICE);
                }
                aVarF.f(numValueOf);
                return arrayList;
            }
            cn.jiguang.commons.w.a.f("JLocationCell", "no cell");
            cn.jiguang.commons.A.a.f().f((Object) 3001);
            return null;
        } catch (Exception e) {
            cn.jiguang.commons.w.a.c("JLocationCell", "err:" + e.getMessage());
            cn.jiguang.commons.A.a.f().f((Object) 3002);
            return null;
        }
    }

    public /* synthetic */ c(c$a c_a) {
        this();
    }

    public static c a() {
        return c$b.a();
    }
}
