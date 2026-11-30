package cn.jiguang.commons.p001c;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class d {
    public String a;
    public long c;
    public int d;
    public List f = new ArrayList();
    public List e = new ArrayList();
    public List g = new ArrayList();
    public List h = new ArrayList();

    public JSONObject a(int i) {
        try {
            if (this.c == 0 && this.f.isEmpty() && this.g.isEmpty()) {
                return null;
            }
            JSONObject jSONObjectPut = new JSONObject().put("pkg", a(this.a, i));
            long j = this.c;
            if (j > 0) {
                jSONObjectPut.put("active_duration", j);
            }
            if (this.f.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = this.f.iterator();
                while (it.hasNext()) {
                    long jLongValue = ((Long) it.next()).longValue();
                    if (jLongValue > 0) {
                        jSONArray.put(jLongValue);
                    }
                }
                jSONObjectPut.put("active_time", jSONArray);
            }
            if (this.e.size() > 0) {
                JSONArray jSONArray2 = new JSONArray();
                for (Integer num : this.e) {
                    if (num.intValue() > 0) {
                        jSONArray2.put(num);
                    }
                }
                jSONObjectPut.put("source", jSONArray2);
            }
            if (this.g.size() > 0) {
                JSONArray jSONArray3 = new JSONArray();
                for (String str : this.g) {
                    if (!TextUtils.isEmpty(str)) {
                        jSONArray3.put(str);
                    }
                }
                jSONObjectPut.put("page_name", jSONArray3);
            }
            jSONObjectPut.put("launch_count", this.d);
            return jSONObjectPut;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static CharSequence a(CharSequence charSequence, int i) {
        return (i < 0 || i >= charSequence.length()) ? charSequence : charSequence.subSequence(0, i);
    }
}
