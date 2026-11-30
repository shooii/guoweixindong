package defpackage;

import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.c;
import androidx.camera.core.e;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class dh2 implements wm3 {
    public ap3 a(ap3 ap3Var) {
        e eVar = new e(p72.a(ap3Var.h().getWidth(), ap3Var.h().getHeight(), 256, 2));
        c cVarB = ImageProcessingUtil.b(eVar, (byte[]) ap3Var.c());
        eVar.j();
        Objects.requireNonNull(cVarB);
        la1 la1VarD = ap3Var.d();
        Objects.requireNonNull(la1VarD);
        return ap3.j(cVarB, la1VarD, ap3Var.b(), ap3Var.f(), ap3Var.g(), ap3Var.a());
    }

    @Override // defpackage.wm3
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        return a((ap3) obj);
    }
}
