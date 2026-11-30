package defpackage;

import androidx.camera.core.ImageProcessingUtil;
import androidx.camera.core.b$a;
import androidx.camera.core.c;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class h72 implements b$a {
    public final /* synthetic */ c a;
    public final /* synthetic */ c b;

    public /* synthetic */ h72(c cVar, c cVar2) {
        this.a = cVar;
        this.b = cVar2;
    }

    @Override // androidx.camera.core.b$a
    public final void a(c cVar) {
        ImageProcessingUtil.a(this.a, this.b, cVar);
    }
}
