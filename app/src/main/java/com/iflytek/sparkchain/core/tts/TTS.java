package com.iflytek.sparkchain.core.tts;

import com.iflytek.sparkchain.core.AiHelper;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class TTS {
    private static final String TAG = "TTS";
    private TTSCallbacks cbs;
    private HashMap<Integer, Object> contextMap;
    protected int sid;
    private AtomicInteger usrTagId;

    public TTS(String str) {
        this.sid = 0;
        this.usrTagId = new AtomicInteger(0);
        this.contextMap = new HashMap<>();
        this.sid = create(str);
    }

    private native void setTTSBgs(int i, int i2);

    private native void setTTSBitDepth(int i, int i2);

    private native void setTTSChannels(int i, int i2);

    private native void setTTSEmotion(int i, int i2);

    private native void setTTSEncoding(int i, String str);

    private native void setTTSFrameSize(int i, int i2);

    private native void setTTSL5SilLen(int i, int i2);

    private native void setTTSParagraphSilLen(int i, int i2);

    private native void setTTSPitch(int i, int i2);

    private native void setTTSRdn(int i, int i2);

    private native void setTTSReg(int i, int i2);

    private native void setTTSRhy(int i, boolean z);

    private native void setTTSSampleRate(int i, int i2);

    private native void setTTSScn(int i, int i2);

    private native void setTTSSpeed(int i, int i2);

    private native void setTTSVcn(int i, String str);

    private native void setTTSVersion(int i, boolean z);

    private native void setTTSVolume(int i, int i2);

    private native int ttsArun(int i, String str, int i2);

    private native int ttsArunStream(int i, String str, int i2, int i3);

    private native int ttsCreate(String str, String str2, int i);

    private native void ttsSetParamsBool(int i, String str, boolean z);

    private native void ttsSetParamsInt(int i, String str, int i2);

    private native void ttsSetParamsStr(int i, String str, String str2);

    private native void ttsStop(int i);

    public int aRun(String str, int i, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return ttsArunStream(this.sid, str, i, iIncrementAndGet);
    }

    public void bgs(int i) {
        setTTSBgs(this.sid, i);
    }

    public void bitDepth(int i) {
        setTTSBitDepth(this.sid, i);
    }

    public void channels(int i) {
        setTTSChannels(this.sid, i);
    }

    public int create(String str) {
        return create(str, TTS$RequestType.Online.getValue());
    }

    public void emotion(int i) {
        setTTSEmotion(this.sid, i);
    }

    public void encoding(String str) {
        setTTSEncoding(this.sid, str);
    }

    public void finalize() throws Throwable {
        super.finalize();
        AiHelper.getInst().ttsObjDestroy(this.sid);
    }

    public void frameSize(int i) {
        setTTSFrameSize(this.sid, i);
    }

    public void l5SilLen(int i) {
        setTTSL5SilLen(this.sid, i);
    }

    public void paragraphSilLen(int i) {
        setTTSParagraphSilLen(this.sid, i);
    }

    public void pitch(int i) {
        setTTSPitch(this.sid, i);
    }

    public void rdn(int i) {
        setTTSRdn(this.sid, i);
    }

    public void reg(int i) {
        setTTSReg(this.sid, i);
    }

    public void registerCallbacks(TTSCallbacks tTSCallbacks) {
        this.cbs = tTSCallbacks;
    }

    public void rhy(boolean z) {
        setTTSRhy(this.sid, z);
    }

    public void sampleRate(int i) {
        setTTSSampleRate(this.sid, i);
    }

    public void scn(int i) {
        setTTSScn(this.sid, i);
    }

    public void setParams(String str, int i) {
        ttsSetParamsInt(this.sid, str, i);
    }

    public void speed(int i) {
        setTTSSpeed(this.sid, i);
    }

    public void stop() {
        ttsStop(this.sid);
    }

    public void ttsErrorCallback(TTS$TTSError tTS$TTSError, int i) {
        TTSCallbacks tTSCallbacks = this.cbs;
        if (tTSCallbacks != null) {
            tTSCallbacks.onError(tTS$TTSError, this.contextMap.get(Integer.valueOf(i)));
        }
        this.contextMap.remove(Integer.valueOf(i));
    }

    public void ttsEventCallback(TTS$TTSEvent tTS$TTSEvent, int i) {
        TTSCallbacks tTSCallbacks = this.cbs;
        if (tTSCallbacks != null) {
            tTSCallbacks.onEvent(tTS$TTSEvent, this.contextMap.get(Integer.valueOf(i)));
        }
        if (tTS$TTSEvent.getType() == 2) {
            this.contextMap.remove(Integer.valueOf(i));
        }
    }

    public void ttsResultCallback(TTS$TTSResult tTS$TTSResult, int i) {
        TTSCallbacks tTSCallbacks = this.cbs;
        if (tTSCallbacks != null) {
            tTSCallbacks.onResult(tTS$TTSResult, this.contextMap.get(Integer.valueOf(i)));
        }
        if (tTS$TTSResult.getStatus() == 2) {
            this.contextMap.remove(Integer.valueOf(i));
        }
    }

    public void vcn(String str) {
        setTTSVcn(this.sid, str);
    }

    public void version(boolean z) {
        setTTSVersion(this.sid, z);
    }

    public void volume(int i) {
        setTTSVolume(this.sid, i);
    }

    public void setParams(String str, String str2) {
        ttsSetParamsStr(this.sid, str, str2);
    }

    public void setParams(String str, boolean z) {
        ttsSetParamsBool(this.sid, str, z);
    }

    public int create(String str, int i) {
        return create(str, str, i);
    }

    public int create(String str, String str2, int i) {
        return ttsCreate(str, str2, i);
    }

    public int aRun(String str, int i) {
        return ttsArunStream(this.sid, str, i, 0);
    }

    public int aRun(String str) {
        return ttsArunStream(this.sid, str, 2, 0);
    }

    public int aRun(String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return ttsArun(this.sid, str, iIncrementAndGet);
    }

    public TTS() {
        this.sid = 0;
        this.usrTagId = new AtomicInteger(0);
        this.contextMap = new HashMap<>();
    }

    public TTS(String str, int i) {
        this.sid = 0;
        this.usrTagId = new AtomicInteger(0);
        this.contextMap = new HashMap<>();
        this.sid = create(str, i);
    }

    public TTS(String str, String str2, int i) {
        this.sid = 0;
        this.usrTagId = new AtomicInteger(0);
        this.contextMap = new HashMap<>();
        this.sid = create(str, str2, i);
    }
}
