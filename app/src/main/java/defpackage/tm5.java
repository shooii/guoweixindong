package defpackage;

import com.tencent.trtc.hardwareearmonitor.honor.HonorResultCode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class tm5 {
    public go5 b;
    public List a = new ArrayList();
    public ArrayList c = new ArrayList();

    public static List b(List list) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (int i = 0; i < list.size(); i++) {
            ho5 ho5Var = (ho5) list.get(i);
            map.put(Integer.valueOf(ho5Var.c), ho5Var);
        }
        arrayList.addAll(map.values());
        return arrayList;
    }

    public static boolean d(go5 go5Var, long j, long j2) {
        return j > 0 && j2 - j < ((long) ((go5Var.g > 10.0f ? 1 : (go5Var.g == 10.0f ? 0 : -1)) >= 0 ? HonorResultCode.ADVANCED_RECORD_SUCCESS : 3500));
    }

    public static boolean e(List list, List list2) {
        if (list != null && list2 != null) {
            int size = list.size();
            int size2 = list2.size();
            int i = size + size2;
            if (size <= size2) {
                list2 = list;
                list = list2;
            }
            HashMap map = new HashMap(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                map.put(Long.valueOf(((ho5) it.next()).a), 1);
            }
            Iterator it2 = list2.iterator();
            int i2 = 0;
            while (it2.hasNext()) {
                if (((Integer) map.get(Long.valueOf(((ho5) it2.next()).a))) != null) {
                    i2++;
                }
            }
            if (((double) i2) * 2.0d >= ((double) i) * 0.5d) {
                return true;
            }
        }
        return false;
    }

    public final List a(go5 go5Var, List list, boolean z, long j, long j2) {
        if (!h(go5Var, list, z, j, j2)) {
            return null;
        }
        g(this.c, list);
        this.a.clear();
        this.a.addAll(list);
        this.b = go5Var;
        return this.c;
    }

    public final boolean c(go5 go5Var) {
        float f = go5Var.g;
        float f2 = 10.0f;
        if (f > 10.0f) {
            f2 = 200.0f;
        } else if (f > 2.0f) {
            f2 = 50.0f;
        }
        return go5Var.a(this.b) > ((double) f2);
    }

    public final List f(List list) {
        Collections.sort(list, new tm5$a(this));
        return list;
    }

    public final void g(List list, List list2) {
        list.clear();
        if (list2 != null) {
            List listF = f(b(list2));
            int size = listF.size();
            if (size > 40) {
                size = 40;
            }
            for (int i = 0; i < size; i++) {
                list.add(listF.get(i));
            }
        }
    }

    public final boolean h(go5 go5Var, List list, boolean z, long j, long j2) {
        if (!z || !d(go5Var, j, j2) || list == null || list.size() <= 0) {
            return false;
        }
        if (this.b == null) {
            return true;
        }
        boolean zC = c(go5Var);
        return !zC ? !e(list, this.a) : zC;
    }
}
