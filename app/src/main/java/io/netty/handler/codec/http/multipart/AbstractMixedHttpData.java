package io.netty.handler.codec.http.multipart;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufHolder;
import io.netty.handler.codec.http.multipart.HttpData;
import io.netty.util.AbstractReferenceCounted;
import io.netty.util.ReferenceCounted;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
abstract class AbstractMixedHttpData<D extends HttpData> extends AbstractReferenceCounted implements HttpData {
    final String baseDir;
    final boolean deleteOnExit;
    private final long limitSize;
    D wrapped;

    public AbstractMixedHttpData(long j, String str, boolean z, D d) {
        this.limitSize = j;
        this.wrapped = d;
        this.baseDir = str;
        this.deleteOnExit = z;
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void addContent(ByteBuf byteBuf, boolean z) throws IOException {
        D d = this.wrapped;
        if (d instanceof AbstractMemoryHttpData) {
            try {
                checkSize(d.length() + ((long) byteBuf.readableBytes()));
                if (this.wrapped.length() + ((long) byteBuf.readableBytes()) > this.limitSize) {
                    D d2 = (D) makeDiskData();
                    ByteBuf byteBuf2 = ((AbstractMemoryHttpData) this.wrapped).getByteBuf();
                    if (byteBuf2 != null && byteBuf2.isReadable()) {
                        d2.addContent(byteBuf2.retain(), false);
                    }
                    this.wrapped.release();
                    this.wrapped = d2;
                }
            } catch (IOException e) {
                byteBuf.release();
                throw e;
            }
        }
        this.wrapped.addContent(byteBuf, z);
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void checkSize(long j) throws IOException {
        this.wrapped.checkSize(j);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(InterfaceHttpData interfaceHttpData) {
        return compareTo2(interfaceHttpData);
    }

    public ByteBuf content() {
        return this.wrapped.content();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    /* JADX INFO: renamed from: copy, reason: collision with other method in class */
    public D mo74copy() {
        return (D) this.wrapped.mo74copy();
    }

    @Override // io.netty.util.AbstractReferenceCounted
    public void deallocate() {
        delete();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public long definedLength() {
        return this.wrapped.definedLength();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void delete() {
        this.wrapped.delete();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    /* JADX INFO: renamed from: duplicate, reason: collision with other method in class */
    public D mo75duplicate() {
        return (D) this.wrapped.mo75duplicate();
    }

    public boolean equals(Object obj) {
        return this.wrapped.equals(obj);
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public byte[] get() throws IOException {
        return this.wrapped.get();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public ByteBuf getByteBuf() throws IOException {
        return this.wrapped.getByteBuf();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public Charset getCharset() {
        return this.wrapped.getCharset();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public ByteBuf getChunk(int i) throws IOException {
        return this.wrapped.getChunk(i);
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public File getFile() throws IOException {
        return this.wrapped.getFile();
    }

    @Override // io.netty.handler.codec.http.multipart.InterfaceHttpData
    public InterfaceHttpData$HttpDataType getHttpDataType() {
        return this.wrapped.getHttpDataType();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public long getMaxSize() {
        return this.wrapped.getMaxSize();
    }

    @Override // io.netty.handler.codec.http.multipart.InterfaceHttpData
    public String getName() {
        return this.wrapped.getName();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public String getString() throws IOException {
        return this.wrapped.getString();
    }

    public int hashCode() {
        return this.wrapped.hashCode();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public boolean isCompleted() {
        return this.wrapped.isCompleted();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public boolean isInMemory() {
        return this.wrapped.isInMemory();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public long length() {
        return this.wrapped.length();
    }

    public abstract D makeDiskData();

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public boolean renameTo(File file) throws IOException {
        return this.wrapped.renameTo(file);
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    /* JADX INFO: renamed from: replace, reason: collision with other method in class */
    public D mo76replace(ByteBuf byteBuf) {
        return (D) this.wrapped.mo76replace(byteBuf);
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public D retain() {
        return (D) super.retain();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    /* JADX INFO: renamed from: retainedDuplicate, reason: collision with other method in class */
    public D mo77retainedDuplicate() {
        return (D) this.wrapped.mo77retainedDuplicate();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void setCharset(Charset charset) {
        this.wrapped.setCharset(charset);
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void setContent(ByteBuf byteBuf) throws IOException {
        try {
            checkSize(byteBuf.readableBytes());
            if (byteBuf.readableBytes() > this.limitSize) {
                D d = this.wrapped;
                if (d instanceof AbstractMemoryHttpData) {
                    d.release();
                    this.wrapped = (D) makeDiskData();
                }
            }
            this.wrapped.setContent(byteBuf);
        } catch (IOException e) {
            byteBuf.release();
            throw e;
        }
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void setMaxSize(long j) {
        this.wrapped.setMaxSize(j);
    }

    public String toString() {
        return "Mixed: " + this.wrapped;
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public D touch() {
        this.wrapped.touch();
        return this;
    }

    public /* bridge */ /* synthetic */ ByteBufHolder touch(Object obj) {
        return touch(obj);
    }

    /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
    public int compareTo2(InterfaceHttpData interfaceHttpData) {
        return this.wrapped.compareTo(interfaceHttpData);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder copy() {
        return mo74copy();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder duplicate() {
        return mo75duplicate();
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public String getString(Charset charset) throws IOException {
        return this.wrapped.getString(charset);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder replace(ByteBuf byteBuf) {
        return mo76replace(byteBuf);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retain(int i) {
        return retain(i);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retainedDuplicate() {
        return mo77retainedDuplicate();
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ InterfaceHttpData touch() {
        return touch();
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ InterfaceHttpData retain() {
        return retain();
    }

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ InterfaceHttpData touch(Object obj) {
        return touch(obj);
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ InterfaceHttpData retain(int i) {
        return retain(i);
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ ReferenceCounted touch() {
        return touch();
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ ReferenceCounted retain() {
        return retain();
    }

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ ReferenceCounted touch(Object obj) {
        return touch(obj);
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ ReferenceCounted retain(int i) {
        return retain(i);
    }

    public /* bridge */ /* synthetic */ ByteBufHolder touch() {
        return touch();
    }

    public /* bridge */ /* synthetic */ ByteBufHolder retain() {
        return retain();
    }

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public D touch(Object obj) {
        this.wrapped.touch(obj);
        return this;
    }

    @Override // io.netty.util.AbstractReferenceCounted, io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public D retain(int i) {
        return (D) super.retain(i);
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void setContent(File file) throws IOException {
        checkSize(file.length());
        if (file.length() > this.limitSize) {
            D d = this.wrapped;
            if (d instanceof AbstractMemoryHttpData) {
                d.release();
                this.wrapped = (D) makeDiskData();
            }
        }
        this.wrapped.setContent(file);
    }

    @Override // io.netty.handler.codec.http.multipart.HttpData
    public void setContent(InputStream inputStream) throws IOException {
        D d = this.wrapped;
        if (d instanceof AbstractMemoryHttpData) {
            d.release();
            d = (D) makeDiskData();
            this.wrapped = d;
        }
        d.setContent(inputStream);
    }
}
