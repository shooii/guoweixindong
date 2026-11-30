package io.netty.channel;

import java.security.PrivilegedExceptionAction;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ChannelHandlerMask$2 implements PrivilegedExceptionAction<Boolean> {
    final /* synthetic */ Class val$handlerType;
    final /* synthetic */ String val$methodName;
    final /* synthetic */ Class[] val$paramTypes;

    public ChannelHandlerMask$2(Class cls, String str, Class[] clsArr) {
        this.val$handlerType = cls;
        this.val$methodName = str;
        this.val$paramTypes = clsArr;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.security.PrivilegedExceptionAction
    public Boolean run() throws Exception {
        try {
            return Boolean.valueOf(this.val$handlerType.getMethod(this.val$methodName, this.val$paramTypes).isAnnotationPresent(ChannelHandlerMask$Skip.class));
        } catch (NoSuchMethodException e) {
            if (ChannelHandlerMask.access$000().isDebugEnabled()) {
                ChannelHandlerMask.access$000().debug("Class {} missing method {}, assume we can not skip execution", new Object[]{this.val$handlerType, this.val$methodName, e});
            }
            return Boolean.FALSE;
        }
    }

    @Override // java.security.PrivilegedExceptionAction
    public /* bridge */ /* synthetic */ Boolean run() throws Exception {
        return run();
    }
}
