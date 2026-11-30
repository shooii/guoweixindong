package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class kz6 implements ez6 {
    public final List a;

    public kz6(Context context, iz6 iz6Var) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        if (iz6Var.c()) {
            arrayList.add(new e07(context, iz6Var));
        }
    }

    @Override // defpackage.ez6
    public final void a(cz6 cz6Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ez6) it.next()).a(cz6Var);
        }
    }
}
