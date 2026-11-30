package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface Attribute extends HttpData {
    @Override // io.netty.handler.codec.http.multipart.HttpData
    /* JADX INFO: renamed from: copy */
    Attribute mo74copy();

    @Override // io.netty.handler.codec.http.multipart.HttpData
    /* JADX INFO: renamed from: duplicate */
    Attribute mo75duplicate();

    String getValue() throws IOException;

    @Override // io.netty.handler.codec.http.multipart.HttpData
    /* JADX INFO: renamed from: replace */
    Attribute mo76replace(ByteBuf byteBuf);

    @Override // io.netty.handler.codec.http.multipart.HttpData, io.netty.handler.codec.http.multipart.InterfaceHttpData, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    Attribute retain();

    @Override // io.netty.handler.codec.http.multipart.HttpData, io.netty.handler.codec.http.multipart.InterfaceHttpData, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    Attribute retain(int i);

    @Override // io.netty.handler.codec.http.multipart.HttpData
    /* JADX INFO: renamed from: retainedDuplicate */
    Attribute mo77retainedDuplicate();

    void setValue(String str) throws IOException;

    @Override // io.netty.handler.codec.http.multipart.HttpData, io.netty.handler.codec.http.multipart.InterfaceHttpData, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    Attribute touch();

    @Override // io.netty.handler.codec.http.multipart.HttpData, io.netty.handler.codec.http.multipart.InterfaceHttpData, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    Attribute touch(Object obj);
}
