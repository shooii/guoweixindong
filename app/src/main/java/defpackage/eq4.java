package defpackage;

import com.google.common.collect.p;
import com.google.common.collect.p$a;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public interface eq4 {
    void a(byte[] bArr, int i, int i2, eq4$b eq4_b, wj0 wj0Var);

    default wp4 b(byte[] bArr, int i, int i2) {
        p$a p_aBuilder = p.builder();
        eq4$b eq4_bA = eq4$b.a();
        Objects.requireNonNull(p_aBuilder);
        a(bArr, i, i2, eq4_bA, new dq4(p_aBuilder));
        return new fm0(p_aBuilder.n());
    }

    default void reset() {
    }
}
