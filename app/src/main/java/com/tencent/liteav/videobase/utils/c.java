package com.tencent.liteav.videobase.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.util.LiteavLog;
import com.umeng.analytics.pro.g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class c {
    private static final Object f = new Object();
    private static c g;
    final Context a;
    private final Handler e;
    final HashMap<BroadcastReceiver, ArrayList<c$b>> b = new HashMap<>();
    private final HashMap<String, ArrayList<c$b>> d = new HashMap<>();
    final ArrayList<c$a> c = new ArrayList<>();

    private c(Context context) {
        this.a = context;
        this.e = new c$1(this, context.getMainLooper());
    }

    public final boolean a(Intent intent) {
        String str;
        synchronized (this.b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z = (intent.getFlags() & 8) != 0;
                if (z) {
                    LiteavLog.v("LocalBroadcastManager", "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList<c$b> arrayList = this.d.get(intent.getAction());
                if (arrayList != null) {
                    if (z) {
                        LiteavLog.v("LocalBroadcastManager", "Action list: ".concat(String.valueOf(arrayList)));
                    }
                    ArrayList arrayList2 = null;
                    int i = 0;
                    while (i < arrayList.size()) {
                        c$b c_b = arrayList.get(i);
                        if (z) {
                            LiteavLog.v("LocalBroadcastManager", "Matching against filter " + c_b.a);
                        }
                        if (c_b.c) {
                            if (z) {
                                LiteavLog.v("LocalBroadcastManager", "  Filter's target already added");
                            }
                            action = action;
                        } else {
                            int iMatch = c_b.a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager");
                            if (iMatch >= 0) {
                                if (z) {
                                    LiteavLog.v("LocalBroadcastManager", "  Filter matched!  match=0x" + Integer.toHexString(iMatch));
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(c_b);
                                c_b.c = true;
                            } else {
                                action = action;
                                if (z) {
                                    if (iMatch == -4) {
                                        str = "category";
                                    } else if (iMatch == -3) {
                                        str = com.umeng.ccg.a.z;
                                    } else if (iMatch != -2) {
                                        str = iMatch != -1 ? "unknown reason" : g.y;
                                    } else {
                                        str = "data";
                                    }
                                    LiteavLog.v("LocalBroadcastManager", "  Filter did not match: ".concat(str));
                                }
                            }
                        }
                        i++;
                        action = action;
                    }
                    if (arrayList2 != null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((c$b) arrayList2.get(i2)).c = false;
                        }
                        this.c.add(new c$a(intent, arrayList2));
                        if (!this.e.hasMessages(1)) {
                            this.e.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static c a() {
        c cVar;
        synchronized (f) {
            try {
                cVar = g;
                if (cVar == null) {
                    cVar = new c(ContextUtils.getApplicationContext());
                    g = cVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }
}
