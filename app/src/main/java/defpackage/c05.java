package defpackage;

import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class c05 implements Function {
    public final Boolean a;

    public c05(Boolean bool) {
        this.a = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.function.Function
    public Object apply(Object obj) {
        if (obj == null) {
            return this.a;
        }
        if (obj instanceof Boolean) {
            return obj;
        }
        if (obj instanceof Number) {
            return Boolean.valueOf(((Number) obj).intValue() == 1);
        }
        if (obj instanceof String) {
            switch ((String) obj) {
                case "F":
                case "N":
                case "NO":
                case "No":
                case "no":
                case "FALSE":
                case "False":
                case "false":
                    return Boolean.FALSE;
                case "T":
                case "Y":
                case "YES":
                case "Yes":
                case "yes":
                case "TRUE":
                case "True":
                case "true":
                    return Boolean.TRUE;
                case "null":
                    return this.a;
            }
        }
        le2.a("can not cast to Byte ", obj.getClass());
        return null;
    }
}
