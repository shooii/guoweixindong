package com.iflytek.sparkchain.core;

import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.security.InvalidParameterException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AiRequest$Builder extends AiRequest$ParamBuilder<AiRequest$Builder> implements AiRequest$BuilderApi {
    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder audio(String str, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return this;
        }
        this.paramCount++;
        add(str, byteBuffer, c.AUDIO);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder audioFile(String str, ByteBuffer byteBuffer) {
        this.paramCount++;
        add(str, byteBuffer, b.FILE, c.AUDIO);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder begin() {
        return status(AiStatus.BEGIN);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest build() {
        return new AiRequest(this.handle, null);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder clear() {
        super.clean();
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder cont() {
        return status(AiStatus.CONTINUE);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder customText(String str, String str2, int i) {
        if (str2 == null) {
            return this;
        }
        this.paramCount++;
        return customTextFile(str, str2.getBytes(), i);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder customTextFile(String str, byte[] bArr, int i) {
        this.paramCount++;
        custom(str, bArr, b.FILE, c.TEXT.getValue(), i);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    @Deprecated
    public AiRequest$Builder dataStatus(DataStatus dataStatus) {
        this.status = dataStatus.next();
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    @Deprecated
    public AiRequest$Builder desc(String str, AiRequest$Builder aiRequest$Builder) {
        if (aiRequest$Builder == null) {
            return this;
        }
        this.paramCount++;
        AiHelper.getInst().newDesc(this.handle, str, aiRequest$Builder.handle);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder end() {
        return status(AiStatus.END);
    }

    @Override // com.iflytek.sparkchain.core.AiBuilder
    public void finalize() {
        try {
            super.finalize();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        AiHelper.getInst().delBuilder(this.handle);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$HeaderHolder header() {
        AiHelper.getInst().header(this.handle);
        return new AiRequest$HeaderHolder(this);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder image(String str, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return this;
        }
        this.paramCount++;
        add(str, byteBuffer, c.IMAGE);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder imageFile(String str, ByteBuffer byteBuffer) {
        this.paramCount++;
        add(str, byteBuffer, b.FILE, c.IMAGE);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder once() {
        return status(AiStatus.ONCE);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$ParamBuilder, com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public /* bridge */ /* synthetic */ AiRequest$Builder param(String str, double d) {
        return (AiRequest$Builder) super.param(str, d);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$ParamBuilder, com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public /* bridge */ /* synthetic */ AiRequest$Builder paramFalse(String str) {
        return (AiRequest$Builder) super.paramFalse(str);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$ParamBuilder, com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public /* bridge */ /* synthetic */ AiRequest$Builder paramFile(String str, String str2) {
        return (AiRequest$Builder) super.paramFile(str, str2);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$ParamBuilder, com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public /* bridge */ /* synthetic */ AiRequest$Builder paramTrue(String str) {
        return (AiRequest$Builder) super.paramTrue(str);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder payload(AiData aiData) {
        aiData.syncDesc(this.handle);
        return this;
    }

    public AiRequest$ServiceHolder service(String str, AiRequest$Builder aiRequest$Builder) {
        if (str == null) {
            throw new InvalidParameterException();
        }
        AiHelper.getInst().serviceParam(this.handle, str, aiRequest$Builder.handle);
        return new AiRequest$ServiceHolder(this);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder status(AiStatus aiStatus) {
        this.status = aiStatus;
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder text(String str, String str2, String str3) {
        if (str2 == null) {
            return this;
        }
        byte[] bytes = new byte[0];
        try {
            bytes = str2.getBytes(str3);
        } catch (UnsupportedEncodingException e) {
            Log.e("AEE", "text:" + e.toString());
        }
        return text(str, bytes);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder textFile(String str, ByteBuffer byteBuffer) {
        this.paramCount++;
        add(str, byteBuffer, b.FILE, c.TEXT);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder video(String str, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return this;
        }
        this.paramCount++;
        add(str, byteBuffer, c.VIDEO);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder videoFile(String str, ByteBuffer byteBuffer) {
        this.paramCount++;
        add(str, byteBuffer, b.FILE, c.VIDEO);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$ParamBuilder, com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public /* bridge */ /* synthetic */ AiRequest$Builder param(String str, int i) {
        return (AiRequest$Builder) super.param(str, i);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$ParamBuilder, com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public /* bridge */ /* synthetic */ AiRequest$Builder paramFile(String str, byte[] bArr) {
        return (AiRequest$Builder) super.paramFile(str, bArr);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$ParamBuilder, com.iflytek.sparkchain.core.AiRequest$BuilderApi
    @Deprecated
    public /* bridge */ /* synthetic */ AiRequest$Builder param(String str, AiRequest$Builder aiRequest$Builder) {
        return (AiRequest$Builder) super.param(str, aiRequest$Builder);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$ParamBuilder, com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public /* bridge */ /* synthetic */ AiRequest$Builder param(String str, String str2) {
        return (AiRequest$Builder) super.param(str, str2);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$ParamBuilder, com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public /* bridge */ /* synthetic */ AiRequest$Builder param(String str, boolean z) {
        return (AiRequest$Builder) super.param(str, z);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$ParamBuilder, com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public /* bridge */ /* synthetic */ AiRequest$Builder param(String str, byte[] bArr) {
        return (AiRequest$Builder) super.param(str, bArr);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder audioFile(String str, String str2) {
        return audioFile(str, str2.getBytes());
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder imageFile(String str, String str2) {
        return imageFile(str, str2.getBytes());
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder textFile(String str, String str2) {
        return textFile(str, str2.getBytes());
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder videoFile(String str, String str2) {
        return videoFile(str, str2.getBytes());
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder audio(String str, String str2) {
        return str2 == null ? this : audio(str, str2.getBytes());
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder audioFile(String str, byte[] bArr) {
        this.paramCount++;
        add(str, bArr, b.FILE, c.AUDIO);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder image(String str, String str2) {
        return str2 == null ? this : image(str, str2.getBytes());
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder imageFile(String str, byte[] bArr) {
        this.paramCount++;
        add(str, bArr, b.FILE, c.IMAGE);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder textFile(String str, byte[] bArr) {
        this.paramCount++;
        add(str, bArr, b.FILE, c.TEXT);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder video(String str, String str2) {
        return str2 == null ? this : video(str, str2.getBytes());
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder videoFile(String str, byte[] bArr) {
        this.paramCount++;
        add(str, bArr, b.FILE, c.VIDEO);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder audio(String str, byte[] bArr) {
        if (bArr == null) {
            return this;
        }
        this.paramCount++;
        add(str, bArr, c.AUDIO);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder image(String str, byte[] bArr) {
        if (bArr == null) {
            return this;
        }
        this.paramCount++;
        add(str, bArr, c.IMAGE);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder video(String str, byte[] bArr) {
        if (bArr == null) {
            return this;
        }
        this.paramCount++;
        add(str, bArr, c.VIDEO);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$ServiceHolder service(String str) {
        if (str == null) {
            throw new InvalidParameterException();
        }
        AiHelper.getInst().service(this.handle, str);
        return new AiRequest$ServiceHolder(this);
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder text(String str, String str2) {
        return str2 == null ? this : text(str, str2.getBytes());
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder text(String str, ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return this;
        }
        this.paramCount++;
        add(str, byteBuffer, c.TEXT);
        return this;
    }

    @Override // com.iflytek.sparkchain.core.AiRequest$BuilderApi
    public AiRequest$Builder text(String str, byte[] bArr) {
        if (bArr == null) {
            return this;
        }
        this.paramCount++;
        add(str, bArr, c.TEXT);
        return this;
    }
}
