package okio.internal;

import defpackage.qi2;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ZipFilesKt$openZip$1 extends qi2 implements Function1 {
    public static final ZipFilesKt$openZip$1 INSTANCE = new ZipFilesKt$openZip$1();

    public ZipFilesKt$openZip$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke((ZipEntry) obj);
    }

    public final Boolean invoke(ZipEntry zipEntry) {
        zipEntry.getClass();
        return Boolean.TRUE;
    }
}
