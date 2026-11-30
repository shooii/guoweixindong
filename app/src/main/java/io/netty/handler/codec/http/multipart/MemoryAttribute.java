package io.netty.handler.codec.http.multipart;

import defpackage.d21;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.util.ReferenceCounted;
import io.netty.util.internal.ObjectUtil;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class MemoryAttribute extends AbstractMemoryHttpData implements Attribute {
    public MemoryAttribute(String str, String str2, Charset charset) throws IOException {
        super(str, charset, 0L);
        setValue(str2);
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractMemoryHttpData, io.netty.handler.codec.http.multipart.HttpData
    public void addContent(ByteBuf byteBuf, boolean z) throws IOException {
        try {
            long j = byteBuf.readableBytes();
            checkSize(this.size + j);
            long j2 = this.definedSize;
            if (j2 > 0) {
                long j3 = this.size;
                if (j2 < j3 + j) {
                    this.definedSize = j3 + j;
                }
            }
            super.addContent(byteBuf, z);
        } catch (IOException e) {
            byteBuf.release();
            throw e;
        }
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(InterfaceHttpData interfaceHttpData) {
        if (interfaceHttpData instanceof Attribute) {
            return compareTo((Attribute) interfaceHttpData);
        }
        StringBuilder sb = new StringBuilder("Cannot compare ");
        sb.append(getHttpDataType());
        d21.a(sb, interfaceHttpData.getHttpDataType());
        return 0;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    /* JADX INFO: renamed from: copy */
    public Attribute mo74copy() {
        ByteBuf byteBufContent = content();
        return mo76replace(byteBufContent != null ? byteBufContent.copy() : null);
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    /* JADX INFO: renamed from: duplicate */
    public Attribute mo75duplicate() {
        ByteBuf byteBufContent = content();
        return mo76replace(byteBufContent != null ? byteBufContent.duplicate() : null);
    }

    public boolean equals(Object obj) {
        if (obj instanceof Attribute) {
            return getName().equalsIgnoreCase(((Attribute) obj).getName());
        }
        return false;
    }

    @Override // io.netty.handler.codec.http.multipart.InterfaceHttpData
    public InterfaceHttpData$HttpDataType getHttpDataType() {
        return InterfaceHttpData$HttpDataType.Attribute;
    }

    @Override // io.netty.handler.codec.http.multipart.Attribute
    public String getValue() {
        return getByteBuf().toString(getCharset());
    }

    public int hashCode() {
        return getName().hashCode();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    /* JADX INFO: renamed from: replace */
    public Attribute mo76replace(ByteBuf byteBuf) {
        MemoryAttribute memoryAttribute = new MemoryAttribute(getName());
        memoryAttribute.setCharset(getCharset());
        if (byteBuf != null) {
            try {
                memoryAttribute.setContent(byteBuf);
            } catch (IOException e) {
                ll2.a(e);
                return null;
            }
        }
        memoryAttribute.setCompleted(isCompleted());
        return memoryAttribute;
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractHttpData
    public /* bridge */ /* synthetic */ ByteBufHolder retain() {
        return retain();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    /* JADX INFO: renamed from: retainedDuplicate */
    public Attribute mo77retainedDuplicate() {
        ByteBuf byteBufContent = content();
        if (byteBufContent == null) {
            return mo76replace((ByteBuf) null);
        }
        ByteBuf byteBufRetainedDuplicate = byteBufContent.retainedDuplicate();
        try {
            return mo76replace(byteBufRetainedDuplicate);
        } catch (Throwable th) {
            byteBufRetainedDuplicate.release();
            throw th;
        }
    }

    @Override // io.netty.handler.codec.http.multipart.Attribute
    public void setValue(String str) throws IOException {
        ObjectUtil.checkNotNull(str, "value");
        byte[] bytes = str.getBytes(getCharset());
        checkSize(bytes.length);
        ByteBuf byteBufWrappedBuffer = Unpooled.wrappedBuffer(bytes);
        if (this.definedSize > 0) {
            this.definedSize = byteBufWrappedBuffer.readableBytes();
        }
        setContent(byteBufWrappedBuffer);
    }

    public String toString() {
        return getName() + '=' + getValue();
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractMemoryHttpData, io.netty.handler.codec.http.multipart.AbstractHttpData
    public /* bridge */ /* synthetic */ ByteBufHolder touch() {
        return touch();
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractHttpData
    public /* bridge */ /* synthetic */ ByteBufHolder retain(int i) {
        return retain(i);
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractMemoryHttpData, io.netty.handler.codec.http.multipart.AbstractHttpData
    public /* bridge */ /* synthetic */ ByteBufHolder touch(Object obj) {
        return touch(obj);
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ HttpData retain() {
        return retain();
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractMemoryHttpData, io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ HttpData touch() {
        return touch();
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ HttpData retain(int i) {
        return retain(i);
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractMemoryHttpData, io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ HttpData touch(Object obj) {
        return touch(obj);
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ InterfaceHttpData retain() {
        return retain();
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractMemoryHttpData, io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ InterfaceHttpData touch() {
        return touch();
    }

    public MemoryAttribute(String str, long j) {
        this(str, j, HttpConstants.DEFAULT_CHARSET);
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ InterfaceHttpData retain(int i) {
        return retain(i);
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractMemoryHttpData, io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ InterfaceHttpData touch(Object obj) {
        return touch(obj);
    }

    public MemoryAttribute(String str, Charset charset) {
        super(str, charset, 0L);
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ ReferenceCounted retain() {
        return retain();
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractMemoryHttpData, io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ ReferenceCounted touch() {
        return touch();
    }

    public MemoryAttribute(String str, long j, Charset charset) {
        super(str, charset, j);
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ ReferenceCounted retain(int i) {
        return retain(i);
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractMemoryHttpData, io.netty.handler.codec.http.multipart.AbstractHttpData, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ ReferenceCounted touch(Object obj) {
        return touch(obj);
    }

    public MemoryAttribute(String str, String str2) throws IOException {
        this(str, str2, HttpConstants.DEFAULT_CHARSET);
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractHttpData
    public Attribute retain() {
        super.retain();
        return this;
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractMemoryHttpData, io.netty.handler.codec.http.multipart.AbstractHttpData
    public Attribute touch() {
        super.touch();
        return this;
    }

    public MemoryAttribute(String str) {
        this(str, HttpConstants.DEFAULT_CHARSET);
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractHttpData
    public Attribute retain(int i) {
        super.retain(i);
        return this;
    }

    @Override // io.netty.handler.codec.http.multipart.AbstractMemoryHttpData, io.netty.handler.codec.http.multipart.AbstractHttpData
    public Attribute touch(Object obj) {
        super.touch(obj);
        return this;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    /* JADX INFO: renamed from: copy */
    public /* bridge */ /* synthetic */ HttpData mo74copy() {
        return mo74copy();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    /* JADX INFO: renamed from: duplicate */
    public /* bridge */ /* synthetic */ HttpData mo75duplicate() {
        return mo75duplicate();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder copy() {
        return mo74copy();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder duplicate() {
        return mo75duplicate();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    /* JADX INFO: renamed from: retainedDuplicate */
    public /* bridge */ /* synthetic */ HttpData mo77retainedDuplicate() {
        return mo77retainedDuplicate();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retainedDuplicate() {
        return mo77retainedDuplicate();
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(InterfaceHttpData interfaceHttpData) {
        return compareTo2(interfaceHttpData);
    }

    public int compareTo(Attribute attribute) {
        return getName().compareToIgnoreCase(attribute.getName());
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    /* JADX INFO: renamed from: replace */
    public /* bridge */ /* synthetic */ HttpData mo76replace(ByteBuf byteBuf) {
        return mo76replace(byteBuf);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder replace(ByteBuf byteBuf) {
        return mo76replace(byteBuf);
    }
}
