package io.netty.handler.codec.http;

import io.netty.util.ReferenceCounted;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class HttpServerUpgradeHandler$UpgradeEvent implements ReferenceCounted {
    private final CharSequence protocol;
    private final FullHttpRequest upgradeRequest;

    public HttpServerUpgradeHandler$UpgradeEvent(CharSequence charSequence, FullHttpRequest fullHttpRequest) {
        this.protocol = charSequence;
        this.upgradeRequest = fullHttpRequest;
    }

    public CharSequence protocol() {
        return this.protocol;
    }

    @Override // io.netty.util.ReferenceCounted
    public int refCnt() {
        return this.upgradeRequest.refCnt();
    }

    @Override // io.netty.util.ReferenceCounted
    public boolean release() {
        return this.upgradeRequest.release();
    }

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public HttpServerUpgradeHandler$UpgradeEvent retain() {
        this.upgradeRequest.mo57retain();
        return this;
    }

    public String toString() {
        return "UpgradeEvent [protocol=" + ((Object) this.protocol) + ", upgradeRequest=" + this.upgradeRequest + ']';
    }

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public HttpServerUpgradeHandler$UpgradeEvent touch() {
        this.upgradeRequest.mo62touch();
        return this;
    }

    public FullHttpRequest upgradeRequest() {
        return this.upgradeRequest;
    }

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ ReferenceCounted retain(int i) {
        return retain(i);
    }

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ ReferenceCounted touch(Object obj) {
        return touch(obj);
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
    @Override // io.netty.util.ReferenceCounted
    public boolean release(int i) {
        return this.upgradeRequest.release(i);
    }

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ ReferenceCounted retain() {
        return retain();
    }

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public /* bridge */ /* synthetic */ ReferenceCounted touch() {
        return touch();
    }

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public HttpServerUpgradeHandler$UpgradeEvent retain(int i) {
        this.upgradeRequest.mo58retain(i);
        return this;
    }

    @Override // io.netty.util.ReferenceCounted, io.netty.channel.FileRegion
    public HttpServerUpgradeHandler$UpgradeEvent touch(Object obj) {
        this.upgradeRequest.mo63touch(obj);
        return this;
    }
}
