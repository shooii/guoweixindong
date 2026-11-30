package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class vi4$b implements li0$a {
    public final /* synthetic */ vi4 a;

    public vi4$b(vi4 vi4Var) {
        this.a = vi4Var;
    }

    @Override // defpackage.li0$a
    public void a(boolean z) {
        ArrayList arrayList;
        b85.a();
        synchronized (this.a) {
            arrayList = new ArrayList(this.a.b);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((li0$a) obj).a(z);
        }
    }
}
