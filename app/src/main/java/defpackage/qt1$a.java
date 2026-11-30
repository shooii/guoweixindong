package defpackage;

import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qt1$a implements w2 {
    public final /* synthetic */ qt1 a;

    public qt1$a(qt1 qt1Var) {
        this.a = qt1Var;
    }

    @Override // defpackage.w2
    public /* bridge */ /* synthetic */ void a(Object obj) {
        b((Map) obj);
    }

    public void b(Map map) {
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        qt1$l qt1_l = (qt1$l) this.a.G.pollFirst();
        if (qt1_l == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
            return;
        }
        String str = qt1_l.a;
        int i2 = qt1_l.b;
        ws1 ws1VarI = qt1.f(this.a).i(str);
        if (ws1VarI != null) {
            ws1VarI.N0(i2, strArr, iArr);
            return;
        }
        Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
    }
}
