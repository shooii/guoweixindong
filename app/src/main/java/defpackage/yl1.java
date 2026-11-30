package defpackage;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class yl1 extends tl1 {
    public yl1(String str, Type type, Class cls, int i, long j, String str2, Locale locale, Object obj, eg2 eg2Var, Method method, Field field, BiConsumer biConsumer) {
        super(str, type, cls, i, j, str2, locale, obj, eg2Var, method, field, biConsumer);
    }

    @Override // defpackage.tl1, defpackage.ri1
    public void c(Object obj, Object obj2) {
        eg2 eg2Var = this.l;
        if (eg2Var != null) {
            eg2Var.j(obj2);
        }
        if (obj2 != null || (this.e & xf2$d.IgnoreSetNullValue.mask) == 0) {
            if (obj2 instanceof Collection) {
                Collection collection = (Collection) obj2;
                Iterator it = collection.iterator();
                int i = 0;
                while (it.hasNext()) {
                    if (it.next() == null) {
                        i++;
                    }
                }
                if (i == collection.size()) {
                    obj2 = new StackTraceElement[0];
                } else {
                    StackTraceElement[] stackTraceElementArr = new StackTraceElement[collection.size()];
                    collection.toArray(stackTraceElementArr);
                    obj2 = stackTraceElementArr;
                }
            }
            this.x.accept(obj, obj2);
        }
    }
}
