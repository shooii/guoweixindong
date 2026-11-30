package defpackage;

import com.iflytek.sparkchain.utils.DataUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class f3$d extends qi2 implements ev1 {
    public static final f3$d INSTANCE = new f3$d();

    public f3$d() {
        super(0);
    }

    public final Integer invoke() {
        return Integer.valueOf(f34.Default.nextInt(2147418112) + DataUtil.SIZE_64K);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ Object m31invoke() {
        return invoke();
    }
}
