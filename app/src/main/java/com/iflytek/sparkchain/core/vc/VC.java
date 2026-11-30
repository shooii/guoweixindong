package com.iflytek.sparkchain.core.vc;

import com.iflytek.sparkchain.core.AiHelper;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class VC {
    private static final String TAG = "VC";
    private VCCallbacks cbs;
    private int sessionId;
    protected int sid;
    private AtomicInteger usrTagId = new AtomicInteger(0);
    private HashMap<Integer, Object> contextMap = new HashMap<>();

    public VC() {
        this.sid = 0;
        this.sid = vcCreate();
    }

    public static /* synthetic */ void access$000(VC vc, int i) {
        vc.vcDestroy(i);
    }

    private native void setVCMosRatio(int i, float f);

    private native void setVCParamsBool(int i, int i2, String str, boolean z);

    private native void setVCParamsInt(int i, int i2, String str, int i3);

    private native void setVCParamsStr(int i, int i2, String str, String str2);

    private native int vcAddAudioUrl(int i, String str, String str2, String str3, int i2, long j, int i3);

    private native int vcCreate();

    private native void vcDestroy(int i);

    private native int vcGetProcess(int i, String str, String str2, int i2);

    private native int vcGetToken(int i, int i2);

    private native int vcGetTraninText(int i, String str, long j, int i2);

    private native int vcSubmitTask(int i, String str, String str2, int i2);

    private native int vcSubmitWithAudio(int i, String str, String str2, String str3, int i2, long j, int i3);

    private native int vcTTS(int i, String str, String str2, String str3, int i2, int i3, int i4);

    private native int vcTaskAdd(int i, String str, int i2);

    public int addAudioUrl(String str, String str2, String str3, int i, long j, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return vcAddAudioUrl(this.sid, str, str2, str3, i, j, iIncrementAndGet);
    }

    public void finalize() throws Throwable {
        super.finalize();
        AiHelper.getInst().getHandler().postDelayed(new VC$1(this, this.sid), 1000L);
    }

    public int getProcess(String str, String str2, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return vcGetProcess(this.sid, str, str2, iIncrementAndGet);
    }

    public int getToken(Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return vcGetToken(this.sid, iIncrementAndGet);
    }

    public int getTraninText(String str, long j, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return vcGetTraninText(this.sid, str, j, iIncrementAndGet);
    }

    public void mosRatio(float f) {
        setVCMosRatio(this.sid, f);
    }

    public void registerCallbacks(VCCallbacks vCCallbacks) {
        this.cbs = vCCallbacks;
    }

    public void setParams(int i, String str, int i2) {
        setVCParamsInt(this.sid, i, str, i2);
    }

    public int submitTask(String str, String str2, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return vcSubmitTask(this.sid, str, str2, iIncrementAndGet);
    }

    public int submitWithAudio(String str, String str2, String str3, int i, long j, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return vcSubmitWithAudio(this.sid, str, str2, str3, i, j, iIncrementAndGet);
    }

    public int taskAdd(String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return vcTaskAdd(this.sid, str, iIncrementAndGet);
    }

    public void vcErrorCallback(VC$VCError vC$VCError, int i) {
        VCCallbacks vCCallbacks = this.cbs;
        if (vCCallbacks != null) {
            vCCallbacks.onError(vC$VCError, this.contextMap.get(Integer.valueOf(i)));
        }
        this.contextMap.remove(Integer.valueOf(i));
    }

    public void vcProcessCallback(double d, double d2, double d3, double d4, int i) {
        VCCallbacks vCCallbacks = this.cbs;
        if (vCCallbacks != null) {
            vCCallbacks.onProcess(d, d2, d3, d4, this.contextMap.get(Integer.valueOf(i)));
        }
    }

    public void vcResultCallback(VC$VCResult vC$VCResult, int i) {
        VCCallbacks vCCallbacks = this.cbs;
        if (vCCallbacks != null) {
            vCCallbacks.onResult(vC$VCResult, this.contextMap.get(Integer.valueOf(i)));
        }
        if (!vC$VCResult.getKey().equals("tts") || vC$VCResult.getStatus() == 2) {
            this.contextMap.remove(Integer.valueOf(i));
        }
    }

    public int vcTTS(String str, String str2, String str3, int i, int i2, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return vcTTS(this.sid, str, str2, str3, i, i2, iIncrementAndGet);
    }

    public void setParams(int i, String str, String str2) {
        setVCParamsStr(this.sid, i, str, str2);
    }

    public void setParams(int i, String str, boolean z) {
        setVCParamsBool(this.sid, i, str, z);
    }
}
