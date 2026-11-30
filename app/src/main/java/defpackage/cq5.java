package defpackage;

import android.content.Context;
import android.content.SharedPreferences$Editor;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map$Entry;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class cq5 {
    public static cq5 h;
    public static long i;
    public File b;
    public String c;
    public Context d;
    public boolean e;
    public LinkedHashMap a = new LinkedHashMap();
    public String f = "";
    public String g = null;

    public cq5(Context context) {
        this.c = null;
        Context applicationContext = context.getApplicationContext();
        this.d = applicationContext;
        String path = applicationContext.getFilesDir().getPath();
        if (this.c == null) {
            this.c = gq5.e0(this.d);
        }
        try {
            this.b = new File(path, "reportRecorder");
        } catch (Throwable th) {
            ko5.a(th);
        }
        f();
    }

    public static synchronized cq5 a(Context context) {
        cq5 cq5Var;
        cq5Var = h;
        if (cq5Var == null) {
            cq5Var = new cq5(context);
            h = cq5Var;
        }
        return cq5Var;
    }

    public final synchronized void b() {
        if (this.e) {
            g();
            this.e = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:3:0x0001, B:5:0x000b, B:14:0x002d, B:15:0x003c, B:17:0x0042, B:23:0x005f, B:24:0x0063, B:26:0x006a, B:27:0x0078, B:31:0x0080, B:33:0x0087, B:36:0x008f, B:39:0x009d, B:41:0x00c3, B:43:0x00cb, B:45:0x00d2, B:46:0x00d5, B:40:0x00b8, B:10:0x0019, B:12:0x0023, B:18:0x0048), top: B:59:0x0001, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0042 A[Catch: all -> 0x0016, TRY_LEAVE, TryCatch #1 {all -> 0x0016, blocks: (B:3:0x0001, B:5:0x000b, B:14:0x002d, B:15:0x003c, B:17:0x0042, B:23:0x005f, B:24:0x0063, B:26:0x006a, B:27:0x0078, B:31:0x0080, B:33:0x0087, B:36:0x008f, B:39:0x009d, B:41:0x00c3, B:43:0x00cb, B:45:0x00d2, B:46:0x00d5, B:40:0x00b8, B:10:0x0019, B:12:0x0023, B:18:0x0048), top: B:59:0x0001, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x006a A[Catch: all -> 0x0016, LOOP:1: B:25:0x0068->B:26:0x006a, LOOP_END, TryCatch #1 {all -> 0x0016, blocks: (B:3:0x0001, B:5:0x000b, B:14:0x002d, B:15:0x003c, B:17:0x0042, B:23:0x005f, B:24:0x0063, B:26:0x006a, B:27:0x0078, B:31:0x0080, B:33:0x0087, B:36:0x008f, B:39:0x009d, B:41:0x00c3, B:43:0x00cb, B:45:0x00d2, B:46:0x00d5, B:40:0x00b8, B:10:0x0019, B:12:0x0023, B:18:0x0048), top: B:59:0x0001, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0063 A[EDGE_INSN: B:64:0x0063->B:24:0x0063 BREAK  A[LOOP:0: B:15:0x003c->B:66:0x003c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x003c A[SYNTHETIC] */
    public final synchronized void c(AMapLocation aMapLocation) {
        ArrayList arrayList;
        Iterator it;
        int size;
        int i2;
        try {
            if (!this.a.containsKey(this.f) && this.a.size() >= 8) {
                arrayList = new ArrayList();
                it = this.a.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(((Map$Entry) it.next()).getKey());
                    if (arrayList.size() == this.a.size() - 7) {
                        break;
                        break;
                    }
                }
                size = arrayList.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    this.a.remove((String) obj);
                }
            } else if (this.a.containsKey(this.f) && this.a.size() >= 9) {
                arrayList = new ArrayList();
                it = this.a.entrySet().iterator();
                while (it.hasNext()) {
                    try {
                        arrayList.add(((Map$Entry) it.next()).getKey());
                        if (arrayList.size() == this.a.size() - 7) {
                            break;
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
                size = arrayList.size();
                i2 = 0;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    this.a.remove((String) obj2);
                }
            }
            if (aMapLocation.getErrorCode() != 0) {
                return;
            }
            if (aMapLocation.getLocationType() != 6 && aMapLocation.getLocationType() != 5) {
                boolean zContainsKey = this.a.containsKey(this.f);
                LinkedHashMap linkedHashMap = this.a;
                if (zContainsKey) {
                    long jLongValue = ((Long) linkedHashMap.get(this.f)).longValue() + 1;
                    i = jLongValue;
                    this.a.put(this.f, Long.valueOf(jLongValue));
                } else {
                    linkedHashMap.put(this.f, 1L);
                    i = 1L;
                }
                long j = i;
                if (j != 0 && j % 100 == 0) {
                    b();
                }
                this.e = true;
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final synchronized void d() {
        try {
            if (e(this.d)) {
                for (Map$Entry map$Entry : this.a.entrySet()) {
                    try {
                        if (!this.f.equals(map$Entry.getKey())) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("param_long_first", map$Entry.getKey());
                            jSONObject.put("param_long_second", map$Entry.getValue());
                            dq5.n(this.d, "O023", jSONObject);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final boolean e(Context context) {
        String strE = this.g;
        if (strE == null) {
            strE = eq5.e(context, "pref", "lastavedate", "0");
            this.g = strE;
        }
        if (strE.equals(this.f)) {
            return false;
        }
        SharedPreferences$Editor sharedPreferences$EditorC = eq5.c(context, "pref");
        eq5.j(sharedPreferences$EditorC, "lastavedate", this.f);
        eq5.f(sharedPreferences$EditorC);
        this.g = this.f;
        return true;
    }

    public final synchronized void f() {
        LinkedHashMap linkedHashMap = this.a;
        if (linkedHashMap == null || linkedHashMap.size() <= 0) {
            try {
                this.f = new SimpleDateFormat("yyyyMMdd").format(new Date(System.currentTimeMillis()));
                Iterator it = gq5.l(this.b).iterator();
                while (it.hasNext()) {
                    try {
                        String[] strArrSplit = new String(lp5.h(xq5.g((String) it.next()), this.c), "UTF-8").split(",");
                        if (strArrSplit != null && strArrSplit.length > 1) {
                            this.a.put(strArrSplit[0], Long.valueOf(Long.parseLong(strArrSplit[1])));
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    public final void g() {
        try {
            StringBuilder sb = new StringBuilder();
            for (Map$Entry map$Entry : this.a.entrySet()) {
                try {
                    sb.append(xq5.f(lp5.e((((String) map$Entry.getKey()) + "," + map$Entry.getValue()).getBytes("UTF-8"), this.c)) + "\n");
                } catch (UnsupportedEncodingException e) {
                    e.printStackTrace();
                }
            }
            String string = sb.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            gq5.m(this.b, string);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
