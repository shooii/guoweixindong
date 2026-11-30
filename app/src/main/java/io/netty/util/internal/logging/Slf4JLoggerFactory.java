package io.netty.util.internal.logging;

import defpackage.m33;
import defpackage.vn2;
import defpackage.xn2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class Slf4JLoggerFactory extends InternalLoggerFactory {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final InternalLoggerFactory INSTANCE = new Slf4JLoggerFactory();

    public Slf4JLoggerFactory(boolean z) {
        if (xn2.h() instanceof m33) {
            throw new NoClassDefFoundError("NOPLoggerFactory not supported");
        }
    }

    public static InternalLoggerFactory getInstanceWithNopCheck() {
        return Slf4JLoggerFactory$NopInstanceHolder.access$000();
    }

    public static InternalLogger wrapLogger(vn2 vn2Var) {
        return new Slf4JLogger(vn2Var);
    }

    @Override // io.netty.util.internal.logging.InternalLoggerFactory
    public InternalLogger newInstance(String str) {
        return wrapLogger(xn2.i(str));
    }

    @Deprecated
    public Slf4JLoggerFactory() {
    }
}
