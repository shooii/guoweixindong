package com.iflytek.sparkchain.core.ist;

import com.iflytek.sparkchain.core.AiHelper;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class IST {
    private static final String TAG = "IST";
    private ISTCallbacks cbs;
    protected int sid;
    private AtomicInteger usrTagId = new AtomicInteger(0);
    private HashMap<Integer, Object> contextMap = new HashMap<>();

    public IST() {
        this.sid = 0;
        this.sid = create();
    }

    public static /* synthetic */ void access$000(IST ist, int i) {
        ist.istDestroy(i);
    }

    private native int istCreate();

    private native int istCreateTask(int i, String str, String str2, String str3, String str4, int i2);

    private native void istDestroy(int i);

    private native int istMpUpload(int i, String str, String str2, int i2, int i3);

    private native int istQueryTask(int i, String str, int i2);

    private native int istStop(int i);

    private native int istUpload(int i, String str, String str2, int i2);

    private native void setISTAccent(int i, String str);

    private native void setISTCallbackUrl(int i, String str);

    private native void setISTColloqproc(int i, boolean z);

    private native void setISTDhw(int i, String str);

    private native void setISTDomain(int i, String str);

    private native void setISTDuration(int i, int i2);

    private native void setISTEnableSubtitle(int i, int i2);

    private native void setISTLanguage(int i, String str);

    private native void setISTLanguageType(int i, int i2);

    private native void setISTOutputType(int i, int i2);

    private native void setISTParamsBool(int i, String str, boolean z);

    private native void setISTParamsInt(int i, String str, int i2);

    private native void setISTParamsStr(int i, String str, String str2);

    private native void setISTPd(int i, String str);

    private native void setISTPostprocON(int i, int i2);

    private native void setISTRequestId(int i, String str);

    private native void setISTSmoothproc(int i, boolean z);

    private native void setISTSpeakerNum(int i, int i2);

    private native void setISTVsppOn(int i, int i2);

    private native void setISTVto(int i, int i2);

    public void accent(String str) {
        setISTAccent(this.sid, str);
    }

    public void callbackUrl(String str) {
        setISTCallbackUrl(this.sid, str);
    }

    public void colloqproc(boolean z) {
        setISTColloqproc(this.sid, z);
    }

    public int create() {
        return istCreate();
    }

    public int createTask(String str, String str2, String str3, String str4, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return istCreateTask(this.sid, str, str2, str3, str4, iIncrementAndGet);
    }

    public void dhw(String str) {
        setISTDhw(this.sid, str);
    }

    public void domain(String str) {
        setISTDomain(this.sid, str);
    }

    public void duration(int i) {
        setISTDuration(this.sid, i);
    }

    public void enableSubtitle(int i) {
        setISTEnableSubtitle(this.sid, i);
    }

    public void finalize() throws Throwable {
        super.finalize();
        AiHelper.getInst().getHandler().postDelayed(new IST$a(this, this.sid), 1000L);
    }

    public void istErrorCallback(IST$ISTError iST$ISTError, int i) {
        ISTCallbacks iSTCallbacks = this.cbs;
        if (iSTCallbacks != null) {
            iSTCallbacks.onError(iST$ISTError, this.contextMap.get(Integer.valueOf(i)));
        }
        this.contextMap.remove(Integer.valueOf(i));
    }

    public void istProcessCallback(String str, int i) {
        ISTCallbacks iSTCallbacks = this.cbs;
        if (iSTCallbacks != null) {
            iSTCallbacks.onProcess(str, this.contextMap.get(Integer.valueOf(i)));
        }
    }

    public void istResultCallback(IST$ISTResult iST$ISTResult, int i) {
        ISTCallbacks iSTCallbacks = this.cbs;
        if (iSTCallbacks != null) {
            iSTCallbacks.onResult(iST$ISTResult, this.contextMap.get(Integer.valueOf(i)));
        }
        if (iST$ISTResult.getKey().equals("initUpload") || iST$ISTResult.getKey().equals("uploadChunk")) {
            return;
        }
        this.contextMap.remove(Integer.valueOf(i));
    }

    public void language(String str) {
        setISTLanguage(this.sid, str);
    }

    public void languageType(int i) {
        setISTLanguageType(this.sid, i);
    }

    public int mpUpload(String str, String str2, int i, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return istMpUpload(this.sid, str, str2, i, iIncrementAndGet);
    }

    public void outputType(int i) {
        setISTOutputType(this.sid, i);
    }

    public void pd(String str) {
        setISTPd(this.sid, str);
    }

    public void postprocON(int i) {
        setISTPostprocON(this.sid, i);
    }

    public int queryTask(String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return istQueryTask(this.sid, str, iIncrementAndGet);
    }

    public void registerCallbacks(ISTCallbacks iSTCallbacks) {
        this.cbs = iSTCallbacks;
    }

    public void requestId(String str) {
        setISTRequestId(this.sid, str);
    }

    public void setParams(String str, int i) {
        setISTParamsInt(this.sid, str, i);
    }

    public void smoothproc(boolean z) {
        setISTSmoothproc(this.sid, z);
    }

    public void speakerNum(int i) {
        setISTSpeakerNum(this.sid, i);
    }

    public int stop() {
        return istStop(this.sid);
    }

    public int upload(String str, String str2, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return istUpload(this.sid, str, str2, iIncrementAndGet);
    }

    public void vsppOn(int i) {
        setISTVsppOn(this.sid, i);
    }

    public void vto(int i) {
        setISTVto(this.sid, i);
    }

    public void setParams(String str, String str2) {
        setISTParamsStr(this.sid, str, str2);
    }

    public void setParams(String str, boolean z) {
        setISTParamsBool(this.sid, str, z);
    }
}
