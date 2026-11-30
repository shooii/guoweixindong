package com.iflytek.sparkchain.core.rtasr;

import com.iflytek.sparkchain.core.AiHelper;
import com.iflytek.sparkchain.core.asr.RegionType;
import java.util.HashMap;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class RTASR {
    private static final String TAG = "RTASR";
    private RTASRCallbacks cbs;
    private int sessionId;
    protected int sid;
    private AtomicInteger usrTagId = new AtomicInteger(0);
    private HashMap<Integer, Object> contextMap = new HashMap<>();
    private AtomicBoolean isWrite = new AtomicBoolean(false);

    public RTASR(String str, RegionType regionType) {
        this.sid = 0;
        this.sid = create(str == null ? "" : str, regionType);
    }

    public static /* synthetic */ void access$000(RTASR rtasr, int i) {
        rtasr.rtasrDestroy(i);
    }

    private native int rtasrCreate(String str);

    private native void rtasrDestroy(int i);

    private native int rtasrRegionCreate(String str, int i);

    private native int rtasrStart(int i, int i2);

    private native int rtasrStop(int i, boolean z);

    private native int rtasrWrite(int i, byte[] bArr);

    private native void setRTASREngLangType(int i, int i2);

    private native void setRTASRLang(int i, String str);

    private native void setRTASROstAccent(int i, String str);

    private native void setRTASROstAppVer(int i, String str);

    private native void setRTASROstContextId(int i, String str);

    private native void setRTASROstDeviceId(int i, String str);

    private native void setRTASROstDeviceImei(int i, String str);

    private native void setRTASROstDeviceImsi(int i, String str);

    private native void setRTASROstDeviceMac(int i, String str);

    private native void setRTASROstDeviceOther(int i, String str);

    private native void setRTASROstDhw(int i, String str);

    private native void setRTASROstDhwMod(int i, int i2);

    private native void setRTASROstDid(int i, String str);

    private native void setRTASROstDomain(int i, String str);

    private native void setRTASROstDwa(int i, String str);

    private native void setRTASROstDyhotws(int i, int i2);

    private native void setRTASROstEncoding(int i, String str);

    private native void setRTASROstEos(int i, int i2);

    private native void setRTASROstFeatureList(int i, Vector<String> vector);

    private native void setRTASROstFormat(int i, String str);

    private native void setRTASROstFrameId(int i, int i2);

    private native void setRTASROstLanguageType(int i, int i2);

    private native void setRTASROstNetIsp(int i, String str);

    private native void setRTASROstNetType(int i, String str);

    private native void setRTASROstNunum(int i, int i2);

    private native void setRTASROstPersonalization(int i, String str, String str2);

    private native void setRTASROstPgsFlashFreq(int i, int i2);

    private native void setRTASROstPgsnum(int i, int i2);

    private native void setRTASROstPptaw(int i, int i2);

    private native void setRTASROstRequestId(int i, String str);

    private native void setRTASROstResId(int i, String str);

    private native void setRTASROstRf(int i, String str);

    private native void setRTASROstRlang(int i, int i2);

    private native void setRTASROstRsgid(int i, int i2);

    private native void setRTASROstSegMax(int i, int i2);

    private native void setRTASROstSegMin(int i, int i2);

    private native void setRTASROstSegWeight(int i, float f);

    private native void setRTASROstSpeexSize(int i, int i2);

    private native void setRTASROstSpkdia(int i, int i2);

    private native void setRTASROstUid(int i, String str);

    private native void setRTASROstVto(int i, int i2);

    private native void setRTASRParamsBool(int i, String str, boolean z);

    private native void setRTASRParamsInt(int i, String str, int i2);

    private native void setRTASRParamsStr(int i, String str, String str2);

    private native void setRTASRPd(int i, String str);

    private native void setRTASRPunc(int i, String str);

    private native void setRTASRRoleType(int i, int i2);

    private native void setRTASRTargetLang(int i, String str);

    private native void setRTASRTransStrategy(int i, int i2);

    private native void setRTASRTransType(int i, String str);

    private native void setRTASRVadMdn(int i, int i2);

    public void OstAccent(String str) {
        setRTASROstAccent(this.sid, str);
    }

    public void OstAppVer(String str) {
        setRTASROstAppVer(this.sid, str);
    }

    public void OstContextId(String str) {
        setRTASROstContextId(this.sid, str);
    }

    public void OstDeviceId(String str) {
        setRTASROstDeviceId(this.sid, str);
    }

    public void OstDeviceImei(String str) {
        setRTASROstDeviceImei(this.sid, str);
    }

    public void OstDeviceImsi(String str) {
        setRTASROstDeviceImsi(this.sid, str);
    }

    public void OstDeviceMac(String str) {
        setRTASROstDeviceMac(this.sid, str);
    }

    public void OstDeviceOther(String str) {
        setRTASROstDeviceOther(this.sid, str);
    }

    public void OstDhw(String str) {
        setRTASROstDhw(this.sid, str);
    }

    public void OstDhwMod(int i) {
        setRTASROstDhwMod(this.sid, i);
    }

    public void OstDid(String str) {
        setRTASROstDid(this.sid, str);
    }

    public void OstDomain(String str) {
        setRTASROstDomain(this.sid, str);
    }

    public void OstDwa(String str) {
        setRTASROstDwa(this.sid, str);
    }

    public void OstDyhotws(int i) {
        setRTASROstDyhotws(this.sid, i);
    }

    public void OstEncoding(String str) {
        setRTASROstEncoding(this.sid, str);
    }

    public void OstEos(int i) {
        setRTASROstEos(this.sid, i);
    }

    public void OstFeatureList(Vector<String> vector) {
        setRTASROstFeatureList(this.sid, vector);
    }

    public void OstFormat(String str) {
        setRTASROstFormat(this.sid, str);
    }

    public void OstFrameId(int i) {
        setRTASROstFrameId(this.sid, i);
    }

    public void OstLanguageType(int i) {
        setRTASROstLanguageType(this.sid, i);
    }

    public void OstNetIsp(String str) {
        setRTASROstNetIsp(this.sid, str);
    }

    public void OstNetType(String str) {
        setRTASROstNetType(this.sid, str);
    }

    public void OstNunum(int i) {
        setRTASROstNunum(this.sid, i);
    }

    public void OstPersonalization(String str, String str2) {
        setRTASROstPersonalization(this.sid, str, str2);
    }

    public void OstPgsFlashFreq(int i) {
        setRTASROstPgsFlashFreq(this.sid, i);
    }

    public void OstPgsnum(int i) {
        setRTASROstPgsnum(this.sid, i);
    }

    public void OstPptaw(int i) {
        setRTASROstPptaw(this.sid, i);
    }

    public void OstRequestId(String str) {
        setRTASROstRequestId(this.sid, str);
    }

    public void OstResId(String str) {
        setRTASROstResId(this.sid, str);
    }

    public void OstRf(String str) {
        setRTASROstRf(this.sid, str);
    }

    public void OstRlang(int i) {
        setRTASROstRlang(this.sid, i);
    }

    public void OstRsgid(int i) {
        setRTASROstRsgid(this.sid, i);
    }

    public void OstSegMax(int i) {
        setRTASROstSegMax(this.sid, i);
    }

    public void OstSegMin(int i) {
        setRTASROstSegMin(this.sid, i);
    }

    public void OstSegWeight(float f) {
        setRTASROstSegWeight(this.sid, f);
    }

    public void OstSpeexSize(int i) {
        setRTASROstSpeexSize(this.sid, i);
    }

    public void OstSpkdia(int i) {
        setRTASROstSpkdia(this.sid, i);
    }

    public void OstUid(String str) {
        setRTASROstUid(this.sid, str);
    }

    public void OstVto(int i) {
        setRTASROstVto(this.sid, i);
    }

    public int create(String str, RegionType regionType) {
        return rtasrRegionCreate(str, regionType.getValue());
    }

    public void engLangType(int i) {
        setRTASREngLangType(this.sid, i);
    }

    public void finalize() throws Throwable {
        super.finalize();
        AiHelper.getInst().getHandler().postDelayed(new RTASR$a(this, this.sid), 1000L);
    }

    public void lang(String str) {
        setRTASRLang(this.sid, str);
    }

    public void pd(String str) {
        setRTASRPd(this.sid, str);
    }

    public void punc(String str) {
        setRTASRPunc(this.sid, str);
    }

    public void registerCallbacks(RTASRCallbacks rTASRCallbacks) {
        this.cbs = rTASRCallbacks;
    }

    public void roleType(int i) {
        setRTASRRoleType(this.sid, i);
    }

    public void rtasrErrorCallback(RTASR$RtAsrError rTASR$RtAsrError, int i) {
        RTASRCallbacks rTASRCallbacks = this.cbs;
        if (rTASRCallbacks != null) {
            rTASRCallbacks.onError(rTASR$RtAsrError, this.contextMap.get(Integer.valueOf(i)));
        }
        this.sessionId = i;
        this.contextMap.remove(Integer.valueOf(i));
    }

    public void rtasrResultCallback(RTASR$RtAsrResult rTASR$RtAsrResult, int i) {
        if (rTASR$RtAsrResult == null) {
            return;
        }
        this.sessionId = i;
        RTASRCallbacks rTASRCallbacks = this.cbs;
        if (rTASRCallbacks != null) {
            rTASRCallbacks.onResult(rTASR$RtAsrResult, this.contextMap.get(Integer.valueOf(i)));
        }
        if (rTASR$RtAsrResult.getStatus() == 3) {
            this.contextMap.remove(Integer.valueOf(i));
        }
    }

    public void setParams(String str, int i) {
        setRTASRParamsInt(this.sid, str, i);
    }

    public int start(Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return rtasrStart(this.sid, iIncrementAndGet);
    }

    public int stop() {
        return rtasrStop(this.sid, false);
    }

    public void targetLang(String str) {
        setRTASRTargetLang(this.sid, str);
    }

    public void transStrategy(int i) {
        setRTASRTransStrategy(this.sid, i);
    }

    public void transType(String str) {
        setRTASRTransType(this.sid, str);
    }

    public void vadMdn(int i) {
        setRTASRVadMdn(this.sid, i);
    }

    public int write(byte[] bArr) {
        return rtasrWrite(this.sid, bArr);
    }

    public void setParams(String str, String str2) {
        setRTASRParamsStr(this.sid, str, str2);
    }

    public void setParams(String str, boolean z) {
        setRTASRParamsBool(this.sid, str, z);
    }

    public int stop(boolean z) {
        return rtasrStop(this.sid, z);
    }

    public int create(String str) {
        return rtasrCreate(str);
    }

    public RTASR(String str) {
        this.sid = 0;
        this.sid = create(str);
    }
}
