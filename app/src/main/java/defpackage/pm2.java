package defpackage;

import com.bumptech.glide.load.data.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class pm2 {
    public final Class a;
    public final rv3 b;
    public final List c;
    public final String d;

    public pm2(Class cls, Class cls2, Class cls3, List list, rv3 rv3Var) {
        this.a = cls;
        this.b = rv3Var;
        this.c = (List) cw3.c(list);
        this.d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public u64 a(a aVar, jn3 jn3Var, int i, int i2, qo0$a qo0_a) {
        List list = (List) cw3.d(this.b.acquire());
        try {
            return b(aVar, jn3Var, i, i2, qo0_a, list);
        } finally {
            this.b.a(list);
        }
    }

    public final u64 b(a aVar, jn3 jn3Var, int i, int i2, qo0$a qo0_a, List list) throws yx1 {
        int size = this.c.size();
        u64 u64VarA = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                u64VarA = ((qo0) this.c.get(i3)).a(aVar, i, i2, jn3Var, qo0_a);
            } catch (yx1 e) {
                list.add(e);
            }
            if (u64VarA != null) {
                break;
            }
        }
        if (u64VarA != null) {
            return u64VarA;
        }
        throw new yx1(this.d, new ArrayList(list));
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.c.toArray()) + '}';
    }
}
