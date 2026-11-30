package defpackage;

import com.huawei.hms.push.constant.RemoteMessageConst;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class pp5$a extends km5 {
    public final /* synthetic */ int b;
    public final /* synthetic */ pp5 c;

    public pp5$a(pp5 pp5Var, int i) {
        this.c = pp5Var;
        this.b = i;
    }

    @Override // defpackage.km5
    public final void a() {
        int i;
        StringBuilder sb = new StringBuilder("http://");
        sb.append(wp5.I());
        sb.append("?host=dualstack-a.apilocate.amap.com&query=");
        sb.append(this.b == pp5.l ? 6 : 4);
        String string = sb.toString();
        qp5 qp5Var = new qp5();
        qp5Var.L(string);
        qp5Var.N(string);
        qp5Var.d(fl5$a.SINGLE);
        qp5Var.f(fl5$c.HTTP);
        try {
            al5.b();
            JSONObject jSONObject = new JSONObject(new String(al5.c(qp5Var).a));
            String[] strArrI = pp5.i(jSONObject.optJSONArray("ips"), pp5.k);
            if (strArrI != null && strArrI.length > 0 && !pp5.h(strArrI, pp5.c(this.c, pp5.k).d())) {
                pp5.c(this.c, pp5.k).c(strArrI);
                pp5.k(this.c, pp5.k);
            }
            String[] strArrI2 = pp5.i(jSONObject.optJSONArray("ipsv6"), pp5.l);
            if (strArrI2 != null && strArrI2.length > 0 && !pp5.h(strArrI2, pp5.c(this.c, pp5.l).d())) {
                pp5.c(this.c, pp5.l).c(strArrI2);
                pp5.k(this.c, pp5.l);
            }
            if ((jSONObject.has("ips") || jSONObject.has("ipsv6")) && jSONObject.has(RemoteMessageConst.TTL) && (i = jSONObject.getInt(RemoteMessageConst.TTL)) > 30) {
                pp5.a(this.c, i * 1000);
            }
        } catch (Throwable th) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("key", "dnsError");
                jSONObject2.put("reason", th.getMessage());
            } catch (Throwable unused) {
            }
            dq5.n(pp5.b(this.c), "O018", jSONObject2);
        }
    }
}
