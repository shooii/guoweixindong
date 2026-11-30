package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface ed3 {
    default y63 getAnnotationProcessor() {
        return null;
    }

    default void getBeanInfo(ip ipVar, Class cls) {
        y63 annotationProcessor = getAnnotationProcessor();
        if (annotationProcessor != null) {
            annotationProcessor.getBeanInfo(ipVar, cls);
        }
    }

    default void getFieldInfo(pi1 pi1Var, Class cls, Field field) {
        y63 annotationProcessor = getAnnotationProcessor();
        if (annotationProcessor != null) {
            annotationProcessor.getFieldInfo(pi1Var, cls, field);
        }
    }

    w63 getObjectReader(hd3 hd3Var, Type type);

    default w63 getObjectReader(Type type) {
        return null;
    }

    default hd3 getProvider() {
        return null;
    }

    default void init(hd3 hd3Var) {
    }
}
