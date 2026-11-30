package com.iflytek.sparkchain.core;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface AiRequest$BuilderApi {
    AiRequest$Builder audio(String str, String str2);

    AiRequest$Builder audio(String str, ByteBuffer byteBuffer);

    AiRequest$Builder audio(String str, byte[] bArr);

    AiRequest$Builder audioFile(String str, String str2);

    AiRequest$Builder audioFile(String str, ByteBuffer byteBuffer);

    AiRequest$Builder audioFile(String str, byte[] bArr);

    AiRequest$Builder begin();

    AiRequest build();

    AiRequest$Builder clear();

    AiRequest$Builder cont();

    AiRequest$Builder customText(String str, String str2, int i);

    AiRequest$Builder customTextFile(String str, byte[] bArr, int i);

    @Deprecated
    AiRequest$Builder dataStatus(DataStatus dataStatus);

    @Deprecated
    AiRequest$Builder desc(String str, AiRequest$Builder aiRequest$Builder);

    AiRequest$Builder end();

    AiRequest$HeaderHolder header();

    AiRequest$Builder image(String str, String str2);

    AiRequest$Builder image(String str, ByteBuffer byteBuffer);

    AiRequest$Builder image(String str, byte[] bArr);

    AiRequest$Builder imageFile(String str, String str2);

    AiRequest$Builder imageFile(String str, ByteBuffer byteBuffer);

    AiRequest$Builder imageFile(String str, byte[] bArr);

    AiRequest$Builder once();

    AiRequest$Builder param(String str, double d);

    AiRequest$Builder param(String str, int i);

    @Deprecated
    AiRequest$Builder param(String str, AiRequest$Builder aiRequest$Builder);

    AiRequest$Builder param(String str, String str2);

    AiRequest$Builder param(String str, boolean z);

    AiRequest$Builder param(String str, byte[] bArr);

    AiRequest$Builder paramFalse(String str);

    AiRequest$Builder paramFile(String str, String str2);

    AiRequest$Builder paramFile(String str, byte[] bArr);

    AiRequest$Builder paramTrue(String str);

    AiRequest$Builder payload(AiData aiData);

    AiRequest$ServiceHolder service(String str);

    AiRequest$Builder status(AiStatus aiStatus);

    AiRequest$Builder text(String str, String str2);

    AiRequest$Builder text(String str, String str2, String str3);

    AiRequest$Builder text(String str, ByteBuffer byteBuffer);

    AiRequest$Builder text(String str, byte[] bArr);

    AiRequest$Builder textFile(String str, String str2);

    AiRequest$Builder textFile(String str, ByteBuffer byteBuffer);

    AiRequest$Builder textFile(String str, byte[] bArr);

    AiRequest$Builder video(String str, String str2);

    AiRequest$Builder video(String str, ByteBuffer byteBuffer);

    AiRequest$Builder video(String str, byte[] bArr);

    AiRequest$Builder videoFile(String str, String str2);

    AiRequest$Builder videoFile(String str, ByteBuffer byteBuffer);

    AiRequest$Builder videoFile(String str, byte[] bArr);
}
