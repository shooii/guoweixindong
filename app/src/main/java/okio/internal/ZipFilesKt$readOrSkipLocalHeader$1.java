package okio.internal;

import defpackage.p44;
import defpackage.qi2;
import defpackage.tv1;
import defpackage.y55;
import java.io.IOException;
import okio.BufferedSource;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ZipFilesKt$readOrSkipLocalHeader$1 extends qi2 implements tv1 {
    final /* synthetic */ p44 $createdAtMillis;
    final /* synthetic */ p44 $lastAccessedAtMillis;
    final /* synthetic */ p44 $lastModifiedAtMillis;
    final /* synthetic */ BufferedSource $this_readOrSkipLocalHeader;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZipFilesKt$readOrSkipLocalHeader$1(BufferedSource bufferedSource, p44 p44Var, p44 p44Var2, p44 p44Var3) {
        super(2);
        this.$this_readOrSkipLocalHeader = bufferedSource;
        this.$lastModifiedAtMillis = p44Var;
        this.$lastAccessedAtMillis = p44Var2;
        this.$createdAtMillis = p44Var3;
    }

    public final void invoke(int i, long j) throws IOException {
        if (i == 21589) {
            if (j < 1) {
                sk5.a("bad zip: extended timestamp extra too short");
                return;
            }
            byte b = this.$this_readOrSkipLocalHeader.readByte();
            boolean z = (b & 1) == 1;
            boolean z2 = (b & 2) == 2;
            boolean z3 = (b & 4) == 4;
            BufferedSource bufferedSource = this.$this_readOrSkipLocalHeader;
            long j2 = z ? 5L : 1L;
            if (z2) {
                j2 += 4;
            }
            if (z3) {
                j2 += 4;
            }
            if (j < j2) {
                sk5.a("bad zip: extended timestamp extra too short");
                return;
            }
            if (z) {
                this.$lastModifiedAtMillis.element = Long.valueOf(((long) bufferedSource.readIntLe()) * 1000);
            }
            if (z2) {
                this.$lastAccessedAtMillis.element = Long.valueOf(((long) this.$this_readOrSkipLocalHeader.readIntLe()) * 1000);
            }
            if (z3) {
                this.$createdAtMillis.element = Long.valueOf(((long) this.$this_readOrSkipLocalHeader.readIntLe()) * 1000);
            }
        }
    }

    @Override // defpackage.tv1
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException {
        invoke(((Number) obj).intValue(), ((Number) obj2).longValue());
        return y55.a;
    }
}
