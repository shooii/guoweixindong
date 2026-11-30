package com.iflytek.sparkchain.core.asr;

import android.text.TextUtils;
import android.util.Log;
import com.iflytek.sparkchain.core.AiHelper;
import com.umeng.analytics.pro.cl;
import com.umeng.ccg.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ASR {
    private static final String TAG = "AEE_ASR";
    private int sessionId;
    private AtomicInteger usrTagId = new AtomicInteger(0);
    private HashMap<Integer, Object> contextMap = new HashMap<>();
    private AsrCallbacks cbs = null;
    private AtomicBoolean isWrite = new AtomicBoolean(false);
    private final int index = asrCreate();

    public ASR(String str, String str2, String str3, RegionType regionType) {
        language(str);
        domain(str2);
        accent(str3);
        region(regionType.getValue());
    }

    public static /* synthetic */ int access$000(ASR asr) {
        return asr.index;
    }

    public static /* synthetic */ void access$100(ASR asr, int i) {
        asr.asrDestroy(i);
    }

    private native int asrCreate();

    private native void asrDestroy(int i);

    private native void asrSetParamsBool(int i, String str, boolean z);

    private native void asrSetParamsInt(int i, String str, int i2);

    private native void asrSetParamsStr(int i, String str, String str2);

    private native int asrStart(int i, int i2);

    private native int asrStartWithAudioAttributes(int i, int i2, int i3, String str, int i4, int i5, int i6);

    private native int asrStop(int i, boolean z);

    private native int asrWrite(int i, byte[] bArr);

    private ASR$ASRResult parseJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            ASR$ASRResult aSR$ASRResult = new ASR$ASRResult(this);
            aSR$ASRResult.setBegin(jSONObject.optInt("begin"));
            aSR$ASRResult.setEnd(jSONObject.optInt(cl.s));
            aSR$ASRResult.setSid(jSONObject.optString("sid"));
            aSR$ASRResult.setBestMatchText(jSONObject.optString("bestMatchText"));
            aSR$ASRResult.setStatus(jSONObject.optInt(cl.i));
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("transcriptions");
            ArrayList arrayList = new ArrayList();
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                    Transcription transcription = new Transcription();
                    transcription.setIndex(jSONObject2.optInt(a.H));
                    JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("segments");
                    ArrayList arrayList2 = new ArrayList();
                    if (jSONArrayOptJSONArray2 != null) {
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                            JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i2);
                            Segment segment = new Segment();
                            segment.setScore(jSONObject3.optInt("score"));
                            segment.setText(jSONObject3.optString("text"));
                            segment.setLg(jSONObject3.optString("lg"));
                            arrayList2.add(segment);
                        }
                    }
                    transcription.setSegments(arrayList2);
                    arrayList.add(transcription);
                }
            }
            aSR$ASRResult.setTranscriptions(arrayList);
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("vads");
            ArrayList arrayList3 = new ArrayList();
            if (jSONArrayOptJSONArray3 != null) {
                for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                    JSONObject jSONObject4 = jSONArrayOptJSONArray3.getJSONObject(i3);
                    Vad vad = new Vad();
                    vad.setBegin(jSONObject4.optInt("begin"));
                    vad.setEnd(jSONObject4.optInt(cl.s));
                    arrayList3.add(vad);
                }
            }
            aSR$ASRResult.setVads(arrayList3);
            return aSR$ASRResult;
        } catch (JSONException e) {
            Log.w(TAG, "Java tts parseJson:" + e.toString());
            return null;
        }
    }

    private native void setAsrAccent(int i, String str);

    private native void setAsrDomain(int i, String str);

    private native void setAsrDwa(int i, String str);

    private native void setAsrLanguage(int i, String str);

    private native void setAsrNbest(int i, int i2);

    private native void setAsrNunum(int i, boolean z);

    private native void setAsrPd(int i, String str);

    private native void setAsrPtt(int i, boolean z);

    private native void setAsrResultTimeout(int i, int i2);

    private native void setAsrRlang(int i, String str);

    private native void setAsrSpeexSize(int i, int i2);

    private native void setAsrVadEos(int i, int i2);

    private native void setAsrVinfo(int i, boolean z);

    private native void setAsrWbest(int i, int i2);

    private native void setDhw(int i, String str);

    private native void setLn(int i, String str);

    private native void setLtc(int i, int i2);

    private native void setOpt(int i, int i2);

    private native void setProc(int i, boolean z);

    private native void setRegion(int i, int i2);

    private native void setSmth(int i, boolean z);

    private native void setSvad(int i, int i2);

    private native void setTargetLanguages(int i, String str);

    private native void setVadEnable(int i, boolean z);

    private native void setVgap(int i, int i2);

    public void accent(String str) {
        setAsrAccent(this.index, str);
    }

    public void asrErrorCallback(ASR$ASRError aSR$ASRError, int i) {
        this.sessionId = i;
        AsrCallbacks asrCallbacks = this.cbs;
        if (asrCallbacks != null) {
            asrCallbacks.onError(aSR$ASRError, this.contextMap.get(Integer.valueOf(i)));
        }
        this.contextMap.remove(Integer.valueOf(i));
    }

    public void asrResultCallback(String str, int i) {
        ASR$ASRResult json;
        if (TextUtils.isEmpty(str) || (json = parseJson(str)) == null) {
            return;
        }
        this.sessionId = i;
        AsrCallbacks asrCallbacks = this.cbs;
        if (asrCallbacks != null) {
            asrCallbacks.onResult(json, this.contextMap.get(Integer.valueOf(i)));
        }
        if (json.getStatus() == 2) {
            this.contextMap.remove(Integer.valueOf(i));
        }
    }

    public void dhw(String str) {
        setDhw(this.index, str);
    }

    public void domain(String str) {
        setAsrDomain(this.index, str);
    }

    public void dwa(String str) {
        setAsrDwa(this.index, str);
    }

    public void finalize() throws Throwable {
        super.finalize();
        AiHelper.getInst().getHandler().postDelayed(new ASR$1(this, this.index), 1000L);
    }

    public void language(String str) {
        setAsrLanguage(this.index, str);
    }

    public void ln(String str) {
        setLn(this.index, str);
    }

    public void ltc(int i) {
        setLtc(this.index, i);
    }

    public void nbest(int i) {
        setAsrNbest(this.index, i);
    }

    public void nunum(boolean z) {
        setAsrNunum(this.index, z);
    }

    public void opt(int i) {
        setOpt(this.index, i);
    }

    public void pd(String str) {
        setAsrPd(this.index, str);
    }

    public void proc(boolean z) {
        setProc(this.index, z);
    }

    public void ptt(boolean z) {
        setAsrPtt(this.index, z);
    }

    public void region(int i) {
        setRegion(this.index, i);
    }

    public void registerCallbacks(AsrCallbacks asrCallbacks) {
        this.cbs = asrCallbacks;
    }

    public void resultTimeout(int i) {
        setAsrResultTimeout(this.index, i);
    }

    public void rlang(String str) {
        setAsrRlang(this.index, str);
    }

    public void setParams(String str, int i) {
        asrSetParamsInt(this.index, str, i);
    }

    public void smth(boolean z) {
        setSmth(this.index, z);
    }

    public void speexSize(int i) {
        setAsrSpeexSize(this.index, i);
    }

    public int start(AudioAttributes audioAttributes, Object obj) {
        if (audioAttributes == null) {
            return start(obj);
        }
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return asrStartWithAudioAttributes(this.index, iIncrementAndGet, audioAttributes.getSampleRate(), audioAttributes.getEncoding(), audioAttributes.getChannels(), audioAttributes.getBitdepth(), audioAttributes.getFrameSize());
    }

    public int stop(boolean z) {
        return asrStop(this.index, z);
    }

    public void svad(int i) {
        setSvad(this.index, i);
    }

    public void targetLanguages(String str) {
        setTargetLanguages(this.index, str);
    }

    public void vadEnable(boolean z) {
        setVadEnable(this.index, z);
    }

    public void vadEos(int i) {
        setAsrVadEos(this.index, i);
    }

    public void vgap(int i) {
        setVgap(this.index, i);
    }

    public void vinfo(boolean z) {
        setAsrVinfo(this.index, z);
    }

    public void wbest(int i) {
        setAsrWbest(this.index, i);
    }

    public int write(byte[] bArr) {
        return asrWrite(this.index, bArr);
    }

    public void setParams(String str, String str2) {
        asrSetParamsStr(this.index, str, str2);
    }

    public void setParams(String str, boolean z) {
        asrSetParamsBool(this.index, str, z);
    }

    public int start(Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return asrStart(this.index, iIncrementAndGet);
    }

    public ASR(String str, String str2, String str3) {
        language(str);
        domain(str2);
        accent(str3);
    }

    public ASR() {
    }
}
