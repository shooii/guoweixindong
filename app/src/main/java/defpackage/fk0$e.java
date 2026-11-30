package defpackage;

import android.content.ClipData;
import android.view.ContentInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class fk0$e implements fk0$f {
    public final ContentInfo a;

    public fk0$e(ContentInfo contentInfo) {
        this.a = ek0.a(hw3.g(contentInfo));
    }

    @Override // defpackage.fk0$f
    public ContentInfo a() {
        return this.a;
    }

    @Override // defpackage.fk0$f
    public int b() {
        return this.a.getSource();
    }

    @Override // defpackage.fk0$f
    public ClipData c() {
        return this.a.getClip();
    }

    @Override // defpackage.fk0$f
    public int getFlags() {
        return this.a.getFlags();
    }

    public String toString() {
        return "ContentInfoCompat{" + this.a + "}";
    }
}
