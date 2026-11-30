package defpackage;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class o92$a implements o92$b {
    public final InputContentInfo a;

    public o92$a(Object obj) {
        this.a = (InputContentInfo) obj;
    }

    @Override // defpackage.o92$b
    public Object a() {
        return this.a;
    }

    @Override // defpackage.o92$b
    public Uri b() {
        return this.a.getContentUri();
    }

    @Override // defpackage.o92$b
    public void c() {
        this.a.requestPermission();
    }

    @Override // defpackage.o92$b
    public Uri d() {
        return this.a.getLinkUri();
    }

    @Override // defpackage.o92$b
    public ClipDescription e() {
        return this.a.getDescription();
    }
}
