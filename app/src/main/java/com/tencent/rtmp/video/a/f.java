package com.tencent.rtmp.video.a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjection$Callback;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import com.tencent.liteav.audio2.SystemLoopbackRecorder2;
import com.tencent.rtmp.video.BaseBridge;
import com.tencent.rtmp.video.ScreenCaptureService;
import com.tencent.rtmp.video.TXScreenCapture$TXScreenCaptureAssistantActivity;
import com.tencent.rtmp.video.VirtualDisplayListener;
import com.tencent.rtmp.video.VirtualDisplayWrapper;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class f {
    MediaProjection e;
    public WeakReference<Activity> a = null;
    final Map<Surface, f$a> d = new HashMap();
    boolean f = false;
    final Runnable g = g.a(this);
    final Runnable h = h.a(this);
    final MediaProjection$Callback i = new f$1(this);
    final Handler b = new Handler(Looper.getMainLooper());
    public final a c = new a();

    public static void a() {
        Context appContext = BaseBridge.getAppContext();
        if (appContext == null) {
            BaseBridge.printLog("VirtualDisplayManager", "context is null!");
            return;
        }
        Intent intent = new Intent(appContext, (Class<?>) TXScreenCapture$TXScreenCaptureAssistantActivity.class);
        intent.addFlags(268435456);
        appContext.startActivity(intent);
    }

    public static void d() {
        BaseBridge.printLog("VirtualDisplayManager", "stopScreenCaptureService");
        try {
            Context appContext = BaseBridge.getAppContext();
            if (appContext == null) {
                BaseBridge.printLog("VirtualDisplayManager", "context is null!");
            } else {
                appContext.stopService(new Intent(appContext, (Class<?>) ScreenCaptureService.class));
            }
        } catch (Throwable unused) {
        }
    }

    public final void b() {
        for (f$a f_a : this.d.values()) {
            if (f_a.e == null) {
                try {
                    f_a.e = new VirtualDisplayWrapper(this.e.createVirtualDisplay("TXCScreenCapture", f_a.b, f_a.c, 1, 1, f_a.a, null, null));
                    BaseBridge.printLog("VirtualDisplayManager", "create VirtualDisplay " + f_a.e);
                    VirtualDisplayListener virtualDisplayListener = f_a.d;
                    if (virtualDisplayListener != null) {
                        virtualDisplayListener.onVirtualDisplayCreate(f_a.e);
                        f_a.d.onStartFinish(true, false);
                    }
                } catch (Throwable th) {
                    BaseBridge.printLog("VirtualDisplayManager", "create VirtualDisplay error ".concat(String.valueOf(th)));
                    VirtualDisplayListener virtualDisplayListener2 = f_a.d;
                    if (virtualDisplayListener2 != null) {
                        virtualDisplayListener2.onStartFinish(false, false);
                    }
                }
            }
        }
    }

    public final void c() {
        if (this.d.isEmpty()) {
            BaseBridge.printLog("VirtualDisplayManager", "Stop media projection session " + this.e);
            if (this.e != null) {
                b(null);
                try {
                    this.e.unregisterCallback(this.i);
                    this.e.stop();
                } catch (Throwable th) {
                    BaseBridge.printLog("VirtualDisplayManager", "stop media projection session with exception ".concat(String.valueOf(th)));
                }
                this.e = null;
            }
            d();
        }
    }

    public final void a(MediaProjection mediaProjection) {
        this.c.a(l.a(this, mediaProjection));
    }

    public final synchronized void a(Activity activity) {
        BaseBridge.printLog("VirtualDisplayManager", "Register request permission activity:".concat(String.valueOf(activity)));
        this.a = new WeakReference<>(activity);
    }

    public static void b(MediaProjection mediaProjection) {
        try {
            int i = SystemLoopbackRecorder2.a;
            SystemLoopbackRecorder2.class.getMethod("notifyMediaProjectionState", MediaProjection.class).invoke(null, mediaProjection);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            BaseBridge.printLog("VirtualDisplayManager", "fail to send media projection session " + e.getMessage());
        }
    }
}
