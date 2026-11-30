package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class h55 {
    public ConcurrentHashMap a = new ConcurrentHashMap();

    public abstract Typeface a(Context context, ur1$c ur1_c, Resources resources, int i);

    public abstract Typeface b(Context context, CancellationSignal cancellationSignal, vr1$b[] vr1_bArr, int i);

    public abstract Typeface c(Context context, Resources resources, int i, String str, int i2);
}
