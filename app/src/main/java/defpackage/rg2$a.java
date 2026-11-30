package defpackage;

import java.io.Reader;
import java.lang.reflect.Type;
import java.sql.Clob;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class rg2$a implements be3 {
    public final Class b;
    public final Function c;

    public rg2$a(Class cls) {
        if (rg2.a == null && !rg2.b) {
            try {
                rg2.a = Clob.class;
            } catch (Throwable unused) {
                rg2.b = true;
            }
        }
        Class cls2 = rg2.a;
        if (cls2 == null) {
            he2.a("class java.sql.Clob not found");
            throw null;
        }
        this.b = cls;
        try {
            this.c = ri2.d(cls2.getMethod("getCharacterStream", null));
        } catch (Throwable th) {
            od2.a("getMethod getCharacterStream error", th);
            throw null;
        }
    }

    @Override // defpackage.be3
    public void write(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        ig2Var.R1((Reader) this.c.apply(obj));
    }
}
