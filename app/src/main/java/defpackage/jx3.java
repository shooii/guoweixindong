package defpackage;

import androidx.camera.view.PreviewView$a;
import androidx.camera.view.a;
import androidx.camera.view.c$a;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final /* synthetic */ class jx3 implements c$a {
    public final /* synthetic */ PreviewView$a a;
    public final /* synthetic */ a b;
    public final /* synthetic */ b50 c;

    public /* synthetic */ jx3(PreviewView$a previewView$a, a aVar, b50 b50Var) {
        this.a = previewView$a;
        this.b = aVar;
        this.c = b50Var;
    }

    @Override // androidx.camera.view.c$a
    public final void a() {
        PreviewView$a.b(this.a, this.b, this.c);
    }
}
