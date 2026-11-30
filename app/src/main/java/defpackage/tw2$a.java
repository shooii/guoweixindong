package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public final class tw2$a {
    public static final int i = 1;
    public final Context a;
    public ActivityManager b;
    public tw2$c c;
    public float e;
    public float d = 2.0f;
    public float f = 0.4f;
    public float g = 0.33f;
    public int h = 4194304;

    public tw2$a(Context context) {
        this.e = i;
        this.a = context;
        this.b = (ActivityManager) context.getSystemService("activity");
        this.c = new tw2$b(context.getResources().getDisplayMetrics());
        if (tw2.e(this.b)) {
            this.e = BitmapDescriptorFactory.HUE_RED;
        }
    }

    public tw2 a() {
        return new tw2(this);
    }
}
