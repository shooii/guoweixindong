package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import android.os.Handler;
import android.os.Looper;
import defpackage.r05;
import defpackage.u8;
import defpackage.v8;
import java.util.TimerTask;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class AiVoiceChatActivity$e extends TimerTask {
    public final /* synthetic */ AiVoiceChatActivity a;

    public AiVoiceChatActivity$e(AiVoiceChatActivity aiVoiceChatActivity) {
        this.a = aiVoiceChatActivity;
    }

    public static /* synthetic */ void a(AiVoiceChatActivity$e aiVoiceChatActivity$e) {
        aiVoiceChatActivity$e.b();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType.PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final /* synthetic */ void b() {
        AiVoiceChatActivity aiVoiceChatActivity = this.a;
        AiVoiceChatActivity.q1(aiVoiceChatActivity, AiVoiceChatActivity.n1(aiVoiceChatActivity) + 1);
        AiVoiceChatActivity aiVoiceChatActivity2 = this.a;
        AiVoiceChatActivity.t1(aiVoiceChatActivity2, AiVoiceChatActivity.n1(aiVoiceChatActivity2));
        if (AiVoiceChatActivity.n1(this.a) >= AiVoiceChatActivity.k1(this.a).i()) {
            db dbVar = this.a;
            r05.f(dbVar, dbVar.getString(R.string.G2));
            AiVoiceChatActivity.u1(this.a);
            new Handler(Looper.getMainLooper()).postDelayed(new v8(this.a), 200L);
        }
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.a.runOnUiThread(new u8(this));
    }
}
