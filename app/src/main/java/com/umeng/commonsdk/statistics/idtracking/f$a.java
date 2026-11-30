package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class f$a {
    private Context a;
    private Set<String> b = new HashSet();

    public f$a(Context context) {
        this.a = context;
    }

    public synchronized void a() {
        try {
            if (!this.b.isEmpty()) {
                StringBuilder sb = new StringBuilder();
                Iterator<String> it = this.b.iterator();
                while (it.hasNext()) {
                    sb.append(it.next());
                    sb.append(',');
                }
                sb.deleteCharAt(sb.length() - 1);
                PreferenceWrapper.getDefault(this.a).edit().putString("invld_id", sb.toString()).commit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b() {
        String[] strArrSplit;
        String string = PreferenceWrapper.getDefault(this.a).getString("invld_id", null);
        if (!TextUtils.isEmpty(string) && (strArrSplit = string.split(",")) != null) {
            for (String str : strArrSplit) {
                if (!TextUtils.isEmpty(str)) {
                    this.b.add(str);
                }
            }
        }
    }

    public void c(String str) {
        this.b.remove(str);
    }

    public synchronized void b(String str) {
        this.b.add(str);
    }

    public synchronized boolean a(String str) {
        return !this.b.contains(str);
    }
}
