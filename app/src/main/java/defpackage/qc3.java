package defpackage;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Locale;
import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public class qc3 extends gd3 {
    public static final qc3 h = new qc3(null, null, null);
    public final String c;
    public final Locale d;
    public final Type e;
    public final Class f;
    public w63 g;

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public qc3(Type type, String str, Locale locale) {
        Type type2;
        super(Optional.class);
        if (type instanceof ParameterizedType) {
            Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
            if (actualTypeArguments.length == 1) {
                type2 = actualTypeArguments[0];
            } else {
                type2 = null;
            }
        } else {
            type2 = null;
        }
        this.e = type2;
        this.f = c55.j(type2);
        this.c = str;
        this.d = locale;
    }

    public static qc3 a(Type type, String str, Locale locale) {
        return type == null ? h : new qc3(type, str, locale);
    }

    @Override // defpackage.w63
    public Object readJSONBObject(xf2 xf2Var, Type type, Object obj, long j) {
        Object jSONBObject;
        Type type2 = this.e;
        if (type2 == null) {
            jSONBObject = xf2Var.w1();
        } else {
            w63 w63VarJ = this.g;
            if (w63VarJ == null) {
                String str = this.c;
                w63VarJ = str != null ? ri1.j(type2, this.f, str, this.d) : null;
                if (w63VarJ == null) {
                    w63VarJ = xf2Var.j0(this.e);
                    this.g = w63VarJ;
                } else {
                    this.g = w63VarJ;
                }
            }
            jSONBObject = w63VarJ.readJSONBObject(xf2Var, this.e, obj, 0L);
        }
        return jSONBObject == null ? Optional.empty() : Optional.of(jSONBObject);
    }

    @Override // defpackage.w63
    public Object readObject(xf2 xf2Var, Type type, Object obj, long j) {
        Object object;
        Type type2 = this.e;
        if (type2 == null) {
            object = xf2Var.w1();
        } else {
            w63 w63VarJ = this.g;
            if (w63VarJ == null) {
                String str = this.c;
                w63VarJ = str != null ? ri1.j(type2, this.f, str, this.d) : null;
                if (w63VarJ == null) {
                    w63VarJ = xf2Var.j0(this.e);
                    this.g = w63VarJ;
                } else {
                    this.g = w63VarJ;
                }
            }
            object = w63VarJ.readObject(xf2Var, this.e, obj, 0L);
        }
        return object == null ? Optional.empty() : Optional.of(object);
    }
}
