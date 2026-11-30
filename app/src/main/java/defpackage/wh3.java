package defpackage;

import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface wh3 {
    default boolean createFieldWriters(if3 if3Var, Class cls, List list) {
        return false;
    }

    default de3 getAnnotationProcessor() {
        return null;
    }

    be3 getObjectWriter(Type type, Class cls);

    default yh3 getProvider() {
        return null;
    }

    default void init(yh3 yh3Var) {
    }
}
