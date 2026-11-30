package com.tencent.trtc;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TRTCStatistics {
    public int appCpu;
    public int downLoss;
    public int gatewayRtt;
    public ArrayList<TRTCStatistics$TRTCLocalStatistics> localArray;
    public long receiveBytes;
    public ArrayList<TRTCStatistics$TRTCRemoteStatistics> remoteArray;
    public int rtt;
    public long sendBytes;
    public int systemCpu;
    public int upLoss;
}
