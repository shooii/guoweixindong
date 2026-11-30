package defpackage;

import java.lang.reflect.Field;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class wp implements Consumer {
    public final /* synthetic */ Enum[] a;
    public final /* synthetic */ String[] b;

    public /* synthetic */ wp(Enum[] enumArr, String[] strArr) {
        this.a = enumArr;
        this.b = strArr;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        xp.a(this.a, this.b, (Field) obj);
    }
}
