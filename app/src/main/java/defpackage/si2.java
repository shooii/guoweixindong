package defpackage;

import java.util.List;
import java.util.function.Predicate;
import net.bitdynamic.bitdynamicapp.view.LanguageActivity;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class si2 implements Predicate {
    public final /* synthetic */ List a;

    public /* synthetic */ si2(List list) {
        this.a = list;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return LanguageActivity.J0(this.a, (cj2) obj);
    }
}
