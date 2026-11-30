package com.tencent.liteav.videobase.utils;

import android.media.MediaCodecInfo;
import android.media.MediaCodecInfo$CodecCapabilities;
import android.media.MediaCodecList;
import android.media.MediaFormat;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.LiteavLog;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class b {
    public int a;
    public int b;
    public String c;
    public boolean d;
    public MediaCodecInfo$CodecCapabilities e;
    private b$a f;
    private MediaFormat g;
    private JSONArray h;

    public b() {
        b$a b_a = b$a.kUnKnown;
        this.f = b_a;
        b$a b_aB = b();
        if (b_aB == b_a) {
            String lowerCase = LiteavSystemInfo.getHardware().toLowerCase();
            if (lowerCase.contains("qcom")) {
                b_a = b$a.kQcom;
            } else if (lowerCase.contains("kirin")) {
                b_a = b$a.kHisi;
            } else if (lowerCase.contains("exynos")) {
                b_a = b$a.kExynos;
            }
            b_aB = b_a;
        }
        this.f = b_aB;
        LiteavLog.i("HardwareDecoderMediaFormatBuilder", "hardware name:" + LiteavSystemInfo.getHardware().toLowerCase() + " chip brand:" + this.f);
    }

    private static b$a b() {
        int i;
        if (LiteavSystemInfo.getSystemOSVersionInt() < 21) {
            return b$a.kUnKnown;
        }
        try {
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            int length = codecInfos.length;
            while (i < length) {
                String lowerCase = codecInfos[i].getName().toLowerCase();
                if (lowerCase.contains("hisi")) {
                    return b$a.kHisi;
                }
                if (lowerCase.contains("amlogic")) {
                    return b$a.kAmlogic;
                }
                i = (lowerCase.contains("qcom") || lowerCase.contains("qti")) ? 0 : i + 1;
                return b$a.kQcom;
            }
        } catch (Throwable th) {
            LiteavLog.e("HardwareDecoderMediaFormatBuilder", "get mediacode info error:" + th.getMessage());
        }
        return b$a.kUnKnown;
    }

    public final MediaFormat a() {
        MediaCodecInfo$CodecCapabilities mediaCodecInfo$CodecCapabilities;
        MediaFormat mediaFormatCreateVideoFormat = this.g;
        if (mediaFormatCreateVideoFormat == null) {
            mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat(this.c, this.a, this.b);
        }
        if (this.d) {
            int systemOSVersionInt = LiteavSystemInfo.getSystemOSVersionInt();
            if (systemOSVersionInt >= 30 && this.f != b$a.kHisi && (mediaCodecInfo$CodecCapabilities = this.e) != null && mediaCodecInfo$CodecCapabilities.isFeatureSupported("low-latency")) {
                mediaFormatCreateVideoFormat.setInteger("low-latency", 1);
            }
            if (systemOSVersionInt > 23 || !LiteavSystemInfo.getManufacturer().toLowerCase().contains("xiaomi")) {
                mediaFormatCreateVideoFormat.setInteger("vdec-lowlatency", 1);
            }
            if (systemOSVersionInt >= 26) {
                int i = b$1.a[this.f.ordinal()];
                if (i == 1) {
                    mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-dec-low-latency.enable", 1);
                    mediaFormatCreateVideoFormat.setInteger("vendor.qti-ext-dec-picture-order.enable", 1);
                } else if (i == 2) {
                    mediaFormatCreateVideoFormat.setInteger("vendor.hisi-ext-low-latency-video-dec.video-scene-for-low-latency-req", 1);
                    mediaFormatCreateVideoFormat.setInteger("vendor.hisi-ext-low-latency-video-dec.video-scene-for-low-latency-rdy", -1);
                } else if (i == 3) {
                    mediaFormatCreateVideoFormat.setInteger("vendor.rtc-ext-dec-low-latency.enable", 1);
                } else if (i == 4) {
                    mediaFormatCreateVideoFormat.setInteger("vendor.low-latency.enable", 1);
                }
            }
        }
        JSONArray jSONArray = this.h;
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    mediaFormatCreateVideoFormat.setInteger(jSONObject.optString("key"), jSONObject.optInt("value"));
                } catch (JSONException e) {
                    LiteavLog.e("HardwareDecoderMediaFormatBuilder", "set MediaCodec device related params failed.", e);
                }
            }
        }
        return mediaFormatCreateVideoFormat;
    }
}
