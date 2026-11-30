package com.huawei.hms.api;

import com.huawei.hms.core.aidl.CodecLookup;
import com.huawei.hms.core.aidl.DataBuffer;
import com.huawei.hms.core.aidl.IAIDLCallback$Stub;
import com.huawei.hms.core.aidl.MessageCodec;
import com.huawei.hms.core.aidl.ResponseHeader;
import com.huawei.hms.support.api.client.BundleResult;
import com.huawei.hms.support.api.client.ResultCallback;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class HuaweiApiClientImpl$c extends IAIDLCallback$Stub {
    final /* synthetic */ ResultCallback a;
    final /* synthetic */ HuaweiApiClientImpl b;

    public HuaweiApiClientImpl$c(HuaweiApiClientImpl huaweiApiClientImpl, ResultCallback resultCallback) {
        this.b = huaweiApiClientImpl;
        this.a = resultCallback;
    }

    @Override // com.huawei.hms.core.aidl.IAIDLCallback
    public void call(DataBuffer dataBuffer) {
        if (dataBuffer == null) {
            HMSLog.i("HuaweiApiClientImpl", "Exit asyncRequest onResult -1");
            this.a.onResult(new BundleResult(-1, null));
            return;
        }
        MessageCodec messageCodecFind = CodecLookup.find(dataBuffer.getProtocol());
        ResponseHeader responseHeader = new ResponseHeader();
        messageCodecFind.decode(dataBuffer.header, responseHeader);
        BundleResult bundleResult = new BundleResult(responseHeader.getStatusCode(), dataBuffer.getBody());
        HMSLog.i("HuaweiApiClientImpl", "Exit asyncRequest onResult");
        this.a.onResult(bundleResult);
    }
}
