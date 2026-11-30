package defpackage;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class yz2 {
    public static final Object b = new Object();
    public static yz2 c;
    public ph0 a;

    public static yz2 c() {
        yz2 yz2Var;
        synchronized (b) {
            ew3.n(c != null, "MlKitContext has not been initialized");
            yz2Var = (yz2) ew3.k(c);
        }
        return yz2Var;
    }

    public static yz2 d(Context context) {
        yz2 yz2VarE;
        synchronized (b) {
            yz2VarE = e(context, ow4.a);
        }
        return yz2VarE;
    }

    public static yz2 e(Context context, Executor executor) {
        yz2 yz2Var;
        synchronized (b) {
            ew3.n(c == null, "MlKitContext is already initialized");
            yz2 yz2Var2 = new yz2();
            c = yz2Var2;
            Context contextF = f(context);
            ph0 ph0VarC = ph0.d(executor).b(ih0.b(contextF, MlKitComponentDiscoveryService.class).a()).a(qg0.l(contextF, Context.class, new Class[0])).a(qg0.l(yz2Var2, yz2.class, new Class[0])).c();
            yz2Var2.a = ph0VarC;
            ph0VarC.g(true);
            yz2Var = c;
        }
        return yz2Var;
    }

    public static Context f(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    public Object a(Class cls) {
        ew3.n(c == this, "MlKitContext has been deleted");
        ew3.k(this.a);
        return this.a.get(cls);
    }

    public Context b() {
        return (Context) a(Context.class);
    }
}
