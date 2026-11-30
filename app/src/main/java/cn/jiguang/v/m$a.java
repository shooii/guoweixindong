package cn.jiguang.v;

import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class m$a {
    private int a;
    private int b;

    private m$a(int i) {
        this.a = i;
    }

    private JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mode", this.a);
            jSONObject.put("state", this.b);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    public static m$a a(int i, long j, long j2) {
        m$a m_a = new m$a(i);
        m_a.a(j, j2);
        return m_a;
    }

    public static /* synthetic */ JSONObject a(m$a m_a) {
        return m_a.a();
    }

    private void a(long j, long j2) {
        this.b = Math.abs(j - j2) > 300 ? 1 : 0;
    }
}
