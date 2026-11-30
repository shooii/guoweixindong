package defpackage;

import android.content.res.Resources;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fv4$a$a extends qi2 implements Function1 {
    public static final fv4$a$a INSTANCE = new fv4$a$a();

    public fv4$a$a() {
        super(1);
    }

    public final Boolean invoke(Resources resources) {
        resources.getClass();
        return Boolean.valueOf((resources.getConfiguration().uiMode & 48) == 32);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke((Resources) obj);
    }
}
