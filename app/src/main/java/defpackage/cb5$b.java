package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class cb5$b extends qi2 implements Function1 {
    public static final cb5$b INSTANCE = new cb5$b();

    public cb5$b() {
        super(1);
    }

    public final Iterator<View> invoke(View view) {
        he4 he4VarA;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup == null || (he4VarA = cb5.a(viewGroup)) == null) {
            return null;
        }
        return he4VarA.iterator();
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke((View) obj);
    }
}
