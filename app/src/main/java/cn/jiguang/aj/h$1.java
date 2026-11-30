package cn.jiguang.aj;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class h$1 extends cn.jiguang.au.b {
    final /* synthetic */ Context a;
    final /* synthetic */ h b;

    public h$1(h hVar, Context context) {
        this.b = hVar;
        this.a = context;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // cn.jiguang.au.b
    public void a() {
        try {
            cn.jiguang.ak.i iVarA = h.a(this.b).a();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sentry_envelope_header", d.a(false));
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("sentry_envelope_item_header", d.a("session"));
            jSONObject2.put("sentry_envelope_item", d.a(this.a, iVarA));
            jSONArray.put(jSONObject2);
            jSONObject.put("sentry_envelope_items", jSONArray);
            jSONObject.put("type", "sentry_crash_log");
            cn.jiguang.w.f.c("SentryCrashHandler", "session is " + jSONObject.toString());
            h hVar = this.b;
            h.a(hVar, h.b(hVar));
            cn.jiguang.av.i.a(h.c(this.b), jSONObject);
            h hVar2 = this.b;
            hVar2.a(this.a, jSONObject, h.c(hVar2));
        } catch (Throwable unused) {
        }
    }
}
