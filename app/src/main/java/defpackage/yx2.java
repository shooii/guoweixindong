package defpackage;

import android.content.Context;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yx2 implements gm {
    public final yx2$a a;
    public final il0 b;
    public final Map c;

    public yx2(yx2$a yx2_a, il0 il0Var) {
        this.c = new HashMap();
        this.a = yx2_a;
        this.b = il0Var;
    }

    @Override // defpackage.gm
    public synchronized p35 get(String str) {
        if (this.c.containsKey(str)) {
            return (p35) this.c.get(str);
        }
        fm fmVarB = this.a.b(str);
        if (fmVarB == null) {
            return null;
        }
        p35 p35VarCreate = fmVarB.create(this.b.a(str));
        this.c.put(str, p35VarCreate);
        return p35VarCreate;
    }

    public yx2(Context context, il0 il0Var) {
        this(new yx2$a(context), il0Var);
    }
}
