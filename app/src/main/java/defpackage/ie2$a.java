package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class ie2$a implements Consumer {
    public final Annotation a;
    public String b;

    public ie2$a(Annotation annotation) {
        this.a = annotation;
    }

    public void a(Method method) {
        if ("name".equals(method.getName())) {
            try {
                String str = (String) method.invoke(this.a, null);
                if (str.isEmpty()) {
                    return;
                }
                this.b = str;
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
    }

    @Override // java.util.function.Consumer
    public /* bridge */ /* synthetic */ void accept(Object obj) {
        a((Method) obj);
    }
}
