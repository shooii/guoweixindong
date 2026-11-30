package cn.jiguang.r;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.u.g;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.HashMap;
import java.util.Map;
import java.util.Map$Entry;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class b {
    private Context a;
    private int b;
    private String c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private Map<String, Integer> j;
    private String k;

    public b(Context context, a aVar, int i, int i2) {
        if (aVar != null) {
            this.b = aVar.k;
            this.c = aVar.l;
        }
        this.a = context;
        a(i, i2);
        this.j = new HashMap();
        this.k = g.a(context);
    }

    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.b = jSONObject.optInt("type");
        this.c = jSONObject.optString("cl");
        this.e = jSONObject.optInt("p_ver");
        this.d = jSONObject.optInt("plugin_id");
        this.f = jSONObject.optInt("l_ver");
        this.g = jSONObject.optInt("cnt_start");
        this.h = jSONObject.optInt("cnt_suc");
        this.i = jSONObject.optInt("cnt_fai");
        this.k = jSONObject.optString("process_name");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(JThirdPlatFormInterface.KEY_MSG);
        this.j = new HashMap();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                this.j.put(jSONObjectOptJSONObject.optString("error_msg"), Integer.valueOf(jSONObjectOptJSONObject.optInt("count")));
            }
        }
    }

    public boolean b() {
        Context context;
        if (TextUtils.isEmpty(this.k) || (context = this.a) == null) {
            return false;
        }
        return !this.k.equals(context.getPackageName());
    }

    public void c() {
        this.g++;
    }

    public void d() {
        this.h++;
    }

    public String e() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cl", this.c);
            jSONObject.put("type", this.b);
            jSONObject.put("p_ver", this.e);
            jSONObject.put("plugin_id", this.d);
            jSONObject.put("l_ver", this.f);
            jSONObject.put("cnt_start", this.g);
            jSONObject.put("cnt_suc", this.h);
            jSONObject.put("cnt_fai", this.i);
            jSONObject.put("process_name", this.k);
            Set<Map$Entry<String, Integer>> setEntrySet = this.j.entrySet();
            JSONArray jSONArray = new JSONArray();
            for (Map$Entry<String, Integer> map$Entry : setEntrySet) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("error_msg", map$Entry.getKey());
                jSONObject2.put("count", map$Entry.getValue());
                jSONArray.put(jSONObject2);
            }
            jSONObject.put(JThirdPlatFormInterface.KEY_MSG, jSONArray);
        } catch (Throwable unused) {
        }
        return jSONObject.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            b bVar = (b) obj;
            if (a() != bVar.a() || this.e != bVar.e || this.d != bVar.d || this.f != bVar.f) {
                return false;
            }
            String str = this.c;
            String str2 = bVar.c;
            if (str == null ? str2 != null : !str.equals(str2)) {
                return false;
            }
            String str3 = this.k;
            String str4 = bVar.k;
            if (str3 != null) {
                return str3.equals(str4);
            }
            if (str4 == null) {
                return true;
            }
        }
        return false;
    }

    public String f() {
        return this.k;
    }

    public b() {
    }

    public void a(int i, int i2) {
        this.d = i;
        this.e = i2;
        String strA = cn.jiguang.q.a.a(i, 4);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        try {
            this.f = Integer.parseInt(strA);
        } catch (Throwable unused) {
        }
    }

    public void a(b bVar) {
        if (equals(bVar)) {
            this.g += bVar.g;
            this.h += bVar.h;
            this.i += bVar.i;
            for (String str : bVar.j.keySet()) {
                if (this.j.containsKey(str)) {
                    Integer num = this.j.get(str);
                    Integer num2 = bVar.j.get(str);
                    if (num != null && num2 != null) {
                        this.j.put(str, Integer.valueOf(num.intValue() + num2.intValue()));
                    }
                } else {
                    Integer num3 = bVar.j.get(str);
                    if (num3 != null) {
                        this.j.put(str, num3);
                    }
                }
            }
        }
    }

    public void a(String str) {
        this.i++;
        Integer num = this.j.get(str);
        this.j.put(str, Integer.valueOf(num == null ? 0 : num.intValue() + 1));
    }

    public int a() {
        return this.b;
    }
}
