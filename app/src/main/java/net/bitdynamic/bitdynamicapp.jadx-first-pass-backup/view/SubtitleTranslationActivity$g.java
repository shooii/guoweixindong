package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.fr4;
import defpackage.nw3;
import defpackage.r05;
import java.util.TimerTask;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class SubtitleTranslationActivity$g extends TimerTask {
    public final /* synthetic */ SubtitleTranslationActivity a;

    public SubtitleTranslationActivity$g(SubtitleTranslationActivity subtitleTranslationActivity) {
        this.a = subtitleTranslationActivity;
    }

    public static /* synthetic */ void a(SubtitleTranslationActivity$g subtitleTranslationActivity.g) {
        subtitleTranslationActivity.g.b();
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
        SubtitleTranslationActivity subtitleTranslationActivity = this.a;
        SubtitleTranslationActivity.k1(subtitleTranslationActivity, SubtitleTranslationActivity.i1(subtitleTranslationActivity) + 1);
        SubtitleTranslationActivity.n1(this.a);
        if (SubtitleTranslationActivity.i1(this.a) >= new nw3().j()) {
            try {
                db dbVar = this.a;
                r05.a(dbVar, dbVar.getString(R.string.G2), 1);
                this.a.p2();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.a.runOnUiThread(new fr4(this));
    }
}
