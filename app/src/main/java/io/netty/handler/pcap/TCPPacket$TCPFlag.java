package io.netty.handler.pcap;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public enum TCPPacket$TCPFlag {
    FIN(1),
    SYN(2),
    RST(4),
    PSH(8),
    ACK(16),
    URG(32),
    ECE(64),
    CWR(128);

    private final int value;

    TCPPacket$TCPFlag(int i) {
        this.value = i;
    }

    public static int getFlag(TCPPacket$TCPFlag... tCPPacket$TCPFlagArr) {
        int i = 0;
        for (TCPPacket$TCPFlag tCPPacket$TCPFlag : tCPPacket$TCPFlagArr) {
            i |= tCPPacket$TCPFlag.value;
        }
        return i;
    }
}
