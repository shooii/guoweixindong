package com.tencent.liteav.videoproducer.encoder;

import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.CommonUtil;
import com.tencent.liteav.videobase.base.GLConstants$ColorRange;
import com.tencent.liteav.videobase.base.GLConstants$ColorSpace;
import com.tencent.liteav.videobase.common.CodecType;
import java.lang.reflect.Field;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
public final class VideoEncodeParams implements Cloneable {
    public boolean annexb;
    public long baseFrameIndex;
    public long baseGopIndex;
    public int bitrate;
    public VideoEncoderDef$BitrateMode bitrateMode;
    public CodecType codecType;
    public GLConstants$ColorRange colorRange;
    public GLConstants$ColorSpace colorSpace;
    public boolean enableAutoQP;
    public boolean enableBFrame;
    public VideoEncoderDef$EncodeScene encodeScene;
    public VideoEncoderDef$EncoderComplexity encoderComplexity;
    public VideoEncoderDef$EncoderProfile encoderProfile;
    public int fps;
    public boolean fullIFrame;
    public int gop;
    public int height;
    public boolean isTranscodingMode;
    public JSONArray mediaCodecDeviceRelatedParams;
    public VideoEncoderDef$ReferenceStrategy referenceStrategy;
    public int width;

    public VideoEncodeParams(VideoEncodeParams videoEncodeParams) {
        this.width = 0;
        this.height = 0;
        this.fps = 20;
        this.gop = 3;
        this.bitrate = 0;
        this.annexb = true;
        this.encoderProfile = null;
        this.bitrateMode = VideoEncoderDef$BitrateMode.CBR;
        this.baseFrameIndex = 0L;
        this.baseGopIndex = 0L;
        this.fullIFrame = false;
        this.enableBFrame = false;
        this.referenceStrategy = VideoEncoderDef$ReferenceStrategy.FIX_GOP;
        this.codecType = CodecType.H264;
        this.colorSpace = GLConstants$ColorSpace.UNKNOWN;
        this.colorRange = GLConstants$ColorRange.UNKNOWN;
        this.isTranscodingMode = false;
        this.encoderComplexity = null;
        this.encodeScene = VideoEncoderDef$EncodeScene.kCameraRealTime;
        this.enableAutoQP = false;
        this.mediaCodecDeviceRelatedParams = null;
        if (videoEncodeParams == null) {
            return;
        }
        this.width = videoEncodeParams.width;
        this.height = videoEncodeParams.height;
        this.fps = videoEncodeParams.fps;
        this.gop = videoEncodeParams.gop;
        this.bitrate = videoEncodeParams.bitrate;
        this.annexb = videoEncodeParams.annexb;
        this.encoderProfile = videoEncodeParams.encoderProfile;
        this.bitrateMode = videoEncodeParams.bitrateMode;
        this.baseFrameIndex = videoEncodeParams.baseFrameIndex;
        this.baseGopIndex = videoEncodeParams.baseGopIndex;
        this.fullIFrame = videoEncodeParams.fullIFrame;
        this.enableBFrame = videoEncodeParams.enableBFrame;
        this.codecType = videoEncodeParams.codecType;
        this.referenceStrategy = videoEncodeParams.referenceStrategy;
        this.isTranscodingMode = videoEncodeParams.isTranscodingMode;
        this.encoderComplexity = videoEncodeParams.encoderComplexity;
        this.encodeScene = videoEncodeParams.encodeScene;
        this.enableAutoQP = videoEncodeParams.enableAutoQP;
        this.colorSpace = videoEncodeParams.colorSpace;
        this.colorRange = videoEncodeParams.colorRange;
        if (videoEncodeParams.mediaCodecDeviceRelatedParams != null) {
            try {
                this.mediaCodecDeviceRelatedParams = new JSONArray(videoEncodeParams.mediaCodecDeviceRelatedParams.toString());
            } catch (JSONException unused) {
            }
        }
    }

    private int checkFieldDiffCounts(Object obj, Object obj2) {
        int i = 0;
        for (Field field : VideoEncodeParams.class.getDeclaredFields()) {
            if (!field.isAccessible()) {
                field.setAccessible(true);
            }
            try {
                if (!CommonUtil.equals(field.get(obj), field.get(obj2))) {
                    i++;
                }
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
        }
        return i;
    }

    public static VideoEncoderDef$EncodeScene createEncodeScene(int i) {
        return VideoEncoderDef$EncodeScene.a(i);
    }

    public static VideoEncoderDef$BitrateMode createEncoderBitrateMode(int i) {
        return VideoEncoderDef$BitrateMode.a(i);
    }

    public static VideoEncoderDef$EncoderComplexity createEncoderComplexity(int i) {
        return VideoEncoderDef$EncoderComplexity.a(i);
    }

    public static VideoEncoderDef$EncoderProfile createEncoderProfileType(int i) {
        return VideoEncoderDef$EncoderProfile.a(i);
    }

    public static CodecType createEncoderVideoCodec(int i) {
        return CodecType.a(i);
    }

    public static VideoEncoderDef$ReferenceStrategy createReferenceStrategy(int i) {
        return VideoEncoderDef$ReferenceStrategy.a(i);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof VideoEncodeParams) && checkFieldDiffCounts(this, obj) == 0;
    }

    public final long getBaseFrameIndex() {
        return this.baseFrameIndex;
    }

    public final long getBaseGopIndex() {
        return this.baseGopIndex;
    }

    public final int getBitrate() {
        return this.bitrate;
    }

    public final int getBitrateMode() {
        return this.bitrateMode.mValue;
    }

    public final int getCodecType() {
        return this.codecType.mValue;
    }

    public final int getEncodeScene() {
        VideoEncoderDef$EncodeScene videoEncoderDef$EncodeScene = this.encodeScene;
        return videoEncoderDef$EncodeScene == null ? VideoEncoderDef$EncodeScene.kCameraRealTime.mValue : videoEncoderDef$EncodeScene.mValue;
    }

    public final int getEncoderComplexity() {
        VideoEncoderDef$EncoderComplexity videoEncoderDef$EncoderComplexity = this.encoderComplexity;
        return videoEncoderDef$EncoderComplexity == null ? VideoEncoderDef$EncoderComplexity.VERY_FAST.mValue : videoEncoderDef$EncoderComplexity.mValue;
    }

    public final int getEncoderProfile() {
        return this.encoderProfile.mValue;
    }

    public final int getFps() {
        return this.fps;
    }

    public final int getGop() {
        return this.gop;
    }

    public final int getHeight() {
        return this.height;
    }

    public final VideoEncoderDef$ReferenceStrategy getReferenceStrategy() {
        return this.referenceStrategy;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isAnnexb() {
        return this.annexb;
    }

    public final boolean isEnableAutoQP() {
        return this.enableAutoQP;
    }

    public final boolean isEnablesBframe() {
        return this.enableBFrame;
    }

    public final boolean isEnablesRps() {
        return this.referenceStrategy == VideoEncoderDef$ReferenceStrategy.RPS;
    }

    public final boolean isEnablesSvc() {
        return this.referenceStrategy == VideoEncoderDef$ReferenceStrategy.SVC;
    }

    public final boolean isEnablesUnlimitedGop() {
        return this.referenceStrategy == VideoEncoderDef$ReferenceStrategy.UNLIMITED_GOP;
    }

    public final boolean isFullIFrame() {
        return this.fullIFrame;
    }

    public final boolean isTranscodingMode() {
        return this.isTranscodingMode;
    }

    public final void setAnnexb(boolean z) {
        this.annexb = z;
    }

    public final void setAutoQPEnabeled(boolean z) {
        this.enableAutoQP = z;
    }

    public final void setBFrameEnabled(boolean z) {
        this.enableBFrame = z;
    }

    public final void setBaseFrameIndex(long j) {
        this.baseFrameIndex = j;
    }

    public final void setBaseGopIndex(long j) {
        this.baseGopIndex = j;
    }

    public final void setBitrate(int i) {
        this.bitrate = i;
    }

    public final void setBitrateMode(VideoEncoderDef$BitrateMode videoEncoderDef$BitrateMode) {
        this.bitrateMode = videoEncoderDef$BitrateMode;
    }

    public final void setCodecType(CodecType codecType) {
        this.codecType = codecType;
    }

    public final void setColorRangeInt(int i) {
        this.colorRange = GLConstants$ColorRange.a(i);
    }

    public final void setColorSpaceInt(int i) {
        this.colorSpace = GLConstants$ColorSpace.a(i);
    }

    public final void setEncodeScene(VideoEncoderDef$EncodeScene videoEncoderDef$EncodeScene) {
        this.encodeScene = videoEncoderDef$EncodeScene;
    }

    public final void setEncoderComplexity(VideoEncoderDef$EncoderComplexity videoEncoderDef$EncoderComplexity) {
        this.encoderComplexity = videoEncoderDef$EncoderComplexity;
    }

    public final void setEncoderProfile(VideoEncoderDef$EncoderProfile videoEncoderDef$EncoderProfile) {
        this.encoderProfile = videoEncoderDef$EncoderProfile;
    }

    public final void setFps(int i) {
        this.fps = i;
    }

    public final void setFullIFrame(boolean z) {
        this.fullIFrame = z;
    }

    public final void setGop(int i) {
        this.gop = i;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setReferenceStrategy(VideoEncoderDef$ReferenceStrategy videoEncoderDef$ReferenceStrategy) {
        this.referenceStrategy = videoEncoderDef$ReferenceStrategy;
    }

    public final void setTranscodingModeEnabled(boolean z) {
        this.isTranscodingMode = z;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final String toString() {
        return "width=" + this.width + ", height=" + this.height + ", fps=" + this.fps + ", gop=" + this.gop + ", bitrate=" + this.bitrate + ", annexb=" + this.annexb + ", encoderProfile=" + this.encoderProfile + ", bitrateMode=" + this.bitrateMode + ", baseFrameIndex=" + this.baseFrameIndex + ", baseGopIndex=" + this.baseGopIndex + ", fullIFrame=" + this.fullIFrame + ", enableBFrame=" + this.enableBFrame + ", referenceStrategy=" + this.referenceStrategy + ", codecType=" + this.codecType + ", isTransCodingMode=" + this.isTranscodingMode + ", mediaCodecDeviceRelatedParams=" + this.mediaCodecDeviceRelatedParams + ", encoderComplexity=" + this.encoderComplexity + ", encodeScene=" + this.encodeScene + ", enableAutoQP=" + this.enableAutoQP + ", colorSpace=" + this.colorSpace + ", colorRange=" + this.colorRange;
    }

    public VideoEncodeParams() {
        this.width = 0;
        this.height = 0;
        this.fps = 20;
        this.gop = 3;
        this.bitrate = 0;
        this.annexb = true;
        this.encoderProfile = null;
        this.bitrateMode = VideoEncoderDef$BitrateMode.CBR;
        this.baseFrameIndex = 0L;
        this.baseGopIndex = 0L;
        this.fullIFrame = false;
        this.enableBFrame = false;
        this.referenceStrategy = VideoEncoderDef$ReferenceStrategy.FIX_GOP;
        this.codecType = CodecType.H264;
        this.colorSpace = GLConstants$ColorSpace.UNKNOWN;
        this.colorRange = GLConstants$ColorRange.UNKNOWN;
        this.isTranscodingMode = false;
        this.encoderComplexity = null;
        this.encodeScene = VideoEncoderDef$EncodeScene.kCameraRealTime;
        this.enableAutoQP = false;
        this.mediaCodecDeviceRelatedParams = null;
    }
}
