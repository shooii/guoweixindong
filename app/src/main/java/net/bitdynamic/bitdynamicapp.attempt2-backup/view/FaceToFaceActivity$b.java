package net.bitdynamic.bitdynamicapp.view;

import defpackage.*;
import defpackage.dh1;
import defpackage.es3;
import defpackage.fy1;
import defpackage.nw3;
import defpackage.r05;
import java.util.TimerTask;
import net.bitdynamic.bitdynamicapp.R.string;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class FaceToFaceActivity$b extends TimerTask {
    public final /* synthetic */ FaceToFaceActivity a;

    public FaceToFaceActivity$b(FaceToFaceActivity faceToFaceActivity) {
        this.a = faceToFaceActivity;
    }

    public static /* synthetic */ void a(FaceToFaceActivity$b faceToFaceActivity$b) {
        faceToFaceActivity$b.b();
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
        boolean zD1 = FaceToFaceActivity.D1(this.a);
        FaceToFaceActivity faceToFaceActivity = this.a;
        if (zD1) {
            FaceToFaceActivity.M1(faceToFaceActivity, FaceToFaceActivity.G1(faceToFaceActivity) + 1);
            FaceToFaceActivity.O1(this.a);
            if (FaceToFaceActivity.G1(this.a) >= new nw3().j()) {
                FaceToFaceActivity.J1(this.a, false);
                FaceToFaceActivity.Q1(this.a);
                db dbVar = this.a;
                r05.f(dbVar, dbVar.getString(R.string.G2));
                return;
            }
            return;
        }
        FaceToFaceActivity.H1(faceToFaceActivity, FaceToFaceActivity.x1(faceToFaceActivity) - 1);
        FaceToFaceActivity.F1(this.a).setText(String.valueOf(FaceToFaceActivity.x1(this.a)));
        if (FaceToFaceActivity.x1(this.a) <= 0) {
            if (FaceToFaceActivity.y1(this.a) != null) {
                FaceToFaceActivity.y1(this.a).dismiss();
                FaceToFaceActivity.I1(this.a, null);
                FaceToFaceActivity.H1(this.a, 0);
            }
            FaceToFaceActivity.K1(this.a, true);
            FaceToFaceActivity.N1(this.a, false);
            if (fy1.F && FaceToFaceActivity.E1(this.a) == null) {
                FaceToFaceActivity.L1(this.a, new es3());
            }
        }
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public void run() {
        this.a.runOnUiThread(new dh1(this));
    }
}
