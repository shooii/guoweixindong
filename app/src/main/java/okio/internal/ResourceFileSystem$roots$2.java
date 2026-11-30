package okio.internal;

import defpackage.ep3;
import defpackage.ev1;
import defpackage.qi2;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class ResourceFileSystem$roots$2 extends qi2 implements ev1 {
    final /* synthetic */ ResourceFileSystem this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResourceFileSystem$roots$2(ResourceFileSystem resourceFileSystem) {
        super(0);
        this.this$0 = resourceFileSystem;
    }

    @Override // defpackage.ev1
    public final List<ep3> invoke() {
        ResourceFileSystem resourceFileSystem = this.this$0;
        return ResourceFileSystem.access$toClasspathRoots(resourceFileSystem, ResourceFileSystem.access$getClassLoader$p(resourceFileSystem));
    }

    @Override // defpackage.ev1
    public /* bridge */ /* synthetic */ Object invoke() {
        return invoke();
    }
}
