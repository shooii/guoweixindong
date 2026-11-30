package defpackage;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class n91 {
    public static final ExecutorService m = Executors.newCachedThreadPool();
    public boolean e;
    public boolean g;
    public boolean h;
    public List j;
    public un2 k;
    public wq2 l;
    public boolean a = true;
    public boolean b = true;
    public boolean c = true;
    public boolean d = true;
    public boolean f = true;
    public ExecutorService i = m;

    public un2 a() {
        un2 un2Var = this.k;
        return un2Var != null ? un2Var : un2$a.a();
    }

    public wq2 b() {
        wq2 wq2Var = this.l;
        if (wq2Var != null) {
            return wq2Var;
        }
        if (k9.a()) {
            return k9.b().b;
        }
        return null;
    }
}
