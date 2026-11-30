package defpackage;

import java.lang.reflect.Type;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class wc3 extends gd3 {
    public static final wc3 c = new wc3();
    public static final long d = wq1.a("[String");

    public wc3() {
        super(Long[].class);
    }

    @Override // defpackage.w63
    public Object createInstance(Collection collection) {
        String[] strArr = new String[collection.size()];
        int i = 0;
        for (Object obj : collection) {
            strArr[i] = obj == null ? null : obj instanceof String ? (String) obj : obj.toString();
            i++;
        }
        return strArr;
    }

    @Override // defpackage.gd3, defpackage.w63
    public /* bridge */ /* synthetic */ Class getObjectClass() {
        return super.getObjectClass();
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        return xf2Var.F2();
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        return xf2Var.F2();
    }

    @Override // defpackage.gd3, defpackage.w63
    public /* bridge */ /* synthetic */ Object createInstance(long j) {
        return super.createInstance(j);
    }
}
