package com.tencent.bugly.proguard;

import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class at$4 extends Thread {
    final /* synthetic */ at a;

    public at$4(at atVar) {
        this.a = atVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        List<CrashDetailBean> list;
        if (!ap.a(at.b(this.a), "local_crash_lock")) {
            al.c("Failed to lock file for uploading local crash.", new Object[0]);
            return;
        }
        ag agVarA = ag$a.a();
        List<ag$b> listA = ag.a();
        if (listA == null || listA.isEmpty()) {
            al.c("sla local data is null", new Object[0]);
        } else {
            al.c("sla load local data list size:%s", Integer.valueOf(listA.size()));
            Iterator<ag$b> it = listA.iterator();
            ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                ag$b next = it.next();
                if (next.b < ap.b() - 604800000) {
                    al.c("sla local data is expired:%s", next.c);
                    arrayList.add(next);
                    it.remove();
                }
            }
            ag.d(arrayList);
            agVarA.b(listA);
        }
        List<CrashDetailBean> listA2 = as.a();
        if (listA2 == null || listA2.size() <= 0) {
            al.c("no crash need to be uploaded at this start", new Object[0]);
        } else {
            al.c("Size of crash list: %s", Integer.valueOf(listA2.size()));
            int size = listA2.size();
            if (size > 20) {
                ArrayList arrayList2 = new ArrayList();
                Collections.sort(listA2);
                for (int i = 0; i < 20; i++) {
                    arrayList2.add(listA2.get((size - 1) - i));
                }
                list = arrayList2;
            } else {
                list = listA2;
            }
            this.a.s.a(list, 0L, false, false, false);
        }
        ap.b(at.b(this.a), "local_crash_lock");
    }
}
