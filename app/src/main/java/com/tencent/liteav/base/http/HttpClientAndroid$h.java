package com.tencent.liteav.base.http;

import com.huawei.agconnect.exception.AGCServerException;
import com.tencent.rtmp.TXLiveConstants;
import defpackage.zz2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public enum HttpClientAndroid$h {
    kHTTP200OK(200),
    kHTTP204NoContent(204),
    kHTTP206PartialContent(zz2.CODE_SCANNER_PIPELINE_INFERENCE_ERROR),
    kHTTP301MovedPermanently(301),
    kHTTP302Found(com.umeng.ccg.c.q),
    kHTTP303SeeOther(com.umeng.ccg.c.r),
    kHTTP304NotModified(com.umeng.ccg.c.s),
    kHTTP307TemporaryRedirect(307),
    kHTTP308PermanentRedirect(308),
    kHTTP403Forbidden(AGCServerException.AUTHENTICATION_FAILED),
    kHTTP404NotFound(404),
    kHTTP405MethodNotAllowed(405),
    kHTTP503ServiceUnavailable(AGCServerException.SERVER_NOT_AVAILABLE),
    kSystemFileOpenFailed(1001),
    kSystemFileWriteFailed(1002),
    kSystemUnknownHost(1003),
    kSystemConnectHostFailed(1004),
    kSystemCreateSocketFailed(TXLiveConstants.PUSH_EVT_CHANGE_RESOLUTION),
    kSystemNetworkDisabled(TXLiveConstants.PUSH_EVT_CHANGE_BITRATE),
    kSystemConnectTimeout(TXLiveConstants.PUSH_EVT_FIRST_FRAME_AVAILABLE),
    kSystemConnectRefused(TXLiveConstants.PUSH_EVT_START_VIDEO_ENCODER),
    kSystemProtocolError(TXLiveConstants.PUSH_EVT_SEND_FIRST_VIDEO_FRAME),
    kSystemSSLError(1010),
    kUnknownError(1999);

    final int nativeValue;

    HttpClientAndroid$h(int i) {
        this.nativeValue = i;
    }
}
