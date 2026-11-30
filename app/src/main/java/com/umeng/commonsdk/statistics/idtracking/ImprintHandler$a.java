package com.umeng.commonsdk.statistics.idtracking;

import android.text.TextUtils;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ImprintHandler$a {
    private Map<String, String> a = new HashMap();

    public ImprintHandler$a(com.umeng.commonsdk.statistics.proto.d dVar) {
        a(dVar);
    }

    private synchronized void b(com.umeng.commonsdk.statistics.proto.d dVar) {
        com.umeng.commonsdk.statistics.proto.e eVar;
        if (dVar != null) {
            try {
                if (dVar.e()) {
                    Map<String, com.umeng.commonsdk.statistics.proto.e> mapC = dVar.c();
                    for (String str : mapC.keySet()) {
                        if (!TextUtils.isEmpty(str) && (eVar = mapC.get(str)) != null) {
                            String strB = eVar.b();
                            if (TextUtils.isEmpty(strB)) {
                                continue;
                            } else {
                                this.a.put(str, strB);
                                String str2 = AnalyticsConstants.OS;
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public synchronized String a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && this.a.size() > 0) {
            String str3 = this.a.get(str);
            return !TextUtils.isEmpty(str3) ? str3 : str2;
        }
        return str2;
    }

    public ImprintHandler$a() {
    }

    public void a(com.umeng.commonsdk.statistics.proto.d dVar) {
        if (dVar == null) {
            return;
        }
        b(dVar);
    }

    public synchronized void a(String str) {
        Map<String, String> map = this.a;
        if (map != null && map.size() > 0 && !TextUtils.isEmpty(str) && this.a.containsKey(str)) {
            this.a.remove(str);
        }
    }
}
