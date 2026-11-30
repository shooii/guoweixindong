package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class if2$b$c implements Consumer {
    public final oe2$a a;
    public final List b;
    public final int c;

    public if2$b$c(oe2$a oe2_a, List list, int i) {
        this.a = oe2_a;
        this.b = list;
        this.c = i;
    }

    public static /* synthetic */ Object a(Object obj, Object obj2) {
        return ((gm1) obj2).a(obj);
    }

    public static /* synthetic */ List b() {
        return new ArrayList();
    }

    @Override // java.util.function.Consumer
    public void accept(Object obj) {
        if (this.c >= 2048) {
            he2.a("level too large");
            return;
        }
        if (obj instanceof Map) {
            Collection collectionValues = ((Map) obj).values();
            this.b.addAll(collectionValues);
            collectionValues.forEach(this);
        } else if (obj instanceof Collection) {
            Collection collection = (Collection) obj;
            this.b.addAll(collection);
            collection.forEach(this);
        } else if (obj != null) {
            be3 be3VarL = this.a.a.g().l(obj.getClass());
            if (be3VarL instanceof ce3) {
                accept(((List) Optional.ofNullable(((ce3) be3VarL).getFieldWriters()).orElseGet(new jf2())).stream().filter(new kf2()).map(new lf2(obj)).collect(Collectors.toList()));
            }
        }
    }
}
