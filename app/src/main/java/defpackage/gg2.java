package defpackage;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface gg2 {
    boolean alphabetic() default true;

    String format() default "";

    String[] ignores() default {};

    String[] includes() default {};

    String locale() default "";

    dz3 naming() default dz3.NeverUseThisValueExceptDefaultValue;

    String[] orders() default {};

    Class[] seeAlso() default {};

    ig2$b[] serializeFeatures() default {};

    Class[] serializeFilters() default {};

    Class serializer() default Void.class;

    String typeKey() default "";

    String typeName() default "";

    boolean writeEnumAsJavaBean() default false;
}
