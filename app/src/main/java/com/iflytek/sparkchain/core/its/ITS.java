package com.iflytek.sparkchain.core.its;

import com.iflytek.sparkchain.core.AiHelper;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class ITS {
    private static final String TAG = "ITS";
    private ITSCallbacks cbs;
    private HashMap<Integer, Object> contextMap;
    private TransType mType;
    protected int sid;
    private AtomicInteger usrTagId;

    public ITS() {
        this.sid = 0;
        this.usrTagId = new AtomicInteger(0);
        this.contextMap = new HashMap<>();
        TransType transType = TransType.ITRANS;
        this.mType = transType;
        this.sid = create(transType);
    }

    public static /* synthetic */ void access$000(ITS its, int i) {
        its.itsDestroy(i);
    }

    private native int itsArun(int i, String str, int i2);

    private native int itsCreate(String str, String str2, int i);

    private native int itsCreateType(int i);

    private native void itsDestroy(int i);

    private native void setITSFromlanguage(int i, String str);

    private native void setITSResId(int i, String str);

    private native void setITSTolanguage(int i, String str);

    public int arun(String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return itsArun(this.sid, str, iIncrementAndGet);
    }

    public int create(TransType transType) {
        return itsCreateType(transType.ordinal());
    }

    public void finalize() throws Throwable {
        super.finalize();
        AiHelper.getInst().getHandler().postDelayed(new ITS$a(this, this.sid), 1000L);
    }

    public void fromlanguage(String str) {
        setITSFromlanguage(this.sid, str);
    }

    public void itsErrorCallback(ITS$ITSError iTS$ITSError, int i) {
        ITSCallbacks iTSCallbacks = this.cbs;
        if (iTSCallbacks != null) {
            iTSCallbacks.onError(iTS$ITSError, this.contextMap.get(Integer.valueOf(i)));
        }
        this.contextMap.remove(Integer.valueOf(i));
    }

    public void itsResultCallback(ITS$ITSResult iTS$ITSResult, int i) {
        ITSCallbacks iTSCallbacks = this.cbs;
        if (iTSCallbacks != null) {
            iTSCallbacks.onResult(iTS$ITSResult, this.contextMap.get(Integer.valueOf(i)));
        }
        if (iTS$ITSResult.getStatus() == 3) {
            this.contextMap.remove(Integer.valueOf(i));
        }
    }

    public void registerCallbacks(ITSCallbacks iTSCallbacks) {
        this.cbs = iTSCallbacks;
    }

    public void resId(String str) {
        setITSResId(this.sid, str);
    }

    public void tolanguage(String str) {
        setITSTolanguage(this.sid, str);
    }

    public int create(String str, String str2, TransType transType) {
        return itsCreate(str, str2, transType.ordinal());
    }

    public ITS(TransType transType) {
        this.sid = 0;
        this.usrTagId = new AtomicInteger(0);
        this.contextMap = new HashMap<>();
        this.mType = TransType.ITRANS;
        this.sid = create(transType);
    }

    public ITS(String str, String str2, TransType transType) {
        this.sid = 0;
        this.usrTagId = new AtomicInteger(0);
        this.contextMap = new HashMap<>();
        this.mType = TransType.ITRANS;
        this.sid = create(str, str2, transType);
    }
}
