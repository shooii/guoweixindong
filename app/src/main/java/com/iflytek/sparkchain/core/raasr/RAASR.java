package com.iflytek.sparkchain.core.raasr;

import com.iflytek.sparkchain.core.AiHelper;
import com.iflytek.sparkchain.core.asr.RegionType;
import java.util.HashMap;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class RAASR {
    private static final String TAG = "RAASR";
    private RAASRCallbacks cbs;
    protected int sid;
    private AtomicInteger usrTagId = new AtomicInteger(0);
    private HashMap<Integer, Object> contextMap = new HashMap<>();

    public RAASR(String str, RegionType regionType) {
        this.sid = 0;
        this.sid = create(str == null ? "" : str, regionType);
    }

    public static /* synthetic */ void access$000(RAASR raasr, int i) {
        raasr.raasrDestroy(i);
    }

    private native int raasrCreate(String str);

    private native void raasrDestroy(int i);

    private native int raasrGetResultOnceAsync(int i, String str, int i2);

    private native int raasrOstCancelTask(int i, String str, String str2, int i2);

    private native int raasrOstDeleteTask(int i, String str, String str2, int i2);

    private native int raasrOstRetryTask(int i, String str, int i2);

    private native int raasrRegionCreate(String str, int i);

    private native int raasrStop(int i);

    private native int raasrUploadAsync(int i, String str, String str2, int i2);

    private native void setRAASRAudioMode(int i, String str);

    private native void setRAASRAudioUrl(int i, String str);

    private native void setRAASRCallbackUrl(int i, String str);

    private native void setRAASRCandidate(int i, int i2);

    private native void setRAASREngColloqproc(int i, boolean z);

    private native void setRAASREngRlang(int i, int i2);

    private native void setRAASREngSegMax(int i, int i2);

    private native void setRAASREngSegMin(int i, int i2);

    private native void setRAASREngSegWeight(int i, float f);

    private native void setRAASREngSmoothproc(int i, boolean z);

    private native void setRAASREngVadMargin(int i, int i2);

    private native void setRAASREngVadMdn(int i, int i2);

    private native void setRAASRHotWord(int i, String str);

    private native void setRAASRLanguage(int i, String str);

    private native void setRAASRLanguageType(int i, int i2);

    private native void setRAASROstAppVer(int i, String str);

    private native void setRAASROstAudioSize(int i, int i2);

    private native void setRAASROstAudioSrc(int i, String str);

    private native void setRAASROstCallbackKey(int i, String str);

    private native void setRAASROstCallbackSecret(int i, String str);

    private native void setRAASROstCombineMax(int i, int i2);

    private native void setRAASROstDeviceId(int i, String str);

    private native void setRAASROstDeviceImei(int i, String str);

    private native void setRAASROstDeviceImsi(int i, String str);

    private native void setRAASROstDeviceMac(int i, String str);

    private native void setRAASROstDeviceOther(int i, String str);

    private native void setRAASROstDhw(int i, String str);

    private native void setRAASROstDuration(int i, int i2);

    private native void setRAASROstEnableSubtitle(int i, int i2);

    private native void setRAASROstEncoding(int i, String str);

    private native void setRAASROstFeatureList(int i, Vector<String> vector);

    private native void setRAASROstFormat(int i, String str);

    private native void setRAASROstNbest(int i, int i2);

    private native void setRAASROstNetIsp(int i, String str);

    private native void setRAASROstNetType(int i, String str);

    private native void setRAASROstNunum(int i, int i2);

    private native void setRAASROstOutputType(int i, int i2);

    private native void setRAASROstPersonalization(int i, String str, String str2);

    private native void setRAASROstPostprocOn(int i, int i2);

    private native void setRAASROstProcinfoOn(int i, int i2);

    private native void setRAASROstResId(int i, String str);

    private native void setRAASROstResUrl(int i, String str);

    private native void setRAASROstResegment(int i, int i2);

    private native void setRAASROstSpeakerNum(int i, int i2);

    private native void setRAASROstTaskType(int i, String str);

    private native void setRAASROstUid(int i, String str);

    private native void setRAASROstVsppOn(int i, int i2);

    private native void setRAASROstVto(int i, int i2);

    private native void setRAASRParamsBool(int i, String str, boolean z);

    private native void setRAASRParamsInt(int i, String str, int i2);

    private native void setRAASRParamsStr(int i, String str, String str2);

    private native void setRAASRPd(int i, String str);

    private native void setRAASRResultType(int i, String str);

    private native void setRAASRRoleNum(int i, int i2);

    private native void setRAASRRoleType(int i, int i2);

    private native void setRAASRStandardWav(int i, int i2);

    private native void setRAASRTrackMode(int i, int i2);

    private native void setRAASRTransLanguage(int i, String str);

    private native void setRAASRTransMode(int i, int i2);

    public void OstAppVer(String str) {
        setRAASROstAppVer(this.sid, str);
    }

    public void OstAudioSize(int i) {
        setRAASROstAudioSize(this.sid, i);
    }

    public void OstAudioSrc(String str) {
        setRAASROstAudioSrc(this.sid, str);
    }

    public void OstCallbackKey(String str) {
        setRAASROstCallbackKey(this.sid, str);
    }

    public void OstCallbackSecret(String str) {
        setRAASROstCallbackSecret(this.sid, str);
    }

    public int OstCancelTask(String str, String str2, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return raasrOstCancelTask(this.sid, str, str2, iIncrementAndGet);
    }

    public void OstCombineMax(int i) {
        setRAASROstCombineMax(this.sid, i);
    }

    public int OstDeleteTask(String str, String str2, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return raasrOstDeleteTask(this.sid, str, str2, iIncrementAndGet);
    }

    public void OstDeviceId(String str) {
        setRAASROstDeviceId(this.sid, str);
    }

    public void OstDeviceImei(String str) {
        setRAASROstDeviceImei(this.sid, str);
    }

    public void OstDeviceImsi(String str) {
        setRAASROstDeviceImsi(this.sid, str);
    }

    public void OstDeviceMac(String str) {
        setRAASROstDeviceMac(this.sid, str);
    }

    public void OstDeviceOther(String str) {
        setRAASROstDeviceOther(this.sid, str);
    }

    public void OstDhw(String str) {
        setRAASROstDhw(this.sid, str);
    }

    public void OstDuration(int i) {
        setRAASROstDuration(this.sid, i);
    }

    public void OstEnableSubtitle(int i) {
        setRAASROstEnableSubtitle(this.sid, i);
    }

    public void OstEncoding(String str) {
        setRAASROstEncoding(this.sid, str);
    }

    public void OstFeatureList(Vector<String> vector) {
        setRAASROstFeatureList(this.sid, vector);
    }

    public void OstFormat(String str) {
        setRAASROstFormat(this.sid, str);
    }

    public void OstNbest(int i) {
        setRAASROstNbest(this.sid, i);
    }

    public void OstNetIsp(String str) {
        setRAASROstNetIsp(this.sid, str);
    }

    public void OstNetType(String str) {
        setRAASROstNetType(this.sid, str);
    }

    public void OstNunum(int i) {
        setRAASROstNunum(this.sid, i);
    }

    public void OstOutputType(int i) {
        setRAASROstOutputType(this.sid, i);
    }

    public void OstPersonalization(String str, String str2) {
        setRAASROstPersonalization(this.sid, str, str2);
    }

    public void OstPostprocOn(int i) {
        setRAASROstPostprocOn(this.sid, i);
    }

    public void OstProcinfoOn(int i) {
        setRAASROstProcinfoOn(this.sid, i);
    }

    public void OstResId(String str) {
        setRAASROstResId(this.sid, str);
    }

    public void OstResUrl(String str) {
        setRAASROstResUrl(this.sid, str);
    }

    public void OstResegment(int i) {
        setRAASROstResegment(this.sid, i);
    }

    public int OstRetryTask(String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return raasrOstRetryTask(this.sid, str, iIncrementAndGet);
    }

    public void OstSpeakerNum(int i) {
        setRAASROstSpeakerNum(this.sid, i);
    }

    public void OstTaskType(String str) {
        setRAASROstTaskType(this.sid, str);
    }

    public void OstUid(String str) {
        setRAASROstUid(this.sid, str);
    }

    public void OstVsppOn(int i) {
        setRAASROstVsppOn(this.sid, i);
    }

    public void OstVto(int i) {
        setRAASROstVto(this.sid, i);
    }

    public void audioMode(String str) {
        setRAASRAudioMode(this.sid, str);
    }

    public void audioUrl(String str) {
        setRAASRAudioUrl(this.sid, str);
    }

    public void callbackUrl(String str) {
        setRAASRCallbackUrl(this.sid, str);
    }

    public void candidate(int i) {
        setRAASRCandidate(this.sid, i);
    }

    public int create(String str, RegionType regionType) {
        return raasrRegionCreate(str, regionType.getValue());
    }

    public void engColloqproc(boolean z) {
        setRAASREngColloqproc(this.sid, z);
    }

    public void engRlang(int i) {
        setRAASREngRlang(this.sid, i);
    }

    public void engSegMax(int i) {
        setRAASREngSegMax(this.sid, i);
    }

    public void engSegMin(int i) {
        setRAASREngSegMin(this.sid, i);
    }

    public void engSegWeight(float f) {
        setRAASREngSegWeight(this.sid, f);
    }

    public void engSmoothproc(boolean z) {
        setRAASREngSmoothproc(this.sid, z);
    }

    public void engVadMargin(int i) {
        setRAASREngVadMargin(this.sid, i);
    }

    public void engVadMdn(int i) {
        setRAASREngVadMdn(this.sid, i);
    }

    public void finalize() throws Throwable {
        super.finalize();
        AiHelper.getInst().getHandler().postDelayed(new RAASR$a(this, this.sid), 1000L);
    }

    public int getResultOnceAsync(String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return raasrGetResultOnceAsync(this.sid, str, iIncrementAndGet);
    }

    public void hotWord(String str) {
        setRAASRHotWord(this.sid, str);
    }

    public void language(String str) {
        setRAASRLanguage(this.sid, str);
    }

    public void languageType(int i) {
        setRAASRLanguageType(this.sid, i);
    }

    public void pd(String str) {
        setRAASRPd(this.sid, str);
    }

    public void raasrErrorCallback(RAASR$RaAsrError rAASR$RaAsrError, int i) {
        RAASRCallbacks rAASRCallbacks = this.cbs;
        if (rAASRCallbacks != null) {
            rAASRCallbacks.onError(rAASR$RaAsrError, this.contextMap.get(Integer.valueOf(i)));
        }
        this.contextMap.remove(Integer.valueOf(i));
    }

    public void raasrProcessCallback(double d, double d2, double d3, double d4, int i) {
        RAASRCallbacks rAASRCallbacks = this.cbs;
        if (rAASRCallbacks != null) {
            rAASRCallbacks.onProcess(d, d2, d3, d4, this.contextMap.get(Integer.valueOf(i)));
        }
    }

    public void raasrResultCallback(RAASR$RaAsrResult rAASR$RaAsrResult, int i) {
        RAASRCallbacks rAASRCallbacks = this.cbs;
        if (rAASRCallbacks != null) {
            rAASRCallbacks.onResult(rAASR$RaAsrResult, this.contextMap.get(Integer.valueOf(i)));
        }
        this.contextMap.remove(Integer.valueOf(i));
    }

    public void registerCallbacks(RAASRCallbacks rAASRCallbacks) {
        this.cbs = rAASRCallbacks;
    }

    public void resultType(String str) {
        setRAASRResultType(this.sid, str);
    }

    public void roleNum(int i) {
        setRAASRRoleNum(this.sid, i);
    }

    public void roleType(int i) {
        setRAASRRoleType(this.sid, i);
    }

    public void setParams(String str, int i) {
        setRAASRParamsInt(this.sid, str, i);
    }

    public void standardWav(int i) {
        setRAASRStandardWav(this.sid, i);
    }

    public int stop() {
        return raasrStop(this.sid);
    }

    public void trackMode(int i) {
        setRAASRTrackMode(this.sid, i);
    }

    public void transLanguage(String str) {
        setRAASRTransLanguage(this.sid, str);
    }

    public void transMode(int i) {
        setRAASRTransMode(this.sid, i);
    }

    public int uploadAsync(String str, String str2, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return raasrUploadAsync(this.sid, str, str2, iIncrementAndGet);
    }

    public void setParams(String str, String str2) {
        setRAASRParamsStr(this.sid, str, str2);
    }

    public void setParams(String str, boolean z) {
        setRAASRParamsBool(this.sid, str, z);
    }

    public int create(String str) {
        return raasrCreate(str);
    }

    public RAASR(String str) {
        this.sid = 0;
        this.sid = create(str);
    }
}
