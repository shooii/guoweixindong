package com.tencent.trtc;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public abstract class TRTCCloudListener {
    public void onCameraDidReady() {
    }

    public void onConnectionLost() {
    }

    public void onConnectionRecovery() {
    }

    public void onMicDidReady() {
    }

    public void onScreenCapturePaused() {
    }

    public void onScreenCaptureResumed() {
    }

    public void onScreenCaptureStarted() {
    }

    public void onSendFirstLocalAudioFrame() {
    }

    public void onTryToReconnect() {
    }

    public void onEnterRoom(long j) {
    }

    public void onExitRoom(int i) {
    }

    public void onFirstAudioFrame(String str) {
    }

    public void onLocalRecordFragment(String str) {
    }

    public void onRemoteUserEnterRoom(String str) {
    }

    public void onScreenCaptureStopped(int i) {
    }

    public void onSendFirstLocalVideoFrame(int i) {
    }

    public void onSpeedTestResult(TRTCCloudDef$TRTCSpeedTestResult tRTCCloudDef$TRTCSpeedTestResult) {
    }

    public void onStatistics(TRTCStatistics tRTCStatistics) {
    }

    @Deprecated
    public void onUserEnter(String str) {
    }

    @Deprecated
    public void onAudioEffectFinished(int i, int i2) {
    }

    public void onAudioRouteChanged(int i, int i2) {
    }

    public void onDisConnectOtherRoom(int i, String str) {
    }

    public void onExperimentalEvent(String str, String str2) {
    }

    public void onLocalRecordBegin(int i, String str) {
    }

    public void onLocalRecordComplete(int i, String str) {
    }

    public void onLocalRecording(long j, String str) {
    }

    public void onNetworkQuality(TRTCCloudDef$TRTCQuality tRTCCloudDef$TRTCQuality, ArrayList<TRTCCloudDef$TRTCQuality> arrayList) {
    }

    public void onRecvSEIMsg(String str, byte[] bArr) {
    }

    public void onRemoteUserLeaveRoom(String str, int i) {
    }

    public void onSetMixTranscodingConfig(int i, String str) {
    }

    public void onStartPublishCDNStream(int i, String str) {
    }

    public void onStartPublishing(int i, String str) {
    }

    public void onStopPublishCDNStream(int i, String str) {
    }

    public void onStopPublishing(int i, String str) {
    }

    public void onSwitchRole(int i, String str) {
    }

    public void onSwitchRoom(int i, String str) {
    }

    public void onUpdateOtherRoomForwardMode(int i, String str) {
    }

    public void onUserAudioAvailable(String str, boolean z) {
    }

    @Deprecated
    public void onUserExit(String str, int i) {
    }

    public void onUserSubStreamAvailable(String str, boolean z) {
    }

    public void onUserVideoAvailable(String str, boolean z) {
    }

    public void onUserVoiceVolume(ArrayList<TRTCCloudDef$TRTCVolumeInfo> arrayList, int i) {
    }

    public void onConnectOtherRoom(String str, int i, String str2) {
    }

    public void onError(int i, String str, Bundle bundle) {
    }

    @Deprecated
    public void onSpeedTest(TRTCCloudDef$TRTCSpeedTestResult tRTCCloudDef$TRTCSpeedTestResult, int i, int i2) {
    }

    public void onWarning(int i, String str, Bundle bundle) {
    }

    public void onFirstVideoFrame(String str, int i, int i2, int i3) {
    }

    public void onMissCustomCmdMsg(String str, int i, int i2, int i3) {
    }

    public void onRecvCustomCmdMsg(String str, int i, int i2, byte[] bArr) {
    }

    public void onRemoteAudioStatusUpdated(String str, int i, int i2, Bundle bundle) {
    }

    public void onStartPublishMediaStream(String str, int i, String str2, Bundle bundle) {
    }

    public void onStopPublishMediaStream(String str, int i, String str2, Bundle bundle) {
    }

    public void onUpdatePublishMediaStream(String str, int i, String str2, Bundle bundle) {
    }

    public void onUserVideoSizeChanged(String str, int i, int i2, int i3) {
    }

    public void onCdnStreamStateChanged(String str, int i, int i2, String str2, Bundle bundle) {
    }

    public void onRemoteVideoStatusUpdated(String str, int i, int i2, int i3, Bundle bundle) {
    }
}
