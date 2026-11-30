package com.iflytek.sparkchain.media.player;

import android.os.Message;
import com.iflytek.sparkchain.media.record.a$a;
import com.iflytek.sparkchain.media.speech.SpeechError;
import com.iflytek.sparkchain.utils.FuncAdapter;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.iflytek.sparkchain.utils.log.LogUtil;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$d extends Thread {
    private int a;
    final /* synthetic */ b b;

    private b$d(b bVar) {
        this.b = bVar;
        this.a = b.access$300(bVar);
    }

    public int a() {
        return this.a;
    }

    /* JADX WARN: Code duplicated, block: B:144:0x0387  */
    /* JADX WARN: Undo finally extract visitor
    java.lang.NullPointerException: Cannot invoke "Object.hashCode()" because "this.second" is null
    	at jadx.core.utils.Pair.hashCode(Pair.java:35)
    	at java.base/java.util.HashMap.hash(Unknown Source)
    	at java.base/java.util.HashMap.getNode(Unknown Source)
    	at java.base/java.util.HashMap.containsKey(Unknown Source)
    	at jadx.core.dex.visitors.finaly.traverser.state.TraverserGlobalCommonState.hasBlocksBeenCached(TraverserGlobalCommonState.java:35)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.MergePathActivePathTraverserHandler.handle(MergePathActivePathTraverserHandler.java:174)
    	at jadx.core.dex.visitors.finaly.traverser.handlers.AbstractActivePathTraverserHandler.process(AbstractActivePathTraverserHandler.java:19)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.processHandlerImplementations(TraverserController.java:43)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.advance(TraverserController.java:156)
    	at jadx.core.dex.visitors.finaly.traverser.TraverserController.process(TraverserController.java:79)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.findCommonInsns(MarkFinallyVisitor.java:404)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.extractFinally(MarkFinallyVisitor.java:284)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.processTryBlock(MarkFinallyVisitor.java:202)
    	at jadx.core.dex.visitors.finaly.MarkFinallyVisitor.visit(MarkFinallyVisitor.java:135)
     */
    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            try {
                LogUtil.d("PcmPlayer", "start player");
                LogUtil.d("PcmPlayer", "mAudioFocus= " + b.access$400(this.b));
                boolean zAccess$400 = b.access$400(this.b);
                b bVar = this.b;
                if (zAccess$400) {
                    FuncAdapter.Lock(b.access$500(bVar), Boolean.valueOf(b.access$600(this.b)), this.b.afChangeListener);
                } else {
                    FuncAdapter.Lock(b.access$500(bVar), Boolean.valueOf(b.access$600(this.b)), null);
                }
                b.access$700(this.b).beginRead();
                synchronized (b.access$800(this.b)) {
                    try {
                        if (b.access$900(this.b) != 4 && b.access$900(this.b) != 3) {
                            b.access$902(this.b, 2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.b.startFadeIn();
                while (!b.access$1000(this.b).get()) {
                    b.access$1100(this.b);
                    if (b.access$900(this.b) == 2 || b.access$900(this.b) == 1 || b.access$1200(this.b)) {
                        boolean zPlayAble = b.access$700(this.b).playAble();
                        b bVar2 = this.b;
                        if (zPlayAble) {
                            if (b.access$1300(bVar2, 1, 2)) {
                                Message.obtain(b.access$1400(this.b), 2).sendToTarget();
                                LogUtil.d("BUFFERING to PLAYING  fading ");
                                this.b.startFadeIn();
                            }
                            int playPercent = b.access$700(this.b).getPlayPercent();
                            a$a palyAudioInfo = b.access$700(this.b).getPalyAudioInfo();
                            if (palyAudioInfo != null) {
                                b.access$1502(this.b, palyAudioInfo.a);
                                Message.obtain(b.access$1400(this.b), 3, playPercent, palyAudioInfo.d).sendToTarget();
                            }
                            if (b.access$1600(this.b).getPlayState() != 3) {
                                b.access$1600(this.b).play();
                            }
                            if (b.access$1700(this.b)) {
                                if (!b.access$700(this.b).isBufferingFinished() && !b.access$700(this.b).hasMoreBuffer(b.access$1800(this.b)) && Math.abs(b.access$1900(this.b) - 0.0f) >= 0.1f) {
                                    LogUtil.d("no more size  fading ");
                                    this.b.startFadeOut();
                                } else if (2 == b.access$900(this.b) && ((b.access$700(this.b).isBufferingFinished() || b.access$700(this.b).hasMoreBuffer(b.access$1800(this.b))) && Math.abs(b.access$1900(this.b) - 1.0f) >= 0.1f)) {
                                    LogUtil.d("has buffer  fading ");
                                    this.b.startFadeIn();
                                }
                            }
                            if (b.access$1200(this.b)) {
                                this.b.fading();
                            }
                            b.access$700(this.b).writeTrack(b.access$1600(this.b), b.access$2000(this.b));
                        } else {
                            if (b.access$700(bVar2).isOver()) {
                                LogUtil.d("play stoped");
                                int playbackHeadPosition = b.access$1600(this.b).getPlaybackHeadPosition();
                                int totalSize = (int) (b.access$700(this.b).getTotalSize() / 2);
                                if (totalSize > playbackHeadPosition && this.b.mEndLock.tryLock()) {
                                    b.access$1600(this.b).setNotificationMarkerPosition(totalSize);
                                    LogUtil.i("PcmPlayer setNotificationMarkerPosition");
                                    b.access$1600(this.b).setPlaybackPositionUpdateListener(new b$d$a(this));
                                    try {
                                        try {
                                            this.b.mEndCondition.await(1000L, TimeUnit.MILLISECONDS);
                                        } catch (InterruptedException e) {
                                            LogUtil.i("pcmplayer interrupted");
                                            e.printStackTrace();
                                        }
                                        this.b.mEndLock.unlock();
                                    } catch (Throwable th2) {
                                        this.b.mEndLock.unlock();
                                        throw th2;
                                    }
                                }
                                synchronized (b.access$800(this.b)) {
                                    try {
                                        LogUtil.i("pcmplayer isover stop:" + b.access$900(this.b));
                                        if (b.access$900(this.b) != 4) {
                                            b.access$902(this.b, 4);
                                            Message.obtain(b.access$1400(this.b), 4).sendToTarget();
                                        }
                                        b.access$1202(this.b, false);
                                    } catch (Throwable th3) {
                                        throw th3;
                                    }
                                }
                                break;
                            }
                            boolean zAccess$1200 = b.access$1200(this.b);
                            b bVar3 = this.b;
                            if (zAccess$1200) {
                                b.access$1202(bVar3, false);
                            } else {
                                if (b.access$1300(bVar3, 2, 1)) {
                                    LogUtil.d("play onpaused!");
                                    Message.obtain(b.access$1400(this.b), 1).sendToTarget();
                                }
                                Thread.sleep(5L);
                            }
                        }
                    } else {
                        int iAccess$900 = b.access$900(this.b);
                        b bVar4 = this.b;
                        if (iAccess$900 == 3) {
                            if (2 != b.access$1600(bVar4).getPlayState()) {
                                b.access$1600(this.b).pause();
                                LogUtil.d("pause done");
                                Message.obtain(b.access$1400(this.b), 1).sendToTarget();
                                if (b.access$1200(this.b)) {
                                    this.b.setSilence();
                                }
                            }
                            Thread.sleep(5L);
                        } else if (4 == b.access$900(bVar4)) {
                            this.b.setSilence();
                            break;
                        }
                    }
                    b.access$2102(this.b, null);
                    LogUtil.d("PcmPlayer", "player stopped");
                }
                if (b.access$1600(this.b) != null) {
                    b.access$1600(this.b).stop();
                }
                synchronized (b.access$800(this.b)) {
                    try {
                        b.access$902(this.b, 4);
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                if (b.access$1600(this.b) != null) {
                    b.access$1600(this.b).release();
                    b.access$1602(this.b, null);
                }
                if (b.access$400(this.b)) {
                    FuncAdapter.UnLock(b.access$500(this.b), Boolean.valueOf(b.access$600(this.b)), this.b.afChangeListener);
                } else {
                    FuncAdapter.UnLock(b.access$500(this.b), Boolean.valueOf(b.access$600(this.b)), null);
                }
            } catch (Throwable th5) {
                synchronized (b.access$800(this.b)) {
                    try {
                        b.access$902(this.b, 4);
                        if (b.access$1600(this.b) != null) {
                            b.access$1600(this.b).release();
                            b.access$1602(this.b, null);
                        }
                        boolean zAccess$401 = b.access$400(this.b);
                        b bVar5 = this.b;
                        if (zAccess$401) {
                            FuncAdapter.UnLock(b.access$500(bVar5), Boolean.valueOf(b.access$600(this.b)), this.b.afChangeListener);
                        } else {
                            FuncAdapter.UnLock(b.access$500(bVar5), Boolean.valueOf(b.access$600(this.b)), null);
                        }
                        b.access$2102(this.b, null);
                        LogUtil.d("PcmPlayer", "player stopped");
                        throw th5;
                    } catch (Throwable th6) {
                        throw th6;
                    }
                }
            }
        } catch (Exception e2) {
            LogUtil.e(e2);
            Message.obtain(b.access$1400(this.b), 0, new SpeechError(ErrorCode.ERROR_PLAY_MEDIA)).sendToTarget();
            synchronized (b.access$800(this.b)) {
                try {
                    b.access$902(this.b, 4);
                    if (b.access$1600(this.b) != null) {
                        b.access$1600(this.b).release();
                        b.access$1602(this.b, null);
                    }
                    if (b.access$400(this.b)) {
                        FuncAdapter.UnLock(b.access$500(this.b), Boolean.valueOf(b.access$600(this.b)), this.b.afChangeListener);
                    }
                } catch (Throwable th7) {
                    throw th7;
                }
            }
        }
        b.access$2102(this.b, null);
        LogUtil.d("PcmPlayer", "player stopped");
    }

    public void a(int i) {
        this.a = i;
    }

    public /* synthetic */ b$d(b bVar, b$a b_a) {
        this(bVar);
    }
}
