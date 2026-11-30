package com.tencent.liteav.trtc;

import com.tencent.trtc.TRTCStatistics$TRTCLocalStatistics;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TrtcCloudJni$LocalStatistics {
    private TRTCStatistics$TRTCLocalStatistics a = new TRTCStatistics$TRTCLocalStatistics();

    public static /* synthetic */ TRTCStatistics$TRTCLocalStatistics a(TrtcCloudJni$LocalStatistics trtcCloudJni$LocalStatistics) {
        return trtcCloudJni$LocalStatistics.a;
    }

    public static void addLocalStatistics(TrtcCloudJni$LocalStatistics trtcCloudJni$LocalStatistics, ArrayList<TrtcCloudJni$LocalStatistics> arrayList) {
        arrayList.add(trtcCloudJni$LocalStatistics);
    }

    public static TrtcCloudJni$LocalStatistics createLocalStatistics(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        TrtcCloudJni$LocalStatistics trtcCloudJni$LocalStatistics = new TrtcCloudJni$LocalStatistics();
        TRTCStatistics$TRTCLocalStatistics tRTCStatistics$TRTCLocalStatistics = trtcCloudJni$LocalStatistics.a;
        tRTCStatistics$TRTCLocalStatistics.streamType = i;
        tRTCStatistics$TRTCLocalStatistics.width = i2;
        tRTCStatistics$TRTCLocalStatistics.height = i3;
        tRTCStatistics$TRTCLocalStatistics.frameRate = i4;
        tRTCStatistics$TRTCLocalStatistics.videoBitrate = i5;
        tRTCStatistics$TRTCLocalStatistics.audioBitrate = i7;
        tRTCStatistics$TRTCLocalStatistics.audioSampleRate = i6;
        tRTCStatistics$TRTCLocalStatistics.audioCaptureState = i8;
        return trtcCloudJni$LocalStatistics;
    }

    public static ArrayList<TrtcCloudJni$LocalStatistics> createLocalStatisticsArray() {
        return new ArrayList<>();
    }
}
