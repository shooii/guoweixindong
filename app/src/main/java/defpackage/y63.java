package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface y63 {
    void a(pi1 pi1Var, Class cls, Method method, int i, Parameter parameter);

    void b(pi1 pi1Var, Class cls, Method method);

    void c(pi1 pi1Var, Class cls, Constructor constructor, int i, Parameter parameter);

    void getBeanInfo(ip ipVar, Class cls);

    void getFieldInfo(pi1 pi1Var, Class cls, Field field);
}
