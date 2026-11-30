package io.netty.channel.epoll;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
final class NativeStaticallyReferencedJniMethods {
    private NativeStaticallyReferencedJniMethods() {
    }

    public static native int epollerr();

    public static native int epollet();

    public static native int epollin();

    public static native int epollout();

    public static native int epollrdhup();

    public static native int iovMax();

    public static native boolean isSupportingRecvmmsg();

    public static native boolean isSupportingSendmmsg();

    public static native String kernelVersion();

    public static native long ssizeMax();

    public static native int tcpFastopenMode();

    public static native int tcpMd5SigMaxKeyLen();

    public static native int uioMaxIov();
}
