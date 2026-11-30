package com.tencent.live2.impl;

import android.text.TextUtils;
import android.util.Base64;
import com.huawei.agconnect.exception.AGCServerException;
import com.huawei.hms.framework.common.ContainerUtils;
import com.tencent.liteav.basic.log.TXCLog;
import com.tencent.live2.V2TXLiveDef$V2TXLiveMode;
import com.tencent.live2.V2TXLiveDef$V2TXLiveVideoResolution;
import com.tencent.trtc.hardwareearmonitor.honor.HonorResultCode;
import defpackage.zz2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class V2TXLiveUtils {
    private static final String TAG = "V2TXLiveUtils";
    public static final String TRTC_ADDRESS1 = new String(Base64.decode("cm9vbTovL2Nsb3VkLnRlbmNlbnQuY29tL3J0Yw==", 0));
    public static final String TRTC_ADDRESS2 = new String(Base64.decode("cm9vbTovL3J0Yy50ZW5jZW50LmNvbQ==", 0));

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static V2TXLiveUtils$a getBitrateByResolution(V2TXLiveDef$V2TXLiveVideoResolution v2TXLiveDef$V2TXLiveVideoResolution) {
        int i;
        int i2;
        int i3 = 600;
        switch (V2TXLiveUtils$1.a[v2TXLiveDef$V2TXLiveVideoResolution.ordinal()]) {
            case 1:
                i3 = 100;
                i = 150;
                break;
            case 2:
                i3 = 200;
                i = zz2.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE;
                break;
            case 3:
                i2 = 525;
                i = i2;
                i3 = 350;
                break;
            case 4:
                i = 375;
                i3 = 250;
                break;
            case 5:
                i = 600;
                i3 = 400;
                break;
            case 6:
                i = 900;
                break;
            case 7:
                i = 400;
                i3 = 250;
                break;
            case 8:
                i2 = 550;
                i = i2;
                i3 = 350;
                break;
            case 9:
                i3 = AGCServerException.UNKNOW_EXCEPTION;
                i = 900;
                break;
            case 10:
            default:
                i3 = 800;
                i = 1500;
                break;
            case 11:
                i3 = 1000;
                i = 1800;
                break;
            case 12:
                i3 = 2500;
                i = HonorResultCode.AUDIO_PLAY_SERVICE_SUCCESS;
                break;
        }
        return new V2TXLiveUtils$a(i3, i);
    }

    public static V2TXLiveDef$V2TXLiveMode parseLiveMode(String str) {
        if (str.startsWith("trtc://") || str.startsWith(TRTC_ADDRESS1) || str.startsWith(TRTC_ADDRESS2)) {
            TXCLog.i(TAG, "parseLiveMode: rtc.");
            return V2TXLiveDef$V2TXLiveMode.TXLiveMode_RTC;
        }
        TXCLog.i(TAG, "parseLiveMode: rtmp.");
        return V2TXLiveDef$V2TXLiveMode.TXLiveMode_RTMP;
    }

    public static String removeURLSensitiveInfo(String str) {
        int iIndexOf;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            String[] strArr = {"roomsig", "privatemapkey", "usersig"};
            for (int i = 0; i < 3; i++) {
                if (str.contains(strArr[i]) && (iIndexOf = str.indexOf(strArr[i])) != -1) {
                    int iIndexOf2 = str.indexOf(ContainerUtils.FIELD_DELIMITER, iIndexOf);
                    str = iIndexOf2 == -1 ? str.substring(0, iIndexOf) : str.substring(0, iIndexOf) + str.substring(iIndexOf2);
                }
            }
            return str;
        } catch (Exception e) {
            TXCLog.e(TAG, "remove url sensitive info failed.", e);
            return str;
        }
    }
}
