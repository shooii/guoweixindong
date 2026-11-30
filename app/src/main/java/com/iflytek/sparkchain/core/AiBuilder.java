package com.iflytek.sparkchain.core;

import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
abstract class AiBuilder {
    private static final AtomicInteger atomicInteger = new AtomicInteger(0);
    private AiBuilder$InputData inputData;
    protected int paramCount = 0;
    protected AiStatus status = AiStatus.BEGIN;
    protected int handle = getAtomicHandle();

    private void clearInputData() {
        while (true) {
            AiBuilder$InputData aiBuilder$InputData = this.inputData;
            if (aiBuilder$InputData == null) {
                return;
            }
            aiBuilder$InputData.getBuffer().clear();
            this.inputData.setBuffer(null);
            this.inputData = this.inputData.getLastData();
        }
    }

    public static int getAtomicHandle() {
        return atomicInteger.incrementAndGet();
    }

    public void add(String str, byte[] bArr, b bVar, c cVar) {
        if (bArr == null) {
            return;
        }
        if (cVar.equals(c.OTHER)) {
            AiHelper.getInst().newBuffer(this.handle, str, bArr, bVar.getValue(), cVar.getValue(), this.status.getValue());
            return;
        }
        int length = bArr.length;
        c cVar2 = c.TEXT;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(length + (cVar == cVar2 ? 2 : 0));
        byteBufferAllocateDirect.put(bArr);
        if (cVar == cVar2) {
            byteBufferAllocateDirect.put((byte) 0);
        }
        if (this.inputData == null) {
            AiBuilder$InputData aiBuilder$InputData = new AiBuilder$InputData(null);
            this.inputData = aiBuilder$InputData;
            AiBuilder$InputData.access$102(aiBuilder$InputData, byteBufferAllocateDirect);
        } else {
            AiBuilder$InputData aiBuilder$InputData2 = new AiBuilder$InputData(null);
            aiBuilder$InputData2.setBuffer(byteBufferAllocateDirect);
            aiBuilder$InputData2.setLastData(this.inputData);
            this.inputData = aiBuilder$InputData2;
        }
        addDirectBuffer(str, byteBufferAllocateDirect, bVar, cVar.getValue());
    }

    public void addDirectBuffer(String str, ByteBuffer byteBuffer, b bVar, int i) {
        AiHelper.getInst().newDirectBuffer(this.handle, str, byteBuffer, bVar.getValue(), i, this.status.getValue(), byteBuffer.capacity());
    }

    public void clean() {
        AiHelper.getInst().paramClear(this.handle);
        AiHelper.getInst().inputClear(this.handle);
        clearInputData();
        this.paramCount = 0;
    }

    public void custom(String str, byte[] bArr, b bVar, int i, int i2) {
        if (bArr != null) {
            AiHelper.getInst().newCustom(this.handle, str, bArr, bVar.getValue(), i, i2);
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
        clearInputData();
    }

    public void add(String str, ByteBuffer byteBuffer, c cVar) {
        if (byteBuffer == null) {
            return;
        }
        add(str, byteBuffer, b.MEM, cVar);
    }

    public void add(String str, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        add(str, bArr, c.OTHER);
    }

    public void add(String str, ByteBuffer byteBuffer, b bVar, c cVar) {
        if (byteBuffer == null) {
            return;
        }
        if (cVar.equals(c.OTHER)) {
            AiHelper.getInst().newBuffer(this.handle, str, byteBuffer.array(), bVar.getValue(), cVar.getValue(), this.status.getValue());
        } else {
            addDirectBuffer(str, byteBuffer, bVar, cVar.getValue());
        }
    }

    public void add(String str, byte[] bArr, c cVar) {
        if (bArr == null) {
            return;
        }
        add(str, bArr, b.MEM, cVar);
    }
}
