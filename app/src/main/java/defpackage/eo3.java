package defpackage;

import android.graphics.Rect;
import android.util.Size;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class eo3 {
    public static eo3 h(int i, int i2, Rect rect, Size size, int i3, boolean z) {
        return i(i, i2, rect, size, i3, z, false);
    }

    public static eo3 i(int i, int i2, Rect rect, Size size, int i3, boolean z, boolean z2) {
        return new xj(UUID.randomUUID(), i, i2, rect, size, i3, z, z2);
    }

    public abstract Rect a();

    public abstract int b();

    public abstract int c();

    public abstract Size d();

    public abstract int e();

    public abstract UUID f();

    public abstract boolean g();

    public abstract boolean j();
}
