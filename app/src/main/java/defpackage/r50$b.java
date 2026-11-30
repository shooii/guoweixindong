package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class r50$b implements gi3$a {
    public final /* synthetic */ r50 a;

    public r50$b(r50 r50Var) {
        this.a = r50Var;
    }

    @Override // defpackage.gi3$a
    public /* bridge */ /* synthetic */ void a(Object obj) {
        b((List) obj);
    }

    public void b(List list) {
        r40 r40VarE;
        List listK;
        if (r50.g(this.a).get() && (r40VarE = r50.e(this.a)) != null) {
            if (list != null) {
                List list2 = list;
                listK = new ArrayList(if0.u(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    listK.add(((u40) it.next()).c());
                }
            } else {
                listK = hf0.k();
            }
            try {
                r40VarE.e(listK);
                Set<String> setD = r40VarE.d();
                setD.getClass();
                ArrayList arrayList = new ArrayList(if0.u(setD, 10));
                for (String str : setD) {
                    u40$a u40_a = u40.c;
                    str.getClass();
                    arrayList.add(u40$a.d(u40_a, str, null, null, 6, null));
                }
                r50.h(this.a, arrayList);
            } catch (Exception e) {
                wn2.d("CameraPresencePrvdr", "CameraFactory failed to update. Triggering refresh.", e);
                gi3 gi3VarF = r50.f(this.a);
                if (gi3VarF != null) {
                    gi3VarF.a();
                }
            }
        }
    }

    @Override // defpackage.gi3$a
    public void onError(Throwable th) {
        th.getClass();
        if (r50.g(this.a).get()) {
            wn2.d("CameraPresencePrvdr", "Error from source camera presence observable. Triggering refresh.", th);
            gi3 gi3VarF = r50.f(this.a);
            if (gi3VarF != null) {
                gi3VarF.a();
            }
        }
    }
}
