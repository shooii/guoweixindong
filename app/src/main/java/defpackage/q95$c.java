package defpackage;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.hardware.display.DisplayManager$DisplayListener;
import android.os.Build$VERSION;
import android.view.Choreographer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class q95$c implements DisplayManager$DisplayListener {
    public final Choreographer a;
    public final DisplayManager b;
    public volatile long c;
    public volatile long d;

    public q95$c(Choreographer choreographer, DisplayManager displayManager) {
        this.a = choreographer;
        this.b = displayManager;
        this.c = -9223372036854775807L;
        this.d = -9223372036854775807L;
    }

    public static /* synthetic */ q95$c a(Context context) {
        return b(context);
    }

    public static q95$c b(Context context) {
        DisplayManager displayManager = (DisplayManager) context.getSystemService("display");
        if (displayManager == null) {
            return null;
        }
        try {
            Choreographer choreographer = Choreographer.getInstance();
            return Build$VERSION.SDK_INT >= 33 ? new q95$e(choreographer, displayManager, null) : new q95$d(choreographer, displayManager, null);
        } catch (RuntimeException e) {
            nn2.i("VideoFrameReleaseHelper", "Vsync sampling disabled due to platform error", e);
            return null;
        }
    }

    public void c() {
        this.b.registerDisplayListener(this, f85.z());
    }

    public void d() {
        this.b.unregisterDisplayListener(this);
    }

    public /* synthetic */ q95$c(Choreographer choreographer, DisplayManager displayManager, q95$a q95_a) {
        this(choreographer, displayManager);
    }

    @Override // android.hardware.display.DisplayManager$DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager$DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
