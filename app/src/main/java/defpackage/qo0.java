package defpackage;

import android.util.Log;
import com.bumptech.glide.load.data.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qo0 {
    public final Class a;
    public final List b;
    public final i74 c;
    public final rv3 d;
    public final String e;

    public qo0(Class cls, Class cls2, Class cls3, List list, i74 i74Var, rv3 rv3Var) {
        this.a = cls;
        this.b = list;
        this.c = i74Var;
        this.d = rv3Var;
        this.e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public u64 a(a aVar, int i, int i2, jn3 jn3Var, qo0$a qo0_a) {
        return this.c.a(qo0_a.a(b(aVar, i, i2, jn3Var)), jn3Var);
    }

    public final u64 b(a aVar, int i, int i2, jn3 jn3Var) {
        List list = (List) cw3.d(this.d.acquire());
        try {
            return c(aVar, i, i2, jn3Var, list);
        } finally {
            this.d.a(list);
        }
    }

    public final u64 c(a aVar, int i, int i2, jn3 jn3Var, List list) throws yx1 {
        int size = this.b.size();
        u64 u64VarB = null;
        for (int i3 = 0; i3 < size; i3++) {
            a74 a74Var = (a74) this.b.get(i3);
            try {
                if (a74Var.a(aVar.a(), jn3Var)) {
                    u64VarB = a74Var.b(aVar.a(), i, i2, jn3Var);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + a74Var, e);
                }
                list.add(e);
            }
            if (u64VarB != null) {
                break;
            }
        }
        if (u64VarB != null) {
            return u64VarB;
        }
        throw new yx1(this.e, new ArrayList(list));
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.a + ", decoders=" + this.b + ", transcoder=" + this.c + '}';
    }
}
