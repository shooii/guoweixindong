package com.huawei.hms.framework.network.grs.g;

import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class e$a implements Runnable {
    final /* synthetic */ long a;
    final /* synthetic */ ArrayList b;
    final /* synthetic */ JSONArray c;

    public e$a(long j, ArrayList arrayList, JSONArray jSONArray) {
        this.a = j;
        this.b = arrayList;
        this.c = jSONArray;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.huawei.hms.framework.network.grs.g.j.a aVar = new com.huawei.hms.framework.network.grs.g.j.a();
        aVar.put("total_time", this.a);
        Iterator it = this.b.iterator();
        while (true) {
            if (!it.hasNext()) {
                if (this.b.size() <= 0) {
                    break;
                }
                ArrayList arrayList = this.b;
                d dVar = (d) arrayList.get(arrayList.size() - 1);
                aVar.put(e.a(dVar));
                this.b.remove(dVar);
                break;
            }
            d dVar2 = (d) it.next();
            if (dVar2.o() || dVar2.m()) {
                aVar.put(e.a(dVar2));
                it.remove();
                break;
            }
        }
        if (this.b.size() > 0) {
            ArrayList arrayList2 = this.b;
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                this.c.put(new JSONObject(e.a((d) obj)));
            }
        }
        if (this.c.length() > 0) {
            aVar.put("failed_info", this.c.toString());
        }
        Logger.d("HaReportHelper", "grssdk report data to aiops is: %s", new JSONObject(aVar.get()));
        HianalyticsHelper.getInstance().onEvent(aVar.get(), "grs_request");
    }
}
