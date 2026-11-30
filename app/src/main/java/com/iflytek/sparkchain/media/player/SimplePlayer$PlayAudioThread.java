package com.iflytek.sparkchain.media.player;

import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class SimplePlayer$PlayAudioThread extends Thread {
    final /* synthetic */ SimplePlayer this$0;

    private SimplePlayer$PlayAudioThread(SimplePlayer simplePlayer) {
        this.this$0 = simplePlayer;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            try {
                SimplePlayer.access$100(this.this$0).onStart();
                synchronized (SimplePlayer.access$200(this.this$0)) {
                    try {
                        if (SimplePlayer.access$300(this.this$0) != 0 && SimplePlayer.access$300(this.this$0) != 3) {
                            SimplePlayer.access$302(this.this$0, 2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                while (true) {
                    boolean zAccess$400 = SimplePlayer.access$400(this.this$0);
                    SimplePlayer simplePlayer = this.this$0;
                    if (zAccess$400) {
                        SimplePlayer.access$100(simplePlayer).onStop();
                        break;
                    }
                    int iAccess$300 = SimplePlayer.access$300(simplePlayer);
                    SimplePlayer simplePlayer2 = this.this$0;
                    if (iAccess$300 == 3) {
                        SimplePlayer.access$100(simplePlayer2).onPause();
                        SimplePlayer.access$500(this.this$0).pause();
                    } else if (SimplePlayer.access$300(simplePlayer2) == 2) {
                        SimplePlayer.access$500(this.this$0).play();
                    }
                    SimplePlayer.access$500(this.this$0).write(SimplePlayer.access$600(this.this$0), SimplePlayer.access$700(this.this$0), SimplePlayer.access$800(this.this$0));
                    SimplePlayer simplePlayer3 = this.this$0;
                    SimplePlayer.access$712(simplePlayer3, SimplePlayer.access$800(simplePlayer3));
                    if (SimplePlayer.access$700(this.this$0) >= SimplePlayer.access$600(this.this$0).length) {
                        this.this$0.onPlayComplete();
                        break;
                    }
                }
                synchronized (SimplePlayer.access$200(this.this$0)) {
                    SimplePlayer.access$302(this.this$0, 1);
                }
                if (SimplePlayer.access$500(this.this$0) == null) {
                    return;
                }
            } catch (Throwable th2) {
                synchronized (SimplePlayer.access$200(this.this$0)) {
                    SimplePlayer.access$302(this.this$0, 1);
                    if (SimplePlayer.access$500(this.this$0) != null) {
                        SimplePlayer.access$500(this.this$0).release();
                        SimplePlayer.access$502(this.this$0, null);
                    }
                    throw th2;
                }
            }
        } catch (Exception e) {
            Log.e("AudioPlayer", "play media failed:" + e);
            synchronized (SimplePlayer.access$200(this.this$0)) {
                SimplePlayer.access$302(this.this$0, 1);
                if (SimplePlayer.access$500(this.this$0) == null) {
                    return;
                }
            }
        }
        SimplePlayer.access$500(this.this$0).release();
        SimplePlayer.access$502(this.this$0, null);
    }

    public /* synthetic */ SimplePlayer$PlayAudioThread(SimplePlayer simplePlayer, SimplePlayer$1 simplePlayer$1) {
        this(simplePlayer);
    }
}
