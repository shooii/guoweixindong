package defpackage;

import com.google.common.collect.p;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class xx1$a extends Exception {
    public final p errorCodes;

    public xx1$a(String str, List<Integer> list) {
        super(str);
        this.errorCodes = p.copyOf(list);
    }

    public xx1$a(String str) {
        this(str, p.of());
    }
}
