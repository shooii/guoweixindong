package defpackage;

import java.lang.reflect.Type;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class xh3 implements be3 {
    public Function a() {
        return null;
    }

    @Override // defpackage.be3
    public void writeArrayMapping(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        write(ig2Var, obj, null, null, 0L);
    }

    @Override // defpackage.be3
    public void writeArrayMappingJSONB(ig2 ig2Var, Object obj, Object obj2, Type type, long j) {
        writeJSONB(ig2Var, obj, null, null, 0L);
    }
}
