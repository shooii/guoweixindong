package defpackage;

import java.util.function.ToIntFunction;
import net.bitdynamic.bitdynamicapp.model.NodeInfoModel;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final /* synthetic */ class n42 implements ToIntFunction {
    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        return ((NodeInfoModel) obj).getIdx();
    }
}
