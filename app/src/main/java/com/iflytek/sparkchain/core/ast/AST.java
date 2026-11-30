package com.iflytek.sparkchain.core.ast;

import com.iflytek.sparkchain.core.AiHelper;
import com.iflytek.sparkchain.core.asr.RegionType;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AST {
    private static final String TAG = "AST";
    private ASTCallbacks cbs;
    protected int sid;
    private AtomicInteger usrTagId = new AtomicInteger(0);
    private HashMap<Integer, Object> contextMap = new HashMap<>();

    public AST() {
        this.sid = 0;
        this.sid = create();
    }

    public static /* synthetic */ void access$000(AST ast, int i) {
        ast.astDestroy(i);
    }

    private native int astCreate();

    private native int astDeleteReplaceList(int i, String str, int i2);

    private native int astDeleteVoicePrint(int i, List<String> list, int i2);

    private native void astDestroy(int i);

    private native int astQueryHotwords(int i, int i2, int i3);

    private native int astRegionCreate(int i);

    private native int astRegisterVoicePrint(int i, byte[] bArr, String str, int i2);

    private native int astSetHotwords(int i, String str);

    private native int astSetReplaceWords(int i, Map<String, String> map);

    private native int astSetTransLists(int i, Map<String, String> map);

    private native int astStart(int i, String str, String str2, int i2, int i3);

    private native int astStop(int i, boolean z);

    private native int astUpdateHotwords(int i, String str, int i2, int i3);

    private native int astUpdateVoicePrint(int i, byte[] bArr, String str, String str2, int i2);

    private native int astUploadHotwords(int i, String str, int i2);

    private native int astUploadReplaceList(int i, Map<String, String> map, int i2);

    private native int astUploadTransLists(int i, String str, String str2, Map<String, String> map, int i2);

    private native int astWrite(int i, byte[] bArr);

    private native void setASTParamsBool(int i, String str, boolean z);

    private native void setASTParamsInt(int i, String str, int i2);

    private native void setASTParamsStr(int i, String str, String str2);

    public void astErrorCallback(AST$ASTError aST$ASTError, int i) {
        ASTCallbacks aSTCallbacks = this.cbs;
        if (aSTCallbacks != null) {
            aSTCallbacks.onError(aST$ASTError, this.contextMap.get(Integer.valueOf(i)));
        }
        this.contextMap.remove(Integer.valueOf(i));
    }

    public void astResultCallback(AST$ASTResult aST$ASTResult, int i) {
        aST$ASTResult.getResType();
        ASTCallbacks aSTCallbacks = this.cbs;
        if (aSTCallbacks != null) {
            aSTCallbacks.onResult(aST$ASTResult, this.contextMap.get(Integer.valueOf(i)));
        }
        if (aST$ASTResult.getIsEnd() == 1) {
            this.contextMap.remove(Integer.valueOf(i));
        }
    }

    public int create(RegionType regionType) {
        return astRegionCreate(regionType.getValue());
    }

    public int deleteReplaceList(String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astDeleteReplaceList(this.sid, str, iIncrementAndGet);
    }

    public int deleteVoicePrint(List<String> list, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astDeleteVoicePrint(this.sid, list, iIncrementAndGet);
    }

    public void finalize() throws Throwable {
        super.finalize();
        AiHelper.getInst().getHandler().postDelayed(new AST$a(this, this.sid), 1000L);
    }

    public int queryHotwords(int i, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astQueryHotwords(this.sid, i, iIncrementAndGet);
    }

    public void registerCallbacks(ASTCallbacks aSTCallbacks) {
        this.cbs = aSTCallbacks;
    }

    public int registerVoicePrint(byte[] bArr, String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astRegisterVoicePrint(this.sid, bArr, str, iIncrementAndGet);
    }

    public int setHotwords(String str) {
        return astSetHotwords(this.sid, str);
    }

    public void setParams(String str, int i) {
        setASTParamsInt(this.sid, str, i);
    }

    public int setReplaceWords(Map<String, String> map) {
        return astSetReplaceWords(this.sid, map);
    }

    public int setTransLists(Map<String, String> map) {
        return astSetTransLists(this.sid, map);
    }

    public int start(String str, String str2, int i, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astStart(this.sid, str, str2, i, iIncrementAndGet);
    }

    public int stop() {
        return astStop(this.sid, false);
    }

    public int updateHotwords(String str, int i, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astUpdateHotwords(this.sid, str, i, iIncrementAndGet);
    }

    public int updateVoicePrint(byte[] bArr, String str, String str2, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astUpdateVoicePrint(this.sid, bArr, str, str2, iIncrementAndGet);
    }

    public int uploadHotwords(String str, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astUploadHotwords(this.sid, str, iIncrementAndGet);
    }

    public int uploadReplaceList(Map<String, String> map, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astUploadReplaceList(this.sid, map, iIncrementAndGet);
    }

    public int uploadTransLists(String str, String str2, Map<String, String> map, Object obj) {
        int iIncrementAndGet = this.usrTagId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return astUploadTransLists(this.sid, str, str2, map, iIncrementAndGet);
    }

    public int write(byte[] bArr) {
        return astWrite(this.sid, bArr);
    }

    public void setParams(String str, String str2) {
        setASTParamsStr(this.sid, str, str2);
    }

    public void setParams(String str, boolean z) {
        setASTParamsBool(this.sid, str, z);
    }

    public int stop(boolean z) {
        return astStop(this.sid, z);
    }

    public int create() {
        return astCreate();
    }

    public AST(RegionType regionType) {
        this.sid = 0;
        this.sid = create(regionType);
    }
}
