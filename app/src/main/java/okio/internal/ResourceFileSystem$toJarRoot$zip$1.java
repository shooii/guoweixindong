package okio.internal;

import defpackage.qi2;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ResourceFileSystem$toJarRoot$zip$1 extends qi2 implements Function1 {
    public static final ResourceFileSystem$toJarRoot$zip$1 INSTANCE = new ResourceFileSystem$toJarRoot$zip$1();

    public ResourceFileSystem$toJarRoot$zip$1() {
        super(1);
    }

    public final Boolean invoke(ZipEntry zipEntry) {
        zipEntry.getClass();
        return Boolean.valueOf(ResourceFileSystem$Companion.access$keepPath(ResourceFileSystem.access$getCompanion$p(), zipEntry.getCanonicalPath()));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke((ZipEntry) obj);
    }
}
