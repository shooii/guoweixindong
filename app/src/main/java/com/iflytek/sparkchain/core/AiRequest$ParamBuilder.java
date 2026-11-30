package com.iflytek.sparkchain.core;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class AiRequest$ParamBuilder<T> extends AiBuilder {
    @Override // com.iflytek.sparkchain.core.AiBuilder
    public /* bridge */ /* synthetic */ void clean() {
        super.clean();
    }

    @Deprecated
    public T param(String str, AiRequest$Builder aiRequest$Builder) {
        if (aiRequest$Builder != null) {
            this.paramCount++;
            AiHelper.getInst().newBuilder(this.handle, str, aiRequest$Builder.handle);
        }
        return response();
    }

    public T paramFalse(String str) {
        return param(str, false);
    }

    public T paramFile(String str, byte[] bArr) {
        if (bArr != null) {
            this.paramCount++;
            add(str, bArr, b.FILE, c.OTHER);
        }
        return response();
    }

    public T paramTrue(String str) {
        return param(str, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private T response() {
        return this;
    }

    public T paramFile(String str, String str2) {
        return str2 != null ? paramFile(str, str2.getBytes()) : response();
    }

    public T param(String str, int i) {
        this.paramCount++;
        AiHelper.getInst().newInteger(this.handle, str, i);
        return response();
    }

    public T param(String str, double d) {
        this.paramCount++;
        AiHelper.getInst().newDouble(this.handle, str, d);
        return response();
    }

    public T param(String str, String str2) {
        if (str2 != null) {
            add(str, str2.getBytes());
        }
        return response();
    }

    public T param(String str, boolean z) {
        this.paramCount++;
        AiHelper.getInst().newBoolean(this.handle, str, z);
        return response();
    }

    public T param(String str, byte[] bArr) {
        if (bArr != null) {
            this.paramCount++;
            add(str, bArr);
        }
        return response();
    }
}
