package io.netty.buffer;

import io.netty.util.ByteProcessor;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.ReferenceCounted;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.nio.channels.GatheringByteChannel;
import java.nio.channels.ScatteringByteChannel;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
class WrappedCompositeByteBuf extends CompositeByteBuf {
    private final CompositeByteBuf wrapped;

    public WrappedCompositeByteBuf(CompositeByteBuf compositeByteBuf) {
        super(compositeByteBuf.alloc());
        this.wrapped = compositeByteBuf;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final byte _getByte(int i) {
        return this.wrapped._getByte(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final int _getInt(int i) {
        return this.wrapped._getInt(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final int _getIntLE(int i) {
        return this.wrapped._getIntLE(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final long _getLong(int i) {
        return this.wrapped._getLong(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final long _getLongLE(int i) {
        return this.wrapped._getLongLE(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final short _getShort(int i) {
        return this.wrapped._getShort(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final short _getShortLE(int i) {
        return this.wrapped._getShortLE(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final int _getUnsignedMedium(int i) {
        return this.wrapped._getUnsignedMedium(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final int _getUnsignedMediumLE(int i) {
        return this.wrapped._getUnsignedMediumLE(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final void _setByte(int i, int i2) {
        this.wrapped._setByte(i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final void _setInt(int i, int i2) {
        this.wrapped._setInt(i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final void _setIntLE(int i, int i2) {
        this.wrapped._setIntLE(i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final void _setLong(int i, long j) {
        this.wrapped._setLong(i, j);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final void _setLongLE(int i, long j) {
        this.wrapped._setLongLE(i, j);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final void _setMedium(int i, int i2) {
        this.wrapped._setMedium(i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final void _setMediumLE(int i, int i2) {
        this.wrapped._setMediumLE(i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final void _setShort(int i, int i2) {
        this.wrapped._setShort(i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final void _setShortLE(int i, int i2) {
        this.wrapped._setShortLE(i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public CompositeByteBuf addComponent(ByteBuf byteBuf) {
        this.wrapped.addComponent(byteBuf);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public CompositeByteBuf addComponents(ByteBuf... byteBufArr) {
        this.wrapped.addComponents(byteBufArr);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    public CompositeByteBuf addFlattenedComponents(boolean z, ByteBuf byteBuf) throws IllegalReferenceCountException {
        this.wrapped.addFlattenedComponents(z, byteBuf);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final ByteBufAllocator alloc() {
        return this.wrapped.alloc();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final byte[] array() {
        return this.wrapped.array();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final int arrayOffset() {
        return this.wrapped.arrayOffset();
    }

    public ByteBuf asReadOnly() {
        return this.wrapped.asReadOnly();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int bytesBefore(byte b) {
        return this.wrapped.bytesBefore(b);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final int capacity() {
        return this.wrapped.capacity();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: clear */
    public final CompositeByteBuf mo76clear() {
        this.wrapped.mo76clear();
        return this;
    }

    public /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return compareTo((ByteBuf) obj);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final ByteBuf component(int i) {
        return this.wrapped.component(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final ByteBuf componentAtOffset(int i) {
        return this.wrapped.componentAtOffset(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    public CompositeByteBuf consolidate() throws IllegalReferenceCountException {
        this.wrapped.consolidate();
        return this;
    }

    public ByteBuf copy() {
        return this.wrapped.copy();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final void deallocate() {
        this.wrapped.deallocate();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public List<ByteBuf> decompose(int i, int i2) {
        return this.wrapped.decompose(i, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: discardReadBytes */
    public CompositeByteBuf mo15discardReadBytes() throws IllegalReferenceCountException {
        this.wrapped.mo15discardReadBytes();
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    public CompositeByteBuf discardReadComponents() throws IllegalReferenceCountException {
        this.wrapped.discardReadComponents();
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: discardSomeReadBytes */
    public CompositeByteBuf mo16discardSomeReadBytes() {
        this.wrapped.mo16discardSomeReadBytes();
        return this;
    }

    public ByteBuf duplicate() {
        return this.wrapped.duplicate();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int ensureWritable(int i, boolean z) {
        return this.wrapped.ensureWritable(i, z);
    }

    public final boolean equals(Object obj) {
        return this.wrapped.equals(obj);
    }

    public int forEachByte(ByteProcessor byteProcessor) {
        return this.wrapped.forEachByte(byteProcessor);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public int forEachByteAsc0(int i, int i2, ByteProcessor byteProcessor) throws Exception {
        return this.wrapped.forEachByteAsc0(i, i2, byteProcessor);
    }

    public int forEachByteDesc(ByteProcessor byteProcessor) {
        return this.wrapped.forEachByteDesc(byteProcessor);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public int forEachByteDesc0(int i, int i2, ByteProcessor byteProcessor) throws Exception {
        return this.wrapped.forEachByteDesc0(i, i2, byteProcessor);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public boolean getBoolean(int i) {
        return this.wrapped.getBoolean(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public byte getByte(int i) {
        return this.wrapped.getByte(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public int getBytes(int i, GatheringByteChannel gatheringByteChannel, int i2) throws IOException {
        return this.wrapped.getBytes(i, gatheringByteChannel, i2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public char getChar(int i) {
        return this.wrapped.getChar(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public CharSequence getCharSequence(int i, int i2, Charset charset) {
        return this.wrapped.getCharSequence(i, i2, charset);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public double getDouble(int i) {
        return this.wrapped.getDouble(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public float getFloat(int i) {
        return this.wrapped.getFloat(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int getInt(int i) {
        return this.wrapped.getInt(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int getIntLE(int i) {
        return this.wrapped.getIntLE(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public long getLong(int i) {
        return this.wrapped.getLong(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public long getLongLE(int i) {
        return this.wrapped.getLongLE(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int getMedium(int i) {
        return this.wrapped.getMedium(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int getMediumLE(int i) {
        return this.wrapped.getMediumLE(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public short getShort(int i) {
        return this.wrapped.getShort(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public short getShortLE(int i) {
        return this.wrapped.getShortLE(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public short getUnsignedByte(int i) {
        return this.wrapped.getUnsignedByte(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public long getUnsignedInt(int i) {
        return this.wrapped.getUnsignedInt(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public long getUnsignedIntLE(int i) {
        return this.wrapped.getUnsignedIntLE(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int getUnsignedMedium(int i) {
        return this.wrapped.getUnsignedMedium(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int getUnsignedMediumLE(int i) {
        return this.wrapped.getUnsignedMediumLE(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int getUnsignedShort(int i) {
        return this.wrapped.getUnsignedShort(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int getUnsignedShortLE(int i) {
        return this.wrapped.getUnsignedShortLE(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final boolean hasArray() {
        return this.wrapped.hasArray();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final boolean hasMemoryAddress() {
        return this.wrapped.hasMemoryAddress();
    }

    public final int hashCode() {
        return this.wrapped.hashCode();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int indexOf(int i, int i2, byte b) {
        return this.wrapped.indexOf(i, i2, b);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final ByteBuf internalComponent(int i) {
        return this.wrapped.internalComponent(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final ByteBuf internalComponentAtOffset(int i) {
        return this.wrapped.internalComponentAtOffset(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public ByteBuffer internalNioBuffer(int i, int i2) {
        return this.wrapped.internalNioBuffer(i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final boolean isAccessible() {
        return this.wrapped.isAccessible();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final boolean isDirect() {
        return this.wrapped.isDirect();
    }

    public boolean isReadOnly() {
        return this.wrapped.isReadOnly();
    }

    public final boolean isReadable() {
        return this.wrapped.isReadable();
    }

    public final boolean isWritable() {
        return this.wrapped.isWritable();
    }

    @Override // io.netty.buffer.CompositeByteBuf, java.lang.Iterable
    public Iterator<ByteBuf> iterator() {
        return this.wrapped.iterator();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: markReaderIndex */
    public final CompositeByteBuf mo77markReaderIndex() {
        this.wrapped.mo77markReaderIndex();
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: markWriterIndex */
    public final CompositeByteBuf mo78markWriterIndex() {
        this.wrapped.mo78markWriterIndex();
        return this;
    }

    public final int maxCapacity() {
        return this.wrapped.maxCapacity();
    }

    public int maxFastWritableBytes() {
        return this.wrapped.maxFastWritableBytes();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final int maxNumComponents() {
        return this.wrapped.maxNumComponents();
    }

    public final int maxWritableBytes() {
        return this.wrapped.maxWritableBytes();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final long memoryAddress() {
        return this.wrapped.memoryAddress();
    }

    public SwappedByteBuf newSwappedByteBuf() {
        return this.wrapped.newSwappedByteBuf();
    }

    public ByteBuffer nioBuffer() {
        return this.wrapped.nioBuffer();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public int nioBufferCount() {
        return this.wrapped.nioBufferCount();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public ByteBuffer[] nioBuffers(int i, int i2) {
        return this.wrapped.nioBuffers(i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final int numComponents() {
        return this.wrapped.numComponents();
    }

    public ByteBuf order(ByteOrder byteOrder) {
        return this.wrapped.order(byteOrder);
    }

    public boolean readBoolean() {
        return this.wrapped.readBoolean();
    }

    public byte readByte() {
        return this.wrapped.readByte();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public ByteBuf readBytes(int i) {
        return this.wrapped.readBytes(i);
    }

    public char readChar() {
        return this.wrapped.readChar();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public CharSequence readCharSequence(int i, Charset charset) {
        return this.wrapped.readCharSequence(i, charset);
    }

    public double readDouble() {
        return this.wrapped.readDouble();
    }

    public float readFloat() {
        return this.wrapped.readFloat();
    }

    public int readInt() {
        return this.wrapped.readInt();
    }

    public int readIntLE() {
        return this.wrapped.readIntLE();
    }

    public long readLong() {
        return this.wrapped.readLong();
    }

    public long readLongLE() {
        return this.wrapped.readLongLE();
    }

    public int readMedium() {
        return this.wrapped.readMedium();
    }

    public int readMediumLE() {
        return this.wrapped.readMediumLE();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public ByteBuf readRetainedSlice(int i) {
        return this.wrapped.readRetainedSlice(i);
    }

    public short readShort() {
        return this.wrapped.readShort();
    }

    public short readShortLE() {
        return this.wrapped.readShortLE();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public ByteBuf readSlice(int i) {
        return this.wrapped.readSlice(i);
    }

    public short readUnsignedByte() {
        return this.wrapped.readUnsignedByte();
    }

    public long readUnsignedInt() {
        return this.wrapped.readUnsignedInt();
    }

    public long readUnsignedIntLE() {
        return this.wrapped.readUnsignedIntLE();
    }

    public int readUnsignedMedium() {
        return this.wrapped.readUnsignedMedium();
    }

    public int readUnsignedMediumLE() {
        return this.wrapped.readUnsignedMediumLE();
    }

    public int readUnsignedShort() {
        return this.wrapped.readUnsignedShort();
    }

    public int readUnsignedShortLE() {
        return this.wrapped.readUnsignedShortLE();
    }

    public final int readableBytes() {
        return this.wrapped.readableBytes();
    }

    public final int readerIndex() {
        return this.wrapped.readerIndex();
    }

    public final int refCnt() {
        return this.wrapped.refCnt();
    }

    public boolean release() {
        return this.wrapped.release();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    public CompositeByteBuf removeComponent(int i) throws IllegalReferenceCountException {
        this.wrapped.removeComponent(i);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    public CompositeByteBuf removeComponents(int i, int i2) throws IllegalReferenceCountException {
        this.wrapped.removeComponents(i, i2);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: resetReaderIndex */
    public final CompositeByteBuf mo80resetReaderIndex() {
        this.wrapped.mo80resetReaderIndex();
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: resetWriterIndex */
    public final CompositeByteBuf mo81resetWriterIndex() {
        this.wrapped.mo81resetWriterIndex();
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: retain */
    public CompositeByteBuf mo33retain(int i) {
        this.wrapped.mo33retain(i);
        return this;
    }

    public ByteBuf retainedDuplicate() {
        return this.wrapped.retainedDuplicate();
    }

    public ByteBuf retainedSlice() {
        return this.wrapped.retainedSlice();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: setBoolean */
    public CompositeByteBuf mo36setBoolean(int i, boolean z) {
        this.wrapped.mo36setBoolean(i, z);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: setByte */
    public CompositeByteBuf mo37setByte(int i, int i2) throws IllegalReferenceCountException {
        this.wrapped.mo37setByte(i, i2);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public int setBytes(int i, InputStream inputStream, int i2) throws IOException {
        return this.wrapped.setBytes(i, inputStream, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: setChar */
    public CompositeByteBuf mo44setChar(int i, int i2) {
        this.wrapped.mo44setChar(i, i2);
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int setCharSequence(int i, CharSequence charSequence, Charset charset) {
        return this.wrapped.setCharSequence(i, charSequence, charset);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: setDouble */
    public CompositeByteBuf mo45setDouble(int i, double d) {
        this.wrapped.mo45setDouble(i, d);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: setFloat */
    public CompositeByteBuf mo46setFloat(int i, float f) {
        this.wrapped.mo46setFloat(i, f);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: setIndex */
    public final CompositeByteBuf mo82setIndex(int i, int i2) {
        this.wrapped.mo82setIndex(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: setInt */
    public CompositeByteBuf mo47setInt(int i, int i2) throws IllegalReferenceCountException {
        this.wrapped.mo47setInt(i, i2);
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public ByteBuf setIntLE(int i, int i2) {
        return this.wrapped.setIntLE(i, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: setLong */
    public CompositeByteBuf mo48setLong(int i, long j) throws IllegalReferenceCountException {
        this.wrapped.mo48setLong(i, j);
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public ByteBuf setLongLE(int i, long j) {
        return this.wrapped.setLongLE(i, j);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: setMedium */
    public CompositeByteBuf mo49setMedium(int i, int i2) throws IllegalReferenceCountException {
        this.wrapped.mo49setMedium(i, i2);
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public ByteBuf setMediumLE(int i, int i2) {
        return this.wrapped.setMediumLE(i, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: setShort */
    public CompositeByteBuf mo50setShort(int i, int i2) throws IllegalReferenceCountException {
        this.wrapped.mo50setShort(i, i2);
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public ByteBuf setShortLE(int i, int i2) {
        return this.wrapped.setShortLE(i, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: setZero */
    public CompositeByteBuf mo51setZero(int i, int i2) throws IllegalReferenceCountException {
        this.wrapped.mo51setZero(i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: skipBytes */
    public CompositeByteBuf mo52skipBytes(int i) throws IllegalReferenceCountException {
        this.wrapped.mo52skipBytes(i);
        return this;
    }

    public ByteBuf slice() {
        return this.wrapped.slice();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final int toByteIndex(int i) {
        return this.wrapped.toByteIndex(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final int toComponentIndex(int i) {
        return this.wrapped.toComponentIndex(i);
    }

    public String toString(Charset charset) {
        return this.wrapped.toString(charset);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: touch */
    public CompositeByteBuf mo53touch() {
        this.wrapped.mo53touch();
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final ByteBuf unwrap() {
        return this.wrapped;
    }

    public final int writableBytes() {
        return this.wrapped.writableBytes();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: writeBoolean */
    public CompositeByteBuf mo57writeBoolean(boolean z) throws IllegalReferenceCountException {
        this.wrapped.mo57writeBoolean(z);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: writeByte */
    public CompositeByteBuf mo58writeByte(int i) throws IllegalReferenceCountException {
        this.wrapped.mo58writeByte(i);
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int writeBytes(InputStream inputStream, int i) throws IOException {
        return this.wrapped.writeBytes(inputStream, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: writeChar */
    public CompositeByteBuf mo65writeChar(int i) throws IllegalReferenceCountException {
        this.wrapped.mo65writeChar(i);
        return this;
    }

    public int writeCharSequence(CharSequence charSequence, Charset charset) {
        return this.wrapped.writeCharSequence(charSequence, charset);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: writeDouble */
    public CompositeByteBuf mo66writeDouble(double d) throws IllegalReferenceCountException {
        this.wrapped.mo66writeDouble(d);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: writeFloat */
    public CompositeByteBuf mo67writeFloat(float f) throws IllegalReferenceCountException {
        this.wrapped.mo67writeFloat(f);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: writeInt */
    public CompositeByteBuf mo68writeInt(int i) throws IllegalReferenceCountException {
        this.wrapped.mo68writeInt(i);
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public ByteBuf writeIntLE(int i) {
        return this.wrapped.writeIntLE(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: writeLong */
    public CompositeByteBuf mo69writeLong(long j) throws IllegalReferenceCountException {
        this.wrapped.mo69writeLong(j);
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public ByteBuf writeLongLE(long j) {
        return this.wrapped.writeLongLE(j);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: writeMedium */
    public CompositeByteBuf mo70writeMedium(int i) throws IllegalReferenceCountException {
        this.wrapped.mo70writeMedium(i);
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public ByteBuf writeMediumLE(int i) {
        return this.wrapped.writeMediumLE(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: writeShort */
    public CompositeByteBuf mo71writeShort(int i) throws IllegalReferenceCountException {
        this.wrapped.mo71writeShort(i);
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public ByteBuf writeShortLE(int i) {
        return this.wrapped.writeShortLE(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: writeZero */
    public CompositeByteBuf mo72writeZero(int i) throws IllegalReferenceCountException {
        this.wrapped.mo72writeZero(i);
        return this;
    }

    public final int writerIndex() {
        return this.wrapped.writerIndex();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public CompositeByteBuf addComponent(int i, ByteBuf byteBuf) {
        this.wrapped.addComponent(i, byteBuf);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public CompositeByteBuf addComponents(Iterable<ByteBuf> iterable) {
        this.wrapped.addComponents(iterable);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf clear() {
        return mo76clear();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    public CompositeByteBuf consolidate(int i, int i2) throws IllegalReferenceCountException {
        this.wrapped.consolidate(i, i2);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf discardReadBytes() {
        return mo15discardReadBytes();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf discardSomeReadBytes() {
        return mo16discardSomeReadBytes();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf markReaderIndex() {
        return mo77markReaderIndex();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf markWriterIndex() {
        return mo78markWriterIndex();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf resetReaderIndex() {
        return mo80resetReaderIndex();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf resetWriterIndex() {
        return mo81resetWriterIndex();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf retain(int i) {
        return mo33retain(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf setBoolean(int i, boolean z) {
        return mo36setBoolean(i, z);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf setByte(int i, int i2) {
        return mo37setByte(i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf setChar(int i, int i2) {
        return mo44setChar(i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf setDouble(int i, double d) {
        return mo45setDouble(i, d);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf setFloat(int i, float f) {
        return mo46setFloat(i, f);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf setIndex(int i, int i2) {
        return mo82setIndex(i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf setInt(int i, int i2) {
        return mo47setInt(i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf setLong(int i, long j) {
        return mo48setLong(i, j);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf setMedium(int i, int i2) {
        return mo49setMedium(i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf setShort(int i, int i2) {
        return mo50setShort(i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf setZero(int i, int i2) {
        return mo51setZero(i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf skipBytes(int i) {
        return mo52skipBytes(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf touch(Object obj) {
        return mo54touch(obj);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf writeBoolean(boolean z) {
        return mo57writeBoolean(z);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf writeByte(int i) {
        return mo58writeByte(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf writeChar(int i) {
        return mo65writeChar(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf writeDouble(double d) {
        return mo66writeDouble(d);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf writeFloat(float f) {
        return mo67writeFloat(f);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf writeInt(int i) {
        return mo68writeInt(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf writeLong(long j) {
        return mo69writeLong(j);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf writeMedium(int i) {
        return mo70writeMedium(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf writeShort(int i) {
        return mo71writeShort(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf writeZero(int i) {
        return mo72writeZero(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public CompositeByteBuf addComponent(boolean z, ByteBuf byteBuf) {
        this.wrapped.addComponent(z, byteBuf);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public CompositeByteBuf addComponents(int i, ByteBuf... byteBufArr) {
        this.wrapped.addComponents(i, byteBufArr);
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int bytesBefore(int i, byte b) {
        return this.wrapped.bytesBefore(i, b);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf capacity(int i) {
        return mo14capacity(i);
    }

    public final int compareTo(ByteBuf byteBuf) {
        return this.wrapped.compareTo(byteBuf);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public ByteBuf copy(int i, int i2) {
        return this.wrapped.copy(i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf ensureWritable(int i) {
        return mo17ensureWritable(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int forEachByte(int i, int i2, ByteProcessor byteProcessor) {
        return this.wrapped.forEachByte(i, i2, byteProcessor);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int forEachByteDesc(int i, int i2, ByteProcessor byteProcessor) {
        return this.wrapped.forEachByteDesc(i, i2, byteProcessor);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf getBytes(int i, ByteBuf byteBuf, int i2) {
        return mo19getBytes(i, byteBuf, i2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean isReadable(int i) {
        return this.wrapped.isReadable(i);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean isWritable(int i) {
        return this.wrapped.isWritable(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public ByteBuffer nioBuffer(int i, int i2) {
        return this.wrapped.nioBuffer(i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public ByteBuffer[] nioBuffers() {
        return this.wrapped.nioBuffers();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final ByteOrder order() {
        return this.wrapped.order();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf readBytes(ByteBuf byteBuf, int i) {
        return mo26readBytes(byteBuf, i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf readerIndex(int i) {
        return mo79readerIndex(i);
    }

    public boolean release(int i) {
        return this.wrapped.release(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ ReferenceCounted mo34retain() {
        return mo32retain();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public ByteBuf retainedSlice(int i, int i2) {
        return this.wrapped.retainedSlice(i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf setBytes(int i, ByteBuf byteBuf, int i2) {
        return mo39setBytes(i, byteBuf, i2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public ByteBuf slice(int i, int i2) {
        return this.wrapped.slice(i, i2);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public String toString(int i, int i2, Charset charset) {
        return this.wrapped.toString(i, i2, charset);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ ReferenceCounted mo55touch() {
        return mo53touch();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf writeBytes(ByteBuf byteBuf, int i) {
        return mo60writeBytes(byteBuf, i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf writerIndex(int i) {
        return mo83writerIndex(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public CompositeByteBuf addComponent(boolean z, int i, ByteBuf byteBuf) {
        this.wrapped.addComponent(z, i, byteBuf);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public CompositeByteBuf addComponents(int i, Iterable<ByteBuf> iterable) {
        this.wrapped.addComponents(i, iterable);
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int bytesBefore(int i, int i2, byte b) {
        return this.wrapped.bytesBefore(i, i2, b);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: capacity */
    public CompositeByteBuf mo14capacity(int i) throws IllegalReferenceCountException {
        this.wrapped.mo14capacity(i);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: ensureWritable */
    public CompositeByteBuf mo17ensureWritable(int i) throws IllegalReferenceCountException {
        this.wrapped.mo17ensureWritable(i);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf getBytes(int i, ByteBuf byteBuf, int i2, int i3) {
        return mo20getBytes(i, byteBuf, i2, i3);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf readBytes(ByteBuf byteBuf, int i, int i2) {
        return mo27readBytes(byteBuf, i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: readerIndex */
    public final CompositeByteBuf mo79readerIndex(int i) {
        this.wrapped.mo79readerIndex(i);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: retain */
    public /* bridge */ /* synthetic */ ReferenceCounted mo35retain(int i) {
        return mo33retain(i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf setBytes(int i, ByteBuf byteBuf, int i2, int i3) {
        return mo40setBytes(i, byteBuf, i2, i3);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public final String toString() {
        return this.wrapped.toString();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: touch */
    public /* bridge */ /* synthetic */ ReferenceCounted mo56touch(Object obj) {
        return mo54touch(obj);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf writeBytes(ByteBuf byteBuf, int i, int i2) {
        return mo61writeBytes(byteBuf, i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: writerIndex */
    public final CompositeByteBuf mo83writerIndex(int i) {
        this.wrapped.mo83writerIndex(i);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public CompositeByteBuf addComponents(boolean z, ByteBuf... byteBufArr) {
        this.wrapped.addComponents(z, byteBufArr);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf getBytes(int i, OutputStream outputStream, int i2) throws IOException {
        return mo21getBytes(i, outputStream, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf readBytes(OutputStream outputStream, int i) throws IOException {
        return mo28readBytes(outputStream, i);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf retain() {
        return mo32retain();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf setBytes(int i, ByteBuffer byteBuffer) {
        return mo41setBytes(i, byteBuffer);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf touch() {
        return mo53touch();
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf writeBytes(ByteBuffer byteBuffer) {
        return mo62writeBytes(byteBuffer);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public CompositeByteBuf addComponents(boolean z, Iterable<ByteBuf> iterable) {
        this.wrapped.addComponents(z, iterable);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf getBytes(int i, ByteBuffer byteBuffer) {
        return mo22getBytes(i, byteBuffer);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf readBytes(ByteBuffer byteBuffer) {
        return mo29readBytes(byteBuffer);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: retain */
    public CompositeByteBuf mo32retain() {
        this.wrapped.mo32retain();
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf setBytes(int i, byte[] bArr) {
        return mo42setBytes(i, bArr);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: touch */
    public CompositeByteBuf mo54touch(Object obj) {
        this.wrapped.mo54touch(obj);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf writeBytes(byte[] bArr) {
        return mo63writeBytes(bArr);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf getBytes(int i, byte[] bArr) {
        return mo23getBytes(i, bArr);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf readBytes(byte[] bArr) {
        return mo30readBytes(bArr);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf setBytes(int i, byte[] bArr, int i2, int i3) {
        return mo43setBytes(i, bArr, i2, i3);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf writeBytes(byte[] bArr, int i, int i2) {
        return mo64writeBytes(bArr, i, i2);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf getBytes(int i, byte[] bArr, int i2, int i3) {
        return mo24getBytes(i, bArr, i2, i3);
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf readBytes(byte[] bArr, int i, int i2) {
        return mo31readBytes(bArr, i, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: setBytes */
    public CompositeByteBuf mo43setBytes(int i, byte[] bArr, int i2, int i3) throws IllegalReferenceCountException {
        this.wrapped.mo43setBytes(i, bArr, i2, i3);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf writeBytes(ByteBuf byteBuf) {
        return mo59writeBytes(byteBuf);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: getBytes */
    public CompositeByteBuf mo24getBytes(int i, byte[] bArr, int i2, int i3) throws IllegalReferenceCountException {
        this.wrapped.mo24getBytes(i, bArr, i2, i3);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf readBytes(ByteBuf byteBuf) {
        return mo25readBytes(byteBuf);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: setBytes */
    public CompositeByteBuf mo41setBytes(int i, ByteBuffer byteBuffer) throws IllegalReferenceCountException {
        this.wrapped.mo41setBytes(i, byteBuffer);
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int writeBytes(ScatteringByteChannel scatteringByteChannel, int i) throws IOException {
        return this.wrapped.writeBytes(scatteringByteChannel, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: getBytes */
    public CompositeByteBuf mo22getBytes(int i, ByteBuffer byteBuffer) throws IllegalReferenceCountException {
        this.wrapped.mo22getBytes(i, byteBuffer);
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int readBytes(GatheringByteChannel gatheringByteChannel, int i) throws IOException {
        return this.wrapped.readBytes(gatheringByteChannel, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: setBytes */
    public CompositeByteBuf mo40setBytes(int i, ByteBuf byteBuf, int i2, int i3) throws IllegalReferenceCountException {
        this.wrapped.mo40setBytes(i, byteBuf, i2, i3);
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int writeBytes(FileChannel fileChannel, long j, int i) throws IOException {
        return this.wrapped.writeBytes(fileChannel, j, i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: getBytes */
    public CompositeByteBuf mo20getBytes(int i, ByteBuf byteBuf, int i2, int i3) throws IllegalReferenceCountException {
        this.wrapped.mo20getBytes(i, byteBuf, i2, i3);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: readBytes */
    public CompositeByteBuf mo25readBytes(ByteBuf byteBuf) throws IllegalReferenceCountException {
        this.wrapped.mo25readBytes(byteBuf);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf setBytes(int i, ByteBuf byteBuf) {
        return mo38setBytes(i, byteBuf);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: writeBytes */
    public CompositeByteBuf mo59writeBytes(ByteBuf byteBuf) throws IllegalReferenceCountException {
        this.wrapped.mo59writeBytes(byteBuf);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public /* bridge */ /* synthetic */ ByteBuf getBytes(int i, ByteBuf byteBuf) {
        return mo18getBytes(i, byteBuf);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: readBytes */
    public CompositeByteBuf mo26readBytes(ByteBuf byteBuf, int i) throws IllegalReferenceCountException {
        this.wrapped.mo26readBytes(byteBuf, i);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public int setBytes(int i, ScatteringByteChannel scatteringByteChannel, int i2) throws IOException {
        return this.wrapped.setBytes(i, scatteringByteChannel, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: writeBytes */
    public CompositeByteBuf mo60writeBytes(ByteBuf byteBuf, int i) throws IllegalReferenceCountException {
        this.wrapped.mo60writeBytes(byteBuf, i);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: getBytes */
    public CompositeByteBuf mo21getBytes(int i, OutputStream outputStream, int i2) throws IllegalReferenceCountException, IOException {
        this.wrapped.mo21getBytes(i, outputStream, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: readBytes */
    public CompositeByteBuf mo27readBytes(ByteBuf byteBuf, int i, int i2) throws IllegalReferenceCountException {
        this.wrapped.mo27readBytes(byteBuf, i, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: setBytes */
    public CompositeByteBuf mo38setBytes(int i, ByteBuf byteBuf) throws IllegalReferenceCountException {
        this.wrapped.mo38setBytes(i, byteBuf);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: writeBytes */
    public CompositeByteBuf mo61writeBytes(ByteBuf byteBuf, int i, int i2) throws IllegalReferenceCountException {
        this.wrapped.mo61writeBytes(byteBuf, i, i2);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: getBytes */
    public CompositeByteBuf mo18getBytes(int i, ByteBuf byteBuf) {
        this.wrapped.mo18getBytes(i, byteBuf);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: readBytes */
    public CompositeByteBuf mo30readBytes(byte[] bArr) throws IllegalReferenceCountException {
        this.wrapped.mo30readBytes(bArr);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: setBytes */
    public CompositeByteBuf mo39setBytes(int i, ByteBuf byteBuf, int i2) throws IllegalReferenceCountException {
        this.wrapped.mo39setBytes(i, byteBuf, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: writeBytes */
    public CompositeByteBuf mo63writeBytes(byte[] bArr) throws IllegalReferenceCountException {
        this.wrapped.mo63writeBytes(bArr);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: getBytes */
    public CompositeByteBuf mo19getBytes(int i, ByteBuf byteBuf, int i2) throws IllegalReferenceCountException {
        this.wrapped.mo19getBytes(i, byteBuf, i2);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: readBytes */
    public CompositeByteBuf mo31readBytes(byte[] bArr, int i, int i2) throws IllegalReferenceCountException {
        this.wrapped.mo31readBytes(bArr, i, i2);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: setBytes */
    public CompositeByteBuf mo42setBytes(int i, byte[] bArr) {
        this.wrapped.mo42setBytes(i, bArr);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: writeBytes */
    public CompositeByteBuf mo64writeBytes(byte[] bArr, int i, int i2) throws IllegalReferenceCountException {
        this.wrapped.mo64writeBytes(bArr, i, i2);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: getBytes */
    public CompositeByteBuf mo23getBytes(int i, byte[] bArr) {
        this.wrapped.mo23getBytes(i, bArr);
        return this;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: readBytes */
    public CompositeByteBuf mo29readBytes(ByteBuffer byteBuffer) throws IllegalReferenceCountException {
        this.wrapped.mo29readBytes(byteBuffer);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public int setBytes(int i, FileChannel fileChannel, long j, int i2) throws IOException {
        return this.wrapped.setBytes(i, fileChannel, j, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: writeBytes */
    public CompositeByteBuf mo62writeBytes(ByteBuffer byteBuffer) throws IllegalReferenceCountException {
        this.wrapped.mo62writeBytes(byteBuffer);
        return this;
    }

    @Override // io.netty.buffer.CompositeByteBuf
    public int getBytes(int i, FileChannel fileChannel, long j, int i2) throws IOException {
        return this.wrapped.getBytes(i, fileChannel, j, i2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: io.netty.util.IllegalReferenceCountException */
    @Override // io.netty.buffer.CompositeByteBuf
    /* JADX INFO: renamed from: readBytes */
    public CompositeByteBuf mo28readBytes(OutputStream outputStream, int i) throws IllegalReferenceCountException, IOException {
        this.wrapped.mo28readBytes(outputStream, i);
        return this;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public int readBytes(FileChannel fileChannel, long j, int i) throws IOException {
        return this.wrapped.readBytes(fileChannel, j, i);
    }
}
