package defpackage;

import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class if2$b$b implements BiConsumer, Consumer {
    public final oe2$a a;
    public final List b;
    public final /* synthetic */ if2$b c;

    public if2$b$b(if2$b if2_b, oe2$a oe2_a, List list) {
        this.c = if2_b;
        this.a = oe2_a;
        this.b = list;
    }

    @Override // java.util.function.Consumer
    public void accept(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj instanceof Map) {
            ((Map) obj).forEach(this);
            return;
        }
        if (obj instanceof List) {
            ((List) obj).forEach(this);
            return;
        }
        be3 be3VarL = this.a.a.g().l(obj.getClass());
        boolean z = be3VarL instanceof ce3;
        if2$b if2_b = this.c;
        if (!z) {
            if (if2_b.b == if2$b.c) {
                this.b.add(obj);
                return;
            }
            return;
        }
        gm1 fieldWriter = be3VarL.getFieldWriter(if2_b.b);
        if (fieldWriter != null) {
            Object objA = fieldWriter.a(obj);
            if (objA != null) {
                this.b.add(objA);
                return;
            }
            return;
        }
        for (int i = 0; i < be3VarL.getFieldWriters().size(); i++) {
            accept(((gm1) be3VarL.getFieldWriters().get(i)).a(obj));
        }
    }

    @Override // java.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        if (this.c.a.equals(obj)) {
            this.b.add(obj2);
        }
        if (obj2 instanceof Map) {
            ((Map) obj2).forEach(this);
        } else if (obj2 instanceof List) {
            ((List) obj2).forEach(this);
        } else if (this.c.b == if2$b.c) {
            this.b.add(obj2);
        }
    }
}
