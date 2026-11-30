package com.tencent.liteav.videoproducer.encoder;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecInfo$CodecCapabilities;
import android.media.MediaCodecInfo$CodecProfileLevel;
import android.media.MediaCodecInfo$EncoderCapabilities;
import android.media.MediaCodecInfo$VideoCapabilities;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import android.util.Pair;
import android.util.Range;
import com.iflytek.sparkchain.utils.Encrypter;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.base.GLConstants$ColorRange;
import com.tencent.liteav.videobase.base.GLConstants$ColorSpace;
import com.tencent.liteav.videobase.common.CodecType;
import com.umeng.analytics.pro.bc;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class a {
    private final MediaCodec d;
    private final String e;
    private final VideoEncodeParams f;
    public boolean a = true;
    public boolean b = true;
    public int c = -1;
    private Boolean g = null;

    public a(MediaCodec mediaCodec, String str, VideoEncodeParams videoEncodeParams) {
        this.d = mediaCodec;
        this.e = str;
        this.f = videoEncodeParams;
    }

    private void b(MediaFormat mediaFormat, int i, int i2) {
        MediaCodecInfo$VideoCapabilities mediaCodecInfo$VideoCapabilitiesA;
        if (mediaFormat == null || (mediaCodecInfo$VideoCapabilitiesA = a(i, i2)) == null) {
            return;
        }
        Range<Integer> supportedWidths = mediaCodecInfo$VideoCapabilitiesA.getSupportedWidths();
        Range<Integer> supportedHeights = mediaCodecInfo$VideoCapabilitiesA.getSupportedHeights();
        if (supportedWidths == null || supportedHeights == null) {
            return;
        }
        Integer numValueOf = (Integer) supportedWidths.getLower();
        Integer numValueOf2 = (Integer) supportedHeights.getLower();
        MediaCodecInfo$VideoCapabilities mediaCodecInfo$VideoCapabilitiesC = c();
        if (mediaCodecInfo$VideoCapabilitiesC != null) {
            Range<Integer> supportedWidths2 = mediaCodecInfo$VideoCapabilitiesC.getSupportedWidths();
            Range<Integer> supportedHeights2 = mediaCodecInfo$VideoCapabilitiesC.getSupportedHeights();
            if (supportedWidths2 != null && supportedHeights2 != null) {
                numValueOf = Integer.valueOf(Math.max(numValueOf.intValue(), ((Integer) supportedWidths2.getLower()).intValue()));
                numValueOf2 = Integer.valueOf(Math.max(numValueOf2.intValue(), ((Integer) supportedHeights2.getLower()).intValue()));
            }
        }
        if (numValueOf.intValue() < 0 || numValueOf2.intValue() < 0) {
            return;
        }
        int integer = mediaFormat.getInteger("width");
        int integer2 = mediaFormat.getInteger("height");
        if (numValueOf.intValue() > integer || numValueOf2.intValue() > integer2) {
            float f = integer;
            float f2 = integer2;
            float fMax = Math.max(numValueOf.intValue() / (f * 1.0f), numValueOf2.intValue() / (1.0f * f2));
            mediaFormat.setInteger("width", (int) (f * fMax));
            mediaFormat.setInteger("height", (int) (fMax * f2));
            LiteavLog.i("MediaFormatBuilder", "updateMediaFormatToLowerSize:lowerW=%d,lowerH=%d", numValueOf, numValueOf2);
        }
    }

    private void c(MediaFormat mediaFormat, int i, int i2) {
        MediaCodecInfo$VideoCapabilities mediaCodecInfo$VideoCapabilitiesA;
        if (mediaFormat == null || (mediaCodecInfo$VideoCapabilitiesA = a(i, i2)) == null) {
            return;
        }
        int widthAlignment = mediaCodecInfo$VideoCapabilitiesA.getWidthAlignment();
        int heightAlignment = mediaCodecInfo$VideoCapabilitiesA.getHeightAlignment();
        LiteavLog.i("MediaFormatBuilder", "widthAlignment=%d,heightAlignment=%d", Integer.valueOf(widthAlignment), Integer.valueOf(heightAlignment));
        if (widthAlignment < 2 || heightAlignment < 2 || widthAlignment % 2 != 0 || heightAlignment % 2 != 0) {
            return;
        }
        int integer = mediaFormat.getInteger("width");
        int integer2 = mediaFormat.getInteger("height");
        int i3 = (integer / widthAlignment) * widthAlignment;
        int i4 = (integer2 / heightAlignment) * heightAlignment;
        if (integer == i3 && integer2 == i4) {
            return;
        }
        mediaFormat.setInteger("width", i3);
        mediaFormat.setInteger("height", i4);
        LiteavLog.i("MediaFormatBuilder", "updateMediaFormatWithAlignment,srcSize=(%d x %d),fixSize=(%d x %d),widthAlignment=%d,heightAlignment=%d", Integer.valueOf(integer), Integer.valueOf(integer2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(widthAlignment), Integer.valueOf(heightAlignment));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x007c  */
    /* JADX WARN: Code duplicated, block: B:63:0x00e3  */
    public final MediaFormat a() {
        MediaCodecInfo$CodecCapabilities capabilitiesForType;
        MediaCodecInfo$CodecCapabilities mediaCodecInfo$CodecCapabilitiesCreateFromProfileLevel;
        MediaCodecInfo$VideoCapabilities videoCapabilities;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Range<Integer> complexityRange;
        MediaFormat mediaFormatB = b();
        if (mediaFormatB == null) {
            return null;
        }
        int codecCount = MediaCodecList.getCodecCount();
        int i8 = 0;
        loop0: while (true) {
            if (i8 >= codecCount) {
                capabilitiesForType = null;
                break;
            }
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i8);
            if (codecInfoAt.isEncoder()) {
                for (String str : codecInfoAt.getSupportedTypes()) {
                    if (str.equalsIgnoreCase(this.e)) {
                        capabilitiesForType = codecInfoAt.getCapabilitiesForType(this.e);
                        break loop0;
                    }
                }
            }
            i8++;
        }
        if (capabilitiesForType != null && LiteavSystemInfo.getSystemOSVersionInt() >= 21) {
            MediaCodecInfo$EncoderCapabilities encoderCapabilities = capabilitiesForType.getEncoderCapabilities();
            if (encoderCapabilities != null && (complexityRange = encoderCapabilities.getComplexityRange()) != null) {
                mediaFormatB.setInteger("complexity", ((Integer) complexityRange.getUpper()).intValue());
            }
            if (this.b) {
                VideoEncodeParams videoEncodeParams = this.f;
                VideoEncoderDef$EncoderProfile videoEncoderDef$EncoderProfile = videoEncodeParams.encoderProfile;
                if ((videoEncodeParams.codecType != CodecType.H265 || LiteavSystemInfo.getSystemOSVersionInt() < 21) && videoEncoderDef$EncoderProfile != null) {
                    int i9 = a$1.b[videoEncoderDef$EncoderProfile.ordinal()];
                    if (i9 == 1) {
                        i4 = 2;
                    } else if (i9 != 2) {
                        i4 = 1;
                    } else {
                        i4 = 8;
                    }
                } else {
                    i4 = 1;
                }
                if (this.e.equals("video/avc")) {
                    i5 = bc.e;
                    i6 = 32768;
                } else {
                    i5 = Integer.MIN_VALUE;
                    i6 = Integer.MAX_VALUE;
                }
                int i10 = 0;
                int iMin = 0;
                for (MediaCodecInfo$CodecProfileLevel mediaCodecInfo$CodecProfileLevel : capabilitiesForType.profileLevels) {
                    int i11 = mediaCodecInfo$CodecProfileLevel.level;
                    if (i11 >= i5 && (i7 = mediaCodecInfo$CodecProfileLevel.profile) <= i4 && (i7 > i10 || (i7 == i10 && i11 > iMin))) {
                        iMin = Math.min(i11, i6);
                        i10 = i7;
                    }
                }
                mediaFormatB.setInteger("profile", i10);
                if (LiteavSystemInfo.getSystemOSVersionInt() >= 23) {
                    mediaFormatB.setInteger("level", iMin);
                }
            }
            if (this.a) {
                VideoEncoderDef$BitrateMode videoEncoderDef$BitrateMode = this.f.bitrateMode;
                if (videoEncoderDef$BitrateMode == null || (i2 = a$1.a[videoEncoderDef$BitrateMode.ordinal()]) == 1) {
                    i3 = 2;
                } else if (i2 == 2) {
                    i3 = 1;
                } else if (i2 != 3) {
                    i3 = 2;
                } else {
                    i3 = 0;
                }
                MediaCodecInfo$EncoderCapabilities encoderCapabilities2 = capabilitiesForType.getEncoderCapabilities();
                if (encoderCapabilities2 != null) {
                    if (a(i3, encoderCapabilities2)) {
                        mediaFormatB.setInteger("bitrate-mode", i3);
                    } else if (this.f.fullIFrame) {
                        if (a(1, encoderCapabilities2)) {
                            mediaFormatB.setInteger("bitrate-mode", 1);
                        } else if (a(2, encoderCapabilities2)) {
                            mediaFormatB.setInteger("bitrate-mode", 2);
                        }
                    } else if (a(2, encoderCapabilities2)) {
                        mediaFormatB.setInteger("bitrate-mode", 2);
                    }
                }
            }
        }
        if (LiteavSystemInfo.getSystemOSVersionInt() < 23) {
            mediaCodecInfo$CodecCapabilitiesCreateFromProfileLevel = null;
        } else {
            Pair<Integer, Integer> pairB = b(mediaFormatB);
            mediaCodecInfo$CodecCapabilitiesCreateFromProfileLevel = MediaCodecInfo$CodecCapabilities.createFromProfileLevel(this.e, ((Integer) pairB.first).intValue(), ((Integer) pairB.second).intValue());
        }
        if (mediaCodecInfo$CodecCapabilitiesCreateFromProfileLevel != null) {
            capabilitiesForType = mediaCodecInfo$CodecCapabilitiesCreateFromProfileLevel;
        }
        VideoEncodeParams videoEncodeParams2 = this.f;
        GLConstants$ColorRange gLConstants$ColorRange = videoEncodeParams2.colorRange;
        GLConstants$ColorSpace gLConstants$ColorSpace = videoEncodeParams2.colorSpace;
        if (LiteavSystemInfo.getSystemOSVersionInt() >= 24) {
            if (gLConstants$ColorRange == GLConstants$ColorRange.FULL_RANGE) {
                i = 1;
                mediaFormatB.setInteger("color-range", 1);
            } else {
                i = 1;
                if (gLConstants$ColorRange == GLConstants$ColorRange.VIDEO_RANGE) {
                    mediaFormatB.setInteger("color-range", 2);
                }
            }
            if (gLConstants$ColorSpace == GLConstants$ColorSpace.BT709) {
                mediaFormatB.setInteger("color-standard", i);
            } else if (gLConstants$ColorSpace == GLConstants$ColorSpace.BT601) {
                mediaFormatB.setInteger("color-standard", 4);
            }
        }
        if (capabilitiesForType != null && LiteavSystemInfo.getSystemOSVersionInt() >= 21 && (videoCapabilities = capabilitiesForType.getVideoCapabilities()) != null) {
            Range<Integer> bitrateRange = videoCapabilities.getBitrateRange();
            int integer = mediaFormatB.getInteger("bitrate");
            Integer num = (Integer) bitrateRange.clamp(Integer.valueOf(integer));
            int iIntValue = num.intValue();
            LiteavLog.i("MediaFormatBuilder", "bitrateRange=(%d, %d),bitrate=%d,clampBitrate=%d", bitrateRange.getLower(), bitrateRange.getUpper(), Integer.valueOf(integer), num);
            if (integer != iIntValue) {
                mediaFormatB.setInteger("bitrate", iIntValue);
            }
        }
        a(mediaFormatB);
        if (this.f.mediaCodecDeviceRelatedParams != null) {
            for (int i12 = 0; i12 < this.f.mediaCodecDeviceRelatedParams.length(); i12++) {
                try {
                    JSONObject jSONObject = this.f.mediaCodecDeviceRelatedParams.getJSONObject(i12);
                    LiteavLog.i("MediaFormatBuilder", "setDeviceRelatedParams,index=%d,key=%s,value=%d", Integer.valueOf(i12), jSONObject.optString("key"), Integer.valueOf(jSONObject.optInt("value")));
                    mediaFormatB.setInteger(jSONObject.optString("key"), jSONObject.optInt("value"));
                } catch (Throwable th) {
                    LiteavLog.e("MediaFormatBuilder", "set mediaCodec device related params failed,index=".concat(String.valueOf(i12)), th);
                }
            }
        }
        int i13 = this.c;
        if (i13 >= 0 && i13 <= 51) {
            if (LiteavSystemInfo.getSystemOSVersionInt() < 31) {
                LiteavLog.i("MediaFormatBuilder", "skip setMaxQpI=%d, require Android 12+ (current API=%d)", Integer.valueOf(i13), Integer.valueOf(LiteavSystemInfo.getSystemOSVersionInt()));
            } else {
                mediaFormatB.setInteger("video-qp-i-max", i13);
                LiteavLog.i("MediaFormatBuilder", "setMaxQpI applied, value=%d", Integer.valueOf(i13));
            }
        }
        return mediaFormatB;
    }

    private MediaCodecInfo$VideoCapabilities c() {
        MediaCodecInfo$CodecCapabilities capabilitiesForType;
        if (this.d == null || LiteavSystemInfo.getSystemOSVersionInt() < 21 || (capabilitiesForType = this.d.getCodecInfo().getCapabilitiesForType(this.e)) == null) {
            return null;
        }
        return capabilitiesForType.getVideoCapabilities();
    }

    private static Pair<Integer, Integer> b(MediaFormat mediaFormat) {
        int integer;
        int integer2 = 0;
        try {
            integer = mediaFormat.getInteger("profile");
        } catch (Throwable th) {
            LiteavLog.i("MediaFormatBuilder", "get profile fail.", th);
            integer = 0;
        }
        try {
            integer2 = mediaFormat.getInteger("level");
        } catch (Throwable th2) {
            LiteavLog.i("MediaFormatBuilder", "get level fail.", th2);
        }
        return new Pair<>(Integer.valueOf(integer), Integer.valueOf(integer2));
    }

    public final MediaFormat b() {
        int i;
        MediaFormat mediaFormatCreateVideoFormat;
        VideoEncodeParams videoEncodeParams = this.f;
        int i2 = videoEncodeParams.width;
        if (i2 == 0 || (i = videoEncodeParams.height) == 0 || videoEncodeParams.bitrate == 0 || videoEncodeParams.fps == 0 || (mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.e, i2, i)) == null) {
            return null;
        }
        mediaFormatCreateVideoFormat.setInteger("bitrate", this.f.bitrate * Encrypter.BUFFER_SIZE);
        mediaFormatCreateVideoFormat.setInteger("frame-rate", this.f.fps);
        mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
        VideoEncodeParams videoEncodeParams2 = this.f;
        mediaFormatCreateVideoFormat.setInteger("i-frame-interval", videoEncodeParams2.fullIFrame ? 0 : videoEncodeParams2.gop);
        return mediaFormatCreateVideoFormat;
    }

    private boolean a(int i, MediaCodecInfo$EncoderCapabilities mediaCodecInfo$EncoderCapabilities) {
        Boolean bool;
        if (i == 2 && (bool = this.g) != null) {
            return bool.booleanValue();
        }
        return mediaCodecInfo$EncoderCapabilities.isBitrateModeSupported(i);
    }

    public final void a(MediaFormat mediaFormat) {
        if (mediaFormat != null && LiteavSystemInfo.getSystemOSVersionInt() >= 23) {
            Pair<Integer, Integer> pairB = b(mediaFormat);
            int iIntValue = ((Integer) pairB.first).intValue();
            int iIntValue2 = ((Integer) pairB.second).intValue();
            a(mediaFormat, iIntValue, iIntValue2);
            b(mediaFormat, iIntValue, iIntValue2);
            c(mediaFormat, iIntValue, iIntValue2);
        }
    }

    private void a(MediaFormat mediaFormat, int i, int i2) {
        Range<Integer> supportedHeights;
        Range<Integer> supportedWidths;
        Range<Integer> supportedHeights2;
        Integer numValueOf;
        Integer numValueOf2 = Integer.MAX_VALUE;
        if (mediaFormat == null) {
            return;
        }
        MediaCodecInfo$VideoCapabilities mediaCodecInfo$VideoCapabilitiesA = a(i, i2);
        Range<Integer> supportedWidths2 = null;
        if (mediaCodecInfo$VideoCapabilitiesA != null) {
            supportedWidths = mediaCodecInfo$VideoCapabilitiesA.getSupportedWidths();
            supportedHeights = mediaCodecInfo$VideoCapabilitiesA.getSupportedHeights();
        } else {
            supportedHeights = null;
            supportedWidths = null;
        }
        MediaCodecInfo$VideoCapabilities mediaCodecInfo$VideoCapabilitiesC = c();
        if (mediaCodecInfo$VideoCapabilitiesC != null) {
            supportedWidths2 = mediaCodecInfo$VideoCapabilitiesC.getSupportedWidths();
            supportedHeights2 = mediaCodecInfo$VideoCapabilitiesC.getSupportedHeights();
        } else {
            supportedHeights2 = null;
        }
        if (supportedWidths == null || supportedHeights == null) {
            numValueOf = numValueOf2;
        } else {
            numValueOf2 = (Integer) supportedWidths.getUpper();
            numValueOf = (Integer) supportedHeights.getUpper();
        }
        if (supportedWidths2 != null && supportedHeights2 != null) {
            numValueOf2 = Integer.valueOf(Math.min(numValueOf2.intValue(), ((Integer) supportedWidths2.getUpper()).intValue()));
            numValueOf = Integer.valueOf(Math.min(numValueOf.intValue(), ((Integer) supportedHeights2.getUpper()).intValue()));
        }
        if (numValueOf2.intValue() != Integer.MAX_VALUE && numValueOf.intValue() != Integer.MAX_VALUE) {
            int integer = mediaFormat.getInteger("width");
            int integer2 = mediaFormat.getInteger("height");
            if ((integer > integer2 && numValueOf2.intValue() < numValueOf.intValue()) || (integer < integer2 && numValueOf2.intValue() > numValueOf.intValue())) {
                Integer num = numValueOf;
                numValueOf = numValueOf2;
                numValueOf2 = num;
            }
            if (numValueOf2.intValue() < integer || numValueOf.intValue() < integer2) {
                float f = integer;
                float f2 = integer2;
                float fMin = Math.min(numValueOf2.intValue() / (f * 1.0f), numValueOf.intValue() / (1.0f * f2));
                mediaFormat.setInteger("width", (int) (f * fMin));
                mediaFormat.setInteger("height", (int) (f2 * fMin));
                LiteavLog.i("MediaFormatBuilder", "updateMediaFormatToUpperSize:srcWidth=" + integer + ", srcHeight=" + integer2 + ", scale: " + fMin + ", supportedWidthsByProfile= " + supportedWidths + ", supportedHeightsByProfile=" + supportedHeights + ", supportedWidthsByType=" + supportedWidths2 + ", supportedHeightsByType=" + supportedHeights2);
                return;
            }
            return;
        }
        LiteavLog.w("MediaFormatBuilder", "get supported size failed");
    }

    private MediaCodecInfo$VideoCapabilities a(int i, int i2) {
        MediaCodecInfo$CodecCapabilities mediaCodecInfo$CodecCapabilitiesCreateFromProfileLevel;
        if (LiteavSystemInfo.getSystemOSVersionInt() >= 21 && (mediaCodecInfo$CodecCapabilitiesCreateFromProfileLevel = MediaCodecInfo$CodecCapabilities.createFromProfileLevel(this.e, i, i2)) != null) {
            return mediaCodecInfo$CodecCapabilitiesCreateFromProfileLevel.getVideoCapabilities();
        }
        return null;
    }
}
