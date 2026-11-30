package defpackage;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
@Retention(RetentionPolicy.RUNTIME)
public @interface de2 {
    String[] alternateNames() default {};

    String defaultValue() default "";

    boolean deserialize() default true;

    xf2$d[] deserializeFeatures() default {};

    Class deserializeUsing() default Void.class;

    String format() default "";

    boolean jsonDirect() default false;

    String label() default "";

    String locale() default "";

    String name() default "";

    int ordinal() default 0;

    boolean required() default false;

    String schema() default "";

    boolean serialize() default true;

    ig2$b[] serializeFeatures() default {};

    Class serializeUsing() default Void.class;

    boolean unwrapped() default false;

    boolean value() default false;

    Class writeUsing() default Void.class;
}
