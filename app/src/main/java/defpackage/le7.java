package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class le7 implements ie7 {
    public final List a;

    public le7(Context context, ke7 ke7Var) {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        if (ke7Var.c()) {
            arrayList.add(new af7(context, ke7Var));
        }
    }

    @Override // defpackage.ie7
    public final void a(he7 he7Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((ie7) it.next()).a(he7Var);
        }
    }
}
