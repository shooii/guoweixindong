package com.iflytek.sparkchain.core.media.record;

import com.iflytek.sparkchain.media.RecorderHelper;
import com.iflytek.sparkchain.media.SimplePlayerHelper;
import com.iflytek.sparkchain.media.player.SimplePlayer$PlayerListener;
import com.iflytek.sparkchain.media.record.PcmRecorder$Builder;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@Deprecated
public class IFlyAudioManager extends RecorderHelper {
    public static IFlyAudioManager getInst() {
        return IFlyAudioManager$Holder.access$000();
    }

    @Deprecated
    public void initPcmRecorder(PcmRecorder$Builder pcmRecorder$Builder, PcmRecorder$PcmRecordListener pcmRecorder$PcmRecordListener) {
        RecorderHelper.getInst().init(RecorderHelper.genFrom(pcmRecorder$Builder), RecorderHelper.genFrom(pcmRecorder$PcmRecordListener));
    }

    @Deprecated
    public void pausePlay() {
        SimplePlayerHelper.getInst().pause();
    }

    @Deprecated
    public void playerInit(String str, SimplePlayer$PlayerListener simplePlayer$PlayerListener) {
        SimplePlayerHelper.getInst().init(str, simplePlayer$PlayerListener);
    }

    @Deprecated
    public void startPcmPlay() {
        SimplePlayerHelper.getInst().play();
    }

    @Deprecated
    public void stopPlay() {
        SimplePlayerHelper.getInst().stop();
    }

    @Deprecated
    public void playerInit(byte[] bArr, SimplePlayer$PlayerListener simplePlayer$PlayerListener) {
        SimplePlayerHelper.getInst().init(bArr, simplePlayer$PlayerListener);
    }
}
