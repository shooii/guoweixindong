package com.iflytek.sparkchain.media.player;

import android.media.AudioTrack;
import android.media.AudioTrack$OnPlaybackPositionUpdateListener;
import com.iflytek.sparkchain.utils.log.LogUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$d$a implements AudioTrack$OnPlaybackPositionUpdateListener {
    final /* synthetic */ b$d a;

    public b$d$a(b$d b_d) {
        this.a = b_d;
    }

    @Override // android.media.AudioTrack$OnPlaybackPositionUpdateListener
    public void onMarkerReached(AudioTrack audioTrack) {
        LogUtil.i("PcmPlayer onMarkerReached");
        this.a.b.mEndLock.lock();
        try {
            this.a.b.mEndCondition.signalAll();
        } catch (Exception unused) {
        } finally {
            this.a.b.mEndLock.unlock();
        }
    }

    @Override // android.media.AudioTrack$OnPlaybackPositionUpdateListener
    public void onPeriodicNotification(AudioTrack audioTrack) {
    }
}
