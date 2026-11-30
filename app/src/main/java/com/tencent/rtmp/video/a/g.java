package com.tencent.rtmp.video.a;

import android.app.Activity;
import com.tencent.rtmp.video.BaseBridge;
import com.tencent.rtmp.video.TXScreenCapture$TXScreenCaptureAssistantActivity;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final /* synthetic */ class g implements Runnable {
    private final f a;

    private g(f fVar) {
        this.a = fVar;
    }

    public static Runnable a(f fVar) {
        return new g(fVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        f fVar = this.a;
        WeakReference<Activity> weakReference = fVar.a;
        TXScreenCapture$TXScreenCaptureAssistantActivity tXScreenCapture$TXScreenCaptureAssistantActivity = weakReference != null ? (TXScreenCapture$TXScreenCaptureAssistantActivity) weakReference.get() : null;
        if (tXScreenCapture$TXScreenCaptureAssistantActivity != null && !tXScreenCapture$TXScreenCaptureAssistantActivity.isStop()) {
            BaseBridge.printLog("VirtualDisplayManager", "Activity is already started:".concat(String.valueOf(tXScreenCapture$TXScreenCaptureAssistantActivity)));
            return;
        }
        if (fVar.e != null) {
            BaseBridge.printLog("VirtualDisplayManager", "MediaProjection is already started:" + fVar.e);
        } else {
            if (tXScreenCapture$TXScreenCaptureAssistantActivity != null) {
                BaseBridge.printLog("VirtualDisplayManager", "Finish old activity:".concat(String.valueOf(tXScreenCapture$TXScreenCaptureAssistantActivity)));
                tXScreenCapture$TXScreenCaptureAssistantActivity.finish();
            }
            f.a();
        }
    }
}
