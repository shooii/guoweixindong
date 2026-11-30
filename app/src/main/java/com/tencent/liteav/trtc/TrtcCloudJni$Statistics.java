package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCStatistics;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$Statistics {
    private TRTCStatistics a = new TRTCStatistics();

    public static /* synthetic */ TRTCStatistics a(TrtcCloudJni$Statistics trtcCloudJni$Statistics) {
        return trtcCloudJni$Statistics.a;
    }

    public static TrtcCloudJni$Statistics createStatistics(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, ArrayList<TrtcCloudJni$LocalStatistics> arrayList, ArrayList<TrtcCloudJni$RemoteStatistics> arrayList2) {
        TrtcCloudJni$Statistics trtcCloudJni$Statistics = new TrtcCloudJni$Statistics();
        TRTCStatistics tRTCStatistics = trtcCloudJni$Statistics.a;
        tRTCStatistics.appCpu = i;
        tRTCStatistics.systemCpu = i2;
        tRTCStatistics.upLoss = i3;
        tRTCStatistics.downLoss = i4;
        tRTCStatistics.rtt = i5;
        tRTCStatistics.gatewayRtt = i6;
        tRTCStatistics.sendBytes = j;
        tRTCStatistics.receiveBytes = j2;
        tRTCStatistics.localArray = new ArrayList<>();
        trtcCloudJni$Statistics.a.remoteArray = new ArrayList<>();
        int i7 = 0;
        if (arrayList != null) {
            int size = arrayList.size();
            int i8 = 0;
            while (i8 < size) {
                TrtcCloudJni$LocalStatistics trtcCloudJni$LocalStatistics = arrayList.get(i8);
                i8++;
                trtcCloudJni$Statistics.a.localArray.add(TrtcCloudJni$LocalStatistics.a(trtcCloudJni$LocalStatistics));
            }
        }
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            while (i7 < size2) {
                TrtcCloudJni$RemoteStatistics trtcCloudJni$RemoteStatistics = arrayList2.get(i7);
                i7++;
                trtcCloudJni$Statistics.a.remoteArray.add(trtcCloudJni$RemoteStatistics.a);
            }
        }
        return trtcCloudJni$Statistics;
    }
}
