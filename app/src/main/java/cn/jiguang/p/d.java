package cn.jiguang.p;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    public static List<cn.jiguang.n.c> a(String str, String str2, String str3, int i) {
        List<cn.jiguang.n.c> arrayList;
        cn.jiguang.n.c cVar = new cn.jiguang.n.c();
        cVar.a = str2;
        cVar.b = str3;
        if (str == null || TextUtils.isEmpty(str)) {
            arrayList = null;
        } else {
            arrayList = c.a(str);
            cn.jiguang.w.f.c("JWakePackageHelper", "cache cmd wakeTargets:" + arrayList);
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (arrayList.get(size).a.equals(str2) && arrayList.get(size).b.equals(str3)) {
                    arrayList.remove(size);
                    break;
                }
            }
        }
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (i == 1) {
            arrayList.add(cVar);
        }
        return arrayList;
    }
}
