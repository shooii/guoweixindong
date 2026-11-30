package com.iflytek.sparkchain.core;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class QAParam {

    @SerializedName("header")
    private QAParam$Header header;

    @SerializedName("parameter")
    private QAParam$Parameter parameter;

    @SerializedName("payload")
    private QAParam$Payload payload;

    public QAParam$Header getHeader() {
        return this.header;
    }

    public QAParam$Parameter getParameter() {
        return this.parameter;
    }

    public QAParam$Payload getPayload() {
        return this.payload;
    }

    public void setHeader(QAParam$Header qAParam$Header) {
        this.header = qAParam$Header;
    }

    public void setParameter(QAParam$Parameter qAParam$Parameter) {
        this.parameter = qAParam$Parameter;
    }

    public void setPayload(QAParam$Payload qAParam$Payload) {
        this.payload = qAParam$Payload;
    }
}
