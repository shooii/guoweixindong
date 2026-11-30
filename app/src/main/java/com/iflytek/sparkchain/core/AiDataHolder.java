package com.iflytek.sparkchain.core;

import com.iflytek.sparkchain.core.a;
import com.umeng.analytics.pro.cl;
import java.nio.ByteBuffer;
import java.security.InvalidParameterException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class AiDataHolder<T, O extends a> {
    protected ByteBuffer buffer;
    protected int handle;
    private final String key;
    protected O object;
    protected b from = b.MEM;
    private AiStatus status = AiStatus.BEGIN;
    private boolean updated = false;
    protected boolean isData = false;

    public AiDataHolder(O o, String str) {
        this.key = str;
        this.object = o;
        o.ref(this);
        this.handle = AiBuilder.getAtomicHandle();
    }

    private void sync(int i) {
        if (this.isData) {
            sync(this.handle, cl.i, Integer.valueOf(this.status.getValue()));
        }
        paramSync(this.handle);
        if (this.buffer != null) {
            AiHelper.getInst().newDirectBuffer(i, this.key, this.buffer, this.from.getValue(), type().getValue(), this.status.getValue(), this.buffer.capacity());
        }
    }

    public T begin() {
        this.status = (AiStatus) update(this.status, AiStatus.BEGIN);
        return response();
    }

    public T cont() {
        this.status = (AiStatus) update(this.status, AiStatus.CONTINUE);
        return response();
    }

    public T data(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2 = this.buffer;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.buffer = byteBuffer;
        this.isData = true;
        return response();
    }

    public T end() {
        this.status = (AiStatus) update(this.status, AiStatus.END);
        return response();
    }

    public T file(String str) {
        this.from = b.FILE;
        return data(str);
    }

    public void finalize() throws Throwable {
        try {
            super.finalize();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        AiHelper.getInst().delBuilder(this.handle);
    }

    public T once() {
        this.status = (AiStatus) update(this.status, AiStatus.ONCE);
        return response();
    }

    public abstract void paramSync(int i);

    public T status(AiStatus aiStatus) {
        this.status = (AiStatus) update(this.status, aiStatus);
        return response();
    }

    public void syncCtrl(int i) {
        sync(i);
        AiHelper.getInst().newBuilder(i, this.key, this.handle);
    }

    public void syncDesc(int i) {
        sync(i);
        AiHelper.getInst().newDesc(i, this.key, this.handle);
    }

    public abstract c type();

    public <P> P update(P p, P p2) {
        if (p != p2) {
            this.updated = true;
        }
        return p2;
    }

    public O valid() {
        if (this.isData && this.buffer == null) {
            throw new InvalidParameterException();
        }
        return this.object;
    }

    public T file(ByteBuffer byteBuffer) {
        this.from = b.FILE;
        return data(byteBuffer);
    }

    public T file(byte[] bArr) {
        this.from = b.FILE;
        return data(bArr);
    }

    public T data(String str) {
        return data(str.getBytes());
    }

    /* JADX WARN: Multi-variable type inference failed */
    private T response() {
        return this;
    }

    public T data(byte[] bArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
        byteBufferAllocateDirect.put(bArr);
        return data(byteBufferAllocateDirect);
    }

    public void sync(int i, String str, Boolean bool) {
        AiHelper.getInst().newBoolean(i, str, bool.booleanValue());
    }

    public void sync(int i, String str, Double d) {
        AiHelper.getInst().newDouble(i, str, d.doubleValue());
    }

    public void sync(int i, String str, Integer num) {
        AiHelper.getInst().newInteger(i, str, num.intValue());
    }

    public void sync(int i, String str, byte[] bArr) {
        AiHelper.getInst().newBuffer(i, str, bArr, b.MEM.getValue(), c.OTHER.getValue(), AiStatus.ONCE.getValue());
    }
}
