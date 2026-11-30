package com.tencent.live2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class V2TXLiveDef$V2TXLiveMixStream {
    public int height;
    public V2TXLiveDef$V2TXLiveMixInputType inputType;
    public String streamId;
    public String userId;
    public int width;
    public int x;
    public int y;
    public int zOrder;

    public V2TXLiveDef$V2TXLiveMixStream(V2TXLiveDef$V2TXLiveMixStream v2TXLiveDef$V2TXLiveMixStream) {
        this.userId = v2TXLiveDef$V2TXLiveMixStream.userId;
        this.streamId = v2TXLiveDef$V2TXLiveMixStream.streamId;
        this.x = v2TXLiveDef$V2TXLiveMixStream.x;
        this.y = v2TXLiveDef$V2TXLiveMixStream.y;
        this.width = v2TXLiveDef$V2TXLiveMixStream.width;
        this.height = v2TXLiveDef$V2TXLiveMixStream.height;
        this.zOrder = v2TXLiveDef$V2TXLiveMixStream.zOrder;
        this.inputType = v2TXLiveDef$V2TXLiveMixStream.inputType;
    }

    public String toString() {
        return "[userId='" + this.userId + "'][streamId='" + this.streamId + "'][x=" + this.x + "][y=" + this.y + "][width=" + this.width + "][height=" + this.height + "][zOrder=" + this.zOrder + "][inputType=" + this.inputType + ']';
    }

    public V2TXLiveDef$V2TXLiveMixStream(String str, int i, int i2, int i3, int i4, int i5) {
        this.userId = str;
        this.x = i;
        this.y = i2;
        this.width = i3;
        this.height = i4;
        this.zOrder = i5;
        this.inputType = V2TXLiveDef$V2TXLiveMixInputType.V2TXLiveMixInputTypeAudioVideo;
    }

    public V2TXLiveDef$V2TXLiveMixStream() {
        this.userId = "";
        this.x = 0;
        this.y = 0;
        this.width = 0;
        this.height = 0;
        this.zOrder = 0;
        this.inputType = V2TXLiveDef$V2TXLiveMixInputType.V2TXLiveMixInputTypeAudioVideo;
    }
}
