package defpackage;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class qg4$a extends qg4$g {
    public final /* synthetic */ List c;
    public final /* synthetic */ Matrix d;
    public final /* synthetic */ qg4 e;

    public qg4$a(qg4 qg4Var, List list, Matrix matrix) {
        this.e = qg4Var;
        this.c = list;
        this.d = matrix;
    }

    @Override // defpackage.qg4$g
    public void b(Matrix matrix, ng4 ng4Var, int i, Canvas canvas) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((qg4$g) it.next()).b(this.d, ng4Var, i, canvas);
        }
    }
}
