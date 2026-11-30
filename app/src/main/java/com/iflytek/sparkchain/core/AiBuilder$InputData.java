package com.iflytek.sparkchain.core;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiBuilder$InputData {
    private ByteBuffer buffer;
    private AiBuilder$InputData lastData;

    private AiBuilder$InputData() {
    }

    public static /* synthetic */ ByteBuffer access$102(AiBuilder$InputData aiBuilder$InputData, ByteBuffer byteBuffer) {
        aiBuilder$InputData.buffer = byteBuffer;
        return byteBuffer;
    }

    public ByteBuffer getBuffer() {
        return this.buffer;
    }

    public AiBuilder$InputData getLastData() {
        return this.lastData;
    }

    public void setBuffer(ByteBuffer byteBuffer) {
        this.buffer = byteBuffer;
    }

    public void setLastData(AiBuilder$InputData aiBuilder$InputData) {
        this.lastData = aiBuilder$InputData;
    }

    public /* synthetic */ AiBuilder$InputData(AiBuilder$1 aiBuilder$1) {
        this();
    }
}
