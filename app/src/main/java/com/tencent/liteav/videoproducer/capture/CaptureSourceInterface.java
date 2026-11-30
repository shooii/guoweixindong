package com.tencent.liteav.videoproducer.capture;

import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.videoproducer.producer.ServerVideoProducerConfig;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
public abstract class CaptureSourceInterface {
    private static final String TAG = "CaptureSourceInterface";

    public abstract void pause();

    public abstract void resume();

    public abstract void start(Object obj, CaptureSourceInterface$CaptureParams captureSourceInterface$CaptureParams, CaptureSourceInterface$CaptureSourceListener captureSourceInterface$CaptureSourceListener);

    public abstract void stop();

    public abstract void updateParams(CaptureSourceInterface$CaptureParams captureSourceInterface$CaptureParams);

    public void setServerConfig(ServerVideoProducerConfig serverVideoProducerConfig) {
    }
}
