package com.tencent.trtc;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TRTCCloudDef$TRTCSpeedTestResult {
    public int availableDownBandwidth;
    public int availableUpBandwidth;
    public int downJitter;
    public float downLostRate;
    public String errMsg;
    public String ip;
    public int quality;
    public int rtt;
    public boolean success;
    public int upJitter;
    public float upLostRate;

    public String toString() {
        return "success:" + this.success + " errMsg:" + this.errMsg + " ip:" + this.ip + " quality:" + this.quality + " upLostRate:" + this.upLostRate + " downLostRate:" + this.downLostRate + " rtt:" + this.rtt + " availableUpBandwidth:" + this.availableUpBandwidth + " availableDownBandwidth:" + this.availableDownBandwidth + " upJitter:" + this.upJitter + " downJitter:" + this.downJitter;
    }
}
