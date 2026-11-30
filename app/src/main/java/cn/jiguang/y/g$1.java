package cn.jiguang.y;

import android.content.Context;
import cn.jpush.android.api.JThirdPlatFormInterface;
import java.util.Set;
import org.json.JSONArray;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class g$1 extends cn.jiguang.au.b {
    final /* synthetic */ Object a;
    final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g$1(String str, Object obj, Context context) {
        super(str);
        this.a = obj;
        this.b = context;
    }

    @Override // cn.jiguang.au.b
    public void a() {
        try {
            JSONArray jSONArrayA = g.a(this.a);
            if (jSONArrayA == null) {
                cn.jiguang.w.f.c("ReportUtils", JThirdPlatFormInterface.KEY_DATA + this.a + " is empty");
                return;
            }
            Set setA = g.a(jSONArrayA);
            boolean zA = g.a(setA);
            Context context = this.b;
            if (zA) {
                g.a(context, jSONArrayA, setA);
            } else {
                g.b(context, jSONArrayA, setA);
            }
        } catch (Throwable unused) {
        }
    }
}
