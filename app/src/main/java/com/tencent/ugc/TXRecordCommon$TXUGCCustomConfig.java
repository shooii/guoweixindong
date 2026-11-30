package com.tencent.ugc;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class TXRecordCommon$TXUGCCustomConfig {
    public int videoResolution = 2;
    public int videoFps = 20;
    public int videoBitrate = 1800;
    public int videoGop = 3;
    public Bitmap watermark = null;
    public int watermarkX = 0;
    public int watermarkY = 0;
    public boolean isFront = true;
    public boolean touchFocus = false;
    boolean enableHighResolutionCapture = false;
    public int minDuration = 5000;
    public int maxDuration = 60000;
    public int audioSampleRate = 48000;
    public boolean needEdit = true;
    public int profile = 0;
    public boolean enableAEC = true;
    public boolean enableANS = true;
    public boolean enableAGC = true;
}
