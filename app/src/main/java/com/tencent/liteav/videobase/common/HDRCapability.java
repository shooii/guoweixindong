package com.tencent.liteav.videobase.common;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.media.MediaCodecInfo$CodecProfileLevel;
import android.media.MediaCodecList;
import android.view.Display$HdrCapabilities;
import android.view.WindowManager;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.m;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
public class HDRCapability {
    private static final String TAG = "HDRCapability";
    private static Boolean sIsHDR10Supported;
    private static final m sSequenceTaskRunner = new m();

    private static void checkIsHDR10Supported() {
        synchronized (HDRCapability.class) {
            try {
                if (sIsHDR10Supported != null) {
                    return;
                }
                try {
                    boolean zIsDisplaySupportHDR10 = isDisplaySupportHDR10();
                    boolean zIsDecoderSupportHDR10 = isDecoderSupportHDR10();
                    synchronized (HDRCapability.class) {
                        Boolean boolValueOf = Boolean.valueOf(zIsDisplaySupportHDR10 && zIsDecoderSupportHDR10);
                        sIsHDR10Supported = boolValueOf;
                        LiteavLog.i(TAG, "the device supports hdr10 %b", boolValueOf);
                    }
                } catch (Throwable th) {
                    LiteavLog.e(TAG, "check hdr capability error ", th);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static boolean hasHDR10ProfileLevel(MediaCodecInfo$CodecProfileLevel[] mediaCodecInfo$CodecProfileLevelArr) {
        for (MediaCodecInfo$CodecProfileLevel mediaCodecInfo$CodecProfileLevel : mediaCodecInfo$CodecProfileLevelArr) {
            if (mediaCodecInfo$CodecProfileLevel.profile == 4096) {
                return true;
            }
        }
        return false;
    }

    private static boolean isDecoderSupportHDR10() {
        for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
            for (String str : mediaCodecInfo.getSupportedTypes()) {
                if (str.contains("video/hevc") && hasHDR10ProfileLevel(mediaCodecInfo.getCapabilitiesForType("video/hevc").profileLevels)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean isDisplaySupportHDR10() {
        WindowManager windowManager;
        Display$HdrCapabilities hdrCapabilities;
        Context applicationContext = ContextUtils.getApplicationContext();
        if (applicationContext == null || (windowManager = (WindowManager) applicationContext.getSystemService("window")) == null || (hdrCapabilities = windowManager.getDefaultDisplay().getHdrCapabilities()) == null) {
            return false;
        }
        for (int i : hdrCapabilities.getSupportedHdrTypes()) {
            if (i == 2) {
                return true;
            }
        }
        return false;
    }

    public static synchronized boolean isHDRSupported(int i) {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 24) {
            return false;
        }
        if (i != b.HDR10.mValue) {
            return false;
        }
        Boolean bool = sIsHDR10Supported;
        if (bool != null) {
            return bool.booleanValue();
        }
        sSequenceTaskRunner.a(a.a());
        return false;
    }

    public static /* synthetic */ void lambda$isHDRSupported$0() {
        checkIsHDR10Supported();
    }
}
