package okio.internal;

import defpackage.m44;
import defpackage.o44;
import defpackage.qi2;
import defpackage.tv1;
import defpackage.y55;
import java.io.IOException;
import okio.BufferedSource;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ZipFilesKt$readEntry$1 extends qi2 implements tv1 {
    final /* synthetic */ o44 $compressedSize;
    final /* synthetic */ m44 $hasZip64Extra;
    final /* synthetic */ o44 $offset;
    final /* synthetic */ long $requiredZip64ExtraSize;
    final /* synthetic */ o44 $size;
    final /* synthetic */ BufferedSource $this_readEntry;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZipFilesKt$readEntry$1(m44 m44Var, long j, o44 o44Var, BufferedSource bufferedSource, o44 o44Var2, o44 o44Var3) {
        super(2);
        this.$hasZip64Extra = m44Var;
        this.$requiredZip64ExtraSize = j;
        this.$size = o44Var;
        this.$this_readEntry = bufferedSource;
        this.$compressedSize = o44Var2;
        this.$offset = o44Var3;
    }

    public final void invoke(int i, long j) throws IOException {
        if (i == 1) {
            m44 m44Var = this.$hasZip64Extra;
            if (m44Var.element) {
                sk5.a("bad zip: zip64 extra repeated");
                return;
            }
            m44Var.element = true;
            if (j < this.$requiredZip64ExtraSize) {
                sk5.a("bad zip: zip64 extra too short");
                return;
            }
            o44 o44Var = this.$size;
            long longLe = o44Var.element;
            if (longLe == 4294967295L) {
                longLe = this.$this_readEntry.readLongLe();
            }
            o44Var.element = longLe;
            o44 o44Var2 = this.$compressedSize;
            o44Var2.element = o44Var2.element == 4294967295L ? this.$this_readEntry.readLongLe() : 0L;
            o44 o44Var3 = this.$offset;
            o44Var3.element = o44Var3.element == 4294967295L ? this.$this_readEntry.readLongLe() : 0L;
        }
    }

    @Override // defpackage.tv1
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException {
        invoke(((Number) obj).intValue(), ((Number) obj2).longValue());
        return y55.a;
    }
}
