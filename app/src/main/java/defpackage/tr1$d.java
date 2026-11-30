package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class tr1$d implements yj0 {
    public final /* synthetic */ String a;

    public tr1$d(String str) {
        this.a = str;
    }

    public void a(tr1$e tr1_e) {
        synchronized (tr1.c) {
            try {
                sh4 sh4Var = tr1.d;
                ArrayList arrayList = (ArrayList) sh4Var.get(this.a);
                if (arrayList == null) {
                    return;
                }
                sh4Var.remove(this.a);
                for (int i = 0; i < arrayList.size(); i++) {
                    ((yj0) arrayList.get(i)).accept(tr1_e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.yj0
    public /* bridge */ /* synthetic */ void accept(Object obj) {
        a((tr1$e) obj);
    }
}
