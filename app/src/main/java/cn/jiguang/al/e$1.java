package cn.jiguang.al;

import android.content.Context;
import cn.jiguang.w.f;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class e$1 implements Runnable {
    final /* synthetic */ long a;
    final /* synthetic */ Context b;

    public e$1(long j, Context context) {
        this.a = j;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            f.c("TCPTimeManager", "Starting to report data with bootTimestamp: " + this.a);
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = new ArrayList();
            int[] iArr = {1, 2, 3, 4, 5, 6};
            int i = 0;
            for (int i2 = 0; i2 < 6; i2++) {
                int i3 = iArr[i2];
                try {
                    cn.jiguang.aq.b bVarB = e.b(this.b, i3, this.a);
                    if (bVarB != null) {
                        arrayList.add(bVarB);
                        bVarB.j();
                        JSONObject jSONObjectB = bVarB.b();
                        if (jSONObjectB != null) {
                            jSONArray.put(jSONObjectB);
                            f.c("TCPTimeManager", "Added monitor data for type: " + i3);
                        }
                    }
                } catch (Throwable th) {
                    f.i("TCPTimeManager", "Failed to load and add monitor data for type: " + i3 + ", error: " + th.getMessage());
                }
            }
            if (jSONArray.length() <= 0) {
                f.i("TCPTimeManager", "No data to report");
                return;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(JThirdPlatFormInterface.KEY_DATA, jSONArray);
            } catch (Throwable unused) {
            }
            cn.jiguang.z.b.a(this.b, jSONObject, "sdk_moniter");
            f.c("TCPTimeManager", "Reported " + jSONArray.length() + " monitor data items");
            StringBuilder sb = new StringBuilder();
            sb.append("Reported json:");
            sb.append(jSONObject.toString());
            f.c("TCPTimeManager", sb.toString());
            cn.jiguang.e.b.a(this.b, (cn.jiguang.e.a<?>[]) new cn.jiguang.e.a[]{cn.jiguang.e.a.E().a(0L)});
            f.c("TCPTimeManager", "Cleared report bootTimestamp from SP");
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                cn.jiguang.aq.b bVar = (cn.jiguang.aq.b) obj;
                if (bVar != null) {
                    try {
                        bVar.i();
                    } catch (Throwable th2) {
                        f.i("TCPTimeManager", "Failed to delete file, error: " + th2.getMessage());
                    }
                }
            }
            f.c("TCPTimeManager", "Finished deleting report files for bootTimestamp: " + this.a);
        } catch (Throwable th3) {
            f.b("TCPTimeManager", "Exception in report task: " + th3.getMessage(), th3);
        }
    }
}
