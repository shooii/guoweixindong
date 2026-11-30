package cn.jiguang.y;

import android.text.TextUtils;
import cn.jiguang.av.i;
import cn.jiguang.av.m;
import java.io.File;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    public long a;
    public JSONObject b;
    private File c;
    private JSONObject d;
    private boolean e;
    private boolean f;

    private d(File file, JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        this.c = file;
        this.d = jSONObject;
        this.b = jSONObject2;
        this.a = file.length();
        this.f = z;
        this.e = z;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0044 A[Catch: all -> 0x0079, TryCatch #0 {all -> 0x0079, blocks: (B:4:0x0005, B:6:0x0011, B:7:0x001e, B:9:0x0024, B:10:0x002e, B:12:0x003e, B:14:0x0044, B:15:0x0047, B:17:0x0056, B:18:0x005d, B:23:0x0074, B:21:0x0069), top: B:26:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0056 A[Catch: all -> 0x0079, TryCatch #0 {all -> 0x0079, blocks: (B:4:0x0005, B:6:0x0011, B:7:0x001e, B:9:0x0024, B:10:0x002e, B:12:0x003e, B:14:0x0044, B:15:0x0047, B:17:0x0056, B:18:0x005d, B:23:0x0074, B:21:0x0069), top: B:26:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0069 A[Catch: all -> 0x0079, TryCatch #0 {all -> 0x0079, blocks: (B:4:0x0005, B:6:0x0011, B:7:0x001e, B:9:0x0024, B:10:0x002e, B:12:0x003e, B:14:0x0044, B:15:0x0047, B:17:0x0056, B:18:0x005d, B:23:0x0074, B:21:0x0069), top: B:26:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0074 A[Catch: all -> 0x0079, TRY_LEAVE, TryCatch #0 {all -> 0x0079, blocks: (B:4:0x0005, B:6:0x0011, B:7:0x001e, B:9:0x0024, B:10:0x002e, B:12:0x003e, B:14:0x0044, B:15:0x0047, B:17:0x0056, B:18:0x005d, B:23:0x0074, B:21:0x0069), top: B:26:0x0005 }] */
    public boolean a(d dVar, File file) {
        File file2;
        boolean zEquals;
        if (dVar != null) {
            try {
                if (this.a + dVar.a <= 40960) {
                    JSONArray jSONArray = this.d.getJSONArray("content");
                    JSONArray jSONArray2 = dVar.d.getJSONArray("content");
                    for (int i = 0; i < jSONArray2.length(); i++) {
                        jSONArray.put(jSONArray2.getJSONObject(i));
                    }
                    this.a += dVar.a;
                    this.e = true;
                    i.b(dVar.c);
                    return true;
                }
                if (!file.exists()) {
                    file.mkdirs();
                }
                file2 = new File(file, this.c.getName());
                if (this.f) {
                    m.a(this.d, this.b);
                }
                zEquals = this.c.equals(file2);
                if (this.e || !zEquals) {
                    i.b(file2, this.d.toString());
                }
                if (!zEquals) {
                    i.b(this.c);
                }
            } catch (Throwable unused) {
            }
        } else {
            if (!file.exists()) {
                file.mkdirs();
            }
            file2 = new File(file, this.c.getName());
            if (this.f) {
                m.a(this.d, this.b);
            }
            zEquals = this.c.equals(file2);
            if (this.e) {
                i.b(file2, this.d.toString());
            } else {
                i.b(file2, this.d.toString());
            }
            if (!zEquals) {
                i.b(this.c);
            }
        }
        return false;
    }

    public static d a(File file, JSONObject jSONObject) {
        JSONObject jSONObjectA = a(file);
        if (jSONObjectA != null) {
            return new d(file, jSONObjectA, jSONObject, true);
        }
        i.b(file);
        return null;
    }

    public static JSONObject a(File file) {
        JSONObject jSONObject;
        JSONArray jSONArrayOptJSONArray;
        try {
            String strC = i.c(file);
            if (TextUtils.isEmpty(strC) || (jSONArrayOptJSONArray = (jSONObject = new JSONObject(strC)).optJSONArray("content")) == null || jSONArrayOptJSONArray.length() <= 0) {
                return null;
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static d a(File file, Set<String> set) {
        JSONObject jSONObjectA = a(file);
        if (jSONObjectA != null) {
            return new d(file, jSONObjectA, m.a(jSONObjectA, set), false);
        }
        i.b(file);
        return null;
    }
}
