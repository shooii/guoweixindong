package defpackage;

import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public abstract class eo0 {
    public static final void a(int i, int i2) {
        if (i2 <= i) {
            return;
        }
        throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i + ", got " + i2 + ". Please update the Kotlin standard library.").toString());
    }

    public static final do0 b(mn mnVar) {
        return (do0) mnVar.getClass().getAnnotation(do0.class);
    }

    public static final int c(mn mnVar) {
        try {
            Field declaredField = mnVar.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(mnVar);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static final StackTraceElement d(mn mnVar) {
        String strC;
        mnVar.getClass();
        do0 do0VarB = b(mnVar);
        if (do0VarB == null) {
            return null;
        }
        a(1, do0VarB.v());
        int iC = c(mnVar);
        int i = iC < 0 ? -1 : do0VarB.l()[iC];
        String strB = s03.a.b(mnVar);
        if (strB == null) {
            strC = do0VarB.c();
        } else {
            strC = strB + '/' + do0VarB.c();
        }
        return new StackTraceElement(strC, do0VarB.m(), do0VarB.f(), i);
    }
}
