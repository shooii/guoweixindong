package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCStatistics$TRTCRemoteStatistics;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$RemoteStatistics {
    public TRTCStatistics$TRTCRemoteStatistics a = new TRTCStatistics$TRTCRemoteStatistics();

    public static void addRemoteStatistics(TrtcCloudJni$RemoteStatistics trtcCloudJni$RemoteStatistics, ArrayList<TrtcCloudJni$RemoteStatistics> arrayList) {
        arrayList.add(trtcCloudJni$RemoteStatistics);
    }

    public static TrtcCloudJni$RemoteStatistics createRemoteStatistics(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        TrtcCloudJni$RemoteStatistics trtcCloudJni$RemoteStatistics = new TrtcCloudJni$RemoteStatistics();
        TRTCStatistics$TRTCRemoteStatistics tRTCStatistics$TRTCRemoteStatistics = trtcCloudJni$RemoteStatistics.a;
        tRTCStatistics$TRTCRemoteStatistics.userId = str;
        tRTCStatistics$TRTCRemoteStatistics.streamType = i;
        tRTCStatistics$TRTCRemoteStatistics.width = i2;
        tRTCStatistics$TRTCRemoteStatistics.height = i3;
        tRTCStatistics$TRTCRemoteStatistics.frameRate = i4;
        tRTCStatistics$TRTCRemoteStatistics.audioPacketLoss = i11;
        tRTCStatistics$TRTCRemoteStatistics.videoPacketLoss = i5;
        tRTCStatistics$TRTCRemoteStatistics.videoBlockRate = i8;
        tRTCStatistics$TRTCRemoteStatistics.videoTotalBlockTime = i7;
        tRTCStatistics$TRTCRemoteStatistics.videoBitrate = i6;
        tRTCStatistics$TRTCRemoteStatistics.audioBitrate = i10;
        tRTCStatistics$TRTCRemoteStatistics.audioSampleRate = i9;
        tRTCStatistics$TRTCRemoteStatistics.audioTotalBlockTime = i12;
        tRTCStatistics$TRTCRemoteStatistics.audioBlockRate = i13;
        tRTCStatistics$TRTCRemoteStatistics.jitterBufferDelay = i14;
        tRTCStatistics$TRTCRemoteStatistics.point2PointDelay = i15;
        tRTCStatistics$TRTCRemoteStatistics.finalLoss = i16;
        tRTCStatistics$TRTCRemoteStatistics.remoteNetworkUplinkLoss = i17;
        tRTCStatistics$TRTCRemoteStatistics.remoteNetworkRTT = i18;
        return trtcCloudJni$RemoteStatistics;
    }

    public static ArrayList<TrtcCloudJni$RemoteStatistics> createRemoteStatisticsArray() {
        return new ArrayList<>();
    }
}
