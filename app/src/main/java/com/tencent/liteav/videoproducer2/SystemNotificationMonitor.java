package com.tencent.liteav.videoproducer2;

import android.os.Looper;
import android.view.OrientationEventListener;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.l;
import com.tencent.liteav.base.util.s;
import com.tencent.liteav.base.util.s$a;
import com.tencent.liteav.videobase.videobase.SystemDisplayInfo;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
public class SystemNotificationMonitor extends OrientationEventListener implements s$a {
    private static final int SENSOR_ROTATION_DETECTION_THRESHOLD = 30;
    private l mDisplayRotation;
    private int mLastOrientation;
    private volatile long mListenerPtr;
    private l mSensorRotation;
    private volatile s mTimer;

    public SystemNotificationMonitor() {
        super(ContextUtils.getApplicationContext());
        this.mLastOrientation = -1;
        this.mTimer = null;
        this.mListenerPtr = 0L;
        this.mSensorRotation = null;
        this.mDisplayRotation = null;
    }

    private l getSensorRotationByDisplayRotation(l lVar) {
        if (lVar == null) {
            return l.NORMAL;
        }
        int i = SystemNotificationMonitor$1.a[lVar.ordinal()];
        if (i == 1) {
            return l.ROTATION_270;
        }
        if (i != 2) {
            return i != 3 ? l.NORMAL : l.ROTATION_90;
        }
        return l.ROTATION_180;
    }

    private l getSensorRotationCorrection() {
        if (this.mListenerPtr == 0) {
            return null;
        }
        int iNativeGetGravitySensorRotationCorrection = nativeGetGravitySensorRotationCorrection(this.mListenerPtr);
        if (l.b(iNativeGetGravitySensorRotationCorrection)) {
            return l.a(iNativeGetGravitySensorRotationCorrection);
        }
        return null;
    }

    private static native synchronized int nativeGetGravitySensorRotationCorrection(long j);

    private static native void nativeSensorChanged(long j, int i, int i2);

    private synchronized void notifyOrientationChanged() {
        int i;
        try {
            if (this.mListenerPtr == 0) {
                return;
            }
            if (getSensorRotationCorrection() != null) {
                i = getSensorRotationCorrection().mValue;
            } else {
                l lVar = this.mSensorRotation;
                i = lVar != null ? lVar.mValue : 0;
            }
            l lVar2 = this.mDisplayRotation;
            nativeSensorChanged(this.mListenerPtr, i, lVar2 != null ? lVar2.mValue : 0);
        } catch (Throwable th) {
            throw th;
        }
    }

    private void updateDisplayRotation() {
        l lVarA = l.a(SystemDisplayInfo.getDisplayRotationDegree());
        if (this.mDisplayRotation == lVarA) {
            return;
        }
        this.mDisplayRotation = lVarA;
        if (this.mSensorRotation == null) {
            this.mSensorRotation = getSensorRotationByDisplayRotation(lVarA);
        }
        notifyOrientationChanged();
    }

    public synchronized void initialize(long j) {
        this.mListenerPtr = j;
        if (this.mTimer != null) {
            return;
        }
        updateDisplayRotation();
        super.enable();
        this.mTimer = new s(Looper.getMainLooper(), this);
        this.mTimer.a();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x002e  */
    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i) {
        l lVar;
        if (i == -1) {
            return;
        }
        int i2 = this.mLastOrientation;
        if (i2 == -1 || Math.abs(i - i2) > 30) {
            this.mLastOrientation = i;
            if (i <= 45) {
                lVar = l.NORMAL;
            } else if (i <= 135) {
                lVar = l.ROTATION_90;
            } else if (i <= 225) {
                lVar = l.ROTATION_180;
            } else if (i <= 315) {
                lVar = l.ROTATION_270;
            } else {
                lVar = l.NORMAL;
            }
            if (this.mSensorRotation != lVar) {
                this.mSensorRotation = lVar;
                this.mDisplayRotation = l.a(SystemDisplayInfo.getDisplayRotationDegree());
                notifyOrientationChanged();
            }
        }
    }

    @Override // com.tencent.liteav.base.util.s$a
    public void onTimeout() {
        updateDisplayRotation();
    }

    public synchronized void uninitialize() {
        super.disable();
        this.mListenerPtr = 0L;
        if (this.mTimer != null) {
            this.mTimer.b();
            this.mTimer = null;
        }
    }
}
