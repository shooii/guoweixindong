package defpackage;

import android.os.Build$VERSION;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.amap.api.maps2d.model.BitmapDescriptorFactory;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class s85 {
    public static Map a = Collections.synchronizedMap(new WeakHashMap());

    public static void a(VelocityTracker velocityTracker, MotionEvent motionEvent) {
        velocityTracker.addMovement(motionEvent);
        if (Build$VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            if (!a.containsKey(velocityTracker)) {
                a.put(velocityTracker, new t85());
            }
            ((t85) a.get(velocityTracker)).a(motionEvent);
        }
    }

    public static void b(VelocityTracker velocityTracker, int i) {
        c(velocityTracker, i, Float.MAX_VALUE);
    }

    public static void c(VelocityTracker velocityTracker, int i, float f) {
        velocityTracker.computeCurrentVelocity(i, f);
        t85 t85VarE = e(velocityTracker);
        if (t85VarE != null) {
            t85VarE.c(i, f);
        }
    }

    public static float d(VelocityTracker velocityTracker, int i) {
        if (Build$VERSION.SDK_INT >= 34) {
            return s85$a.a(velocityTracker, i);
        }
        if (i == 0) {
            return velocityTracker.getXVelocity();
        }
        if (i == 1) {
            return velocityTracker.getYVelocity();
        }
        t85 t85VarE = e(velocityTracker);
        return t85VarE != null ? t85VarE.d(i) : BitmapDescriptorFactory.HUE_RED;
    }

    public static t85 e(VelocityTracker velocityTracker) {
        return (t85) a.get(velocityTracker);
    }
}
