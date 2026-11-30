package com.umeng.commonsdk.statistics;

import android.util.Log;
import com.umeng.commonsdk.debug.UMLogCommon;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TagHelper {
    private static Object lock = new Object();
    private static Map<String, String> moduleTags = new HashMap();

    public static void deleteModuleTag(String str) {
        synchronized (lock) {
            try {
                if (moduleTags.containsKey(str)) {
                    moduleTags.remove(str);
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static Map<String, String> getModuleTags() {
        HashMap map = new HashMap();
        synchronized (lock) {
            if (moduleTags.size() > 0) {
                for (Map$Entry<String, String> map$Entry : moduleTags.entrySet()) {
                    map.put(map$Entry.getKey(), map$Entry.getValue());
                }
            }
        }
        return map;
    }

    public static void setModuleTag(String str, String str2) {
        synchronized (lock) {
            try {
                try {
                    if (moduleTags.size() >= 30) {
                        Log.e("UMLog", UMLogCommon.SC_10023);
                    } else {
                        if (!moduleTags.containsKey(str)) {
                            moduleTags.put(str, str2);
                        }
                    }
                } catch (Throwable unused) {
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
