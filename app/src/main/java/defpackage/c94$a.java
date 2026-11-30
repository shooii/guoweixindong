package defpackage;

import android.content.Context;
import android.view.OrientationEventListener;
import android.view.WindowManager;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c94$a extends OrientationEventListener {
    public final /* synthetic */ c94 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c94$a(c94 c94Var, Context context, int i) {
        super(context, i);
        this.a = c94Var;
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i) {
        int rotation;
        WindowManager windowManagerA = c94.a(this.a);
        b94 b94VarB = c94.b(this.a);
        if (c94.a(this.a) == null || b94VarB == null || (rotation = windowManagerA.getDefaultDisplay().getRotation()) == c94.c(this.a)) {
            return;
        }
        c94.d(this.a, rotation);
        b94VarB.a(rotation);
    }
}
