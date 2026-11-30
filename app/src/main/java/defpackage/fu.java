package defpackage;

import android.os.Bundle;
import com.google.common.collect.p;
import com.google.common.collect.p$a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class fu {
    public static p a(uv1 uv1Var, List list) {
        p$a p_aBuilder = p.builder();
        for (int i = 0; i < list.size(); i++) {
            p_aBuilder.j(uv1Var.apply((Bundle) fw3.n((Bundle) list.get(i))));
        }
        return p_aBuilder.n();
    }

    public static ArrayList b(Collection collection, uv1 uv1Var) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) uv1Var.apply(it.next()));
        }
        return arrayList;
    }
}
