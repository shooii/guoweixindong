package com.tencent.liteav.videobase.common;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecInfo$CodecCapabilities;
import android.media.MediaCodecInfo$VideoCapabilities;
import android.media.MediaCodecList;
import android.util.Range;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
public class MediaCodecAbility {
    private static final String TAG = "MediaCodecAbility";

    public static int getMediaCodecDecoderSupportLowResolution() {
        MediaCodec mediaCodecCreateDecoderByType;
        if (LiteavSystemInfo.getSystemOSVersionInt() < 21) {
            return 0;
        }
        try {
            mediaCodecCreateDecoderByType = MediaCodec.createDecoderByType("video/avc");
            try {
                MediaCodecInfo$CodecCapabilities capabilitiesForType = mediaCodecCreateDecoderByType.getCodecInfo().getCapabilitiesForType("video/avc");
                if (capabilitiesForType == null) {
                    mediaCodecCreateDecoderByType.release();
                    return 0;
                }
                MediaCodecInfo$VideoCapabilities videoCapabilities = capabilitiesForType.getVideoCapabilities();
                if (videoCapabilities == null) {
                    mediaCodecCreateDecoderByType.release();
                    return 0;
                }
                Range<Integer> supportedWidths = videoCapabilities.getSupportedWidths();
                Range<Integer> supportedHeights = videoCapabilities.getSupportedHeights();
                if (supportedWidths != null && supportedHeights != null) {
                    int iMax = Math.max(((Integer) supportedWidths.getLower()).intValue(), ((Integer) supportedHeights.getLower()).intValue());
                    mediaCodecCreateDecoderByType.release();
                    return iMax;
                }
                mediaCodecCreateDecoderByType.release();
                return 0;
            } catch (Throwable th) {
                th = th;
                try {
                    LiteavLog.e(TAG, "get low resolution error:".concat(String.valueOf(th)));
                    return 0;
                } finally {
                    if (mediaCodecCreateDecoderByType != null) {
                        mediaCodecCreateDecoderByType.release();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
            mediaCodecCreateDecoderByType = null;
        }
    }

    public static boolean isDecoderSupportHevc() {
        boolean z = false;
        if (LiteavSystemInfo.getSystemOSVersionInt() < 21) {
            return false;
        }
        try {
            boolean z2 = false;
            for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
                try {
                    String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                    if (!mediaCodecInfo.isEncoder()) {
                        for (String str : supportedTypes) {
                            if (str.contains("video/hevc")) {
                                z2 = true;
                                LiteavLog.i(TAG, "got hevc decoder:%s", mediaCodecInfo.getName());
                                break;
                            }
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    z = z2;
                    LiteavLog.e(TAG, "get hevc decode error:".concat(String.valueOf(th)));
                    return z;
                }
            }
            return z2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean isEncoderSupportHevc() {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 21) {
            return false;
        }
        try {
            for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(1).getCodecInfos()) {
                if (mediaCodecInfo.isEncoder()) {
                    for (String str : mediaCodecInfo.getSupportedTypes()) {
                        if (str.contains("video/hevc")) {
                            LiteavLog.i(TAG, "get hevc encoder");
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            LiteavLog.w(TAG, "failed to get hevc encoder:".concat(String.valueOf(th)));
        }
        LiteavLog.w(TAG, "not got hevc encoder");
        return false;
    }

    public static boolean isMediaCodecDecodeSupportSWHevc() {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 21) {
            return false;
        }
        try {
            for (MediaCodecInfo mediaCodecInfo : new MediaCodecList(0).getCodecInfos()) {
                String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                if (!mediaCodecInfo.isEncoder()) {
                    for (String str : supportedTypes) {
                        if (str.contains("video/hevc") && isSoftOnlyDecoder(mediaCodecInfo)) {
                            LiteavLog.i(TAG, "got soft only hevc decoder:%s", mediaCodecInfo.getName());
                            return true;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            LiteavLog.e(TAG, "get hevc decode error:".concat(String.valueOf(th)));
        }
        return false;
    }

    public static boolean isSoftOnlyDecoder(MediaCodecInfo mediaCodecInfo) {
        if (LiteavSystemInfo.getSystemOSVersionInt() > 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        return mediaCodecInfo.getName().contains("android") || mediaCodecInfo.getName().contains("google");
    }
}
