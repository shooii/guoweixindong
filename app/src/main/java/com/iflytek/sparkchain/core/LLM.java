package com.iflytek.sparkchain.core;

import android.util.Log;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class LLM {
    private static final String TAG = "SparkChain";
    static AtomicInteger sessionId = new AtomicInteger(0);
    private LLMCallbacks cbs;
    private HashMap<Integer, Object> contextMap;
    private int index;
    private Memory memory;
    private d modelType;
    private String name;
    private LLMConfig params;

    public LLM(d dVar, LLMConfig lLMConfig, Memory memory) {
        this.name = "LLM";
        this.contextMap = new HashMap<>();
        this.params = lLMConfig == null ? LLMConfig.builder() : lLMConfig;
        this.memory = memory;
        this.index = llmCreate(dVar.getValue(), this.params, this.memory);
    }

    public int addSystemPrompt(String str) {
        return llmAddSystemPrompt(str);
    }

    public int arun(String str, LLMTools lLMTools, Object obj) {
        if (str == null) {
            Log.e(TAG, "question is null object");
            return 18501;
        }
        int initCode = SparkChain.getInst().getInitCode();
        if (initCode != 0) {
            Log.e(TAG, "SparkChain not init");
            return initCode;
        }
        String type = lLMTools.getType();
        String description = lLMTools.getDescription();
        int iIncrementAndGet = sessionId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return llmARun(str, type, description, iIncrementAndGet);
    }

    public int arunWithJson(String str, Object obj) {
        if (str == null) {
            Log.e(TAG, "question is null xxx object");
            return 18501;
        }
        int initCode = SparkChain.getInst().getInitCode();
        if (initCode != 0) {
            Log.e(TAG, "SparkChain not init");
            return initCode;
        }
        int iIncrementAndGet = sessionId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return llmARunWithJson(str, iIncrementAndGet);
    }

    public void clearHistory() {
        llmClearHistory();
    }

    public void finalize() throws Throwable {
        super.finalize();
        llmDestroy();
    }

    public String getName() {
        return this.name;
    }

    public LLMConfig getParams() {
        return this.params;
    }

    public native int llmARun(String str, String str2, String str3, int i);

    public native int llmARunImage(String str, byte[] bArr, int i);

    public native int llmARunWithJson(String str, int i);

    public native int llmAddSystemPrompt(String str);

    public native void llmClearHistory();

    public native int llmCreate(int i, LLMConfig lLMConfig, Memory memory);

    public native int llmDestroy();

    public void llmErrorCallback(LLM$LLMErrorImpl lLM$LLMErrorImpl, int i) {
        LLMCallbacks lLMCallbacks = this.cbs;
        if (lLMCallbacks != null) {
            lLMCallbacks.onLLMError(lLM$LLMErrorImpl, this.contextMap.get(Integer.valueOf(i)));
        }
        this.contextMap.remove(Integer.valueOf(i));
    }

    public void llmEventCallback(LLM$LLMEventImpl lLM$LLMEventImpl, int i) {
        LLMCallbacks lLMCallbacks = this.cbs;
        if (lLMCallbacks != null) {
            lLMCallbacks.onLLMEvent(lLM$LLMEventImpl, this.contextMap.get(Integer.valueOf(i)));
        }
    }

    public void llmResultCallback(LLM$LLMResultImpl lLM$LLMResultImpl, int i) {
        LLMCallbacks lLMCallbacks = this.cbs;
        if (lLMCallbacks != null) {
            lLMCallbacks.onLLMResult(lLM$LLMResultImpl, this.contextMap.get(Integer.valueOf(i)));
        }
        if (lLM$LLMResultImpl.getStatus() == 2) {
            this.contextMap.remove(Integer.valueOf(i));
        }
    }

    public native LLM$LLMOutputImpl llmRun(String str, String str2, String str3, int i);

    public native LLM$LLMOutputImpl llmRunImage(String str, byte[] bArr, int i);

    public native LLM$LLMOutputImpl llmRunWithJson(String str, int i);

    public native int llmStop();

    public void registerLLMCallbacks(LLMCallbacks lLMCallbacks) {
        this.cbs = lLMCallbacks;
    }

    public LLMOutput run(String str, LLMTools lLMTools, int i) {
        String str2;
        LLM$LLMOutputImpl lLM$LLMOutputImpl;
        int initCode = SparkChain.getInst().getInitCode();
        if (str == null) {
            str2 = "question is null object";
            Log.e(TAG, "question is null object");
            lLM$LLMOutputImpl = new LLM$LLMOutputImpl(this);
            lLM$LLMOutputImpl.setErrCode(18501);
        } else {
            if (initCode == 0) {
                return llmRun(str, lLMTools.getType(), lLMTools.getDescription(), i);
            }
            str2 = "SparkChain not init";
            Log.e(TAG, "SparkChain not init");
            lLM$LLMOutputImpl = new LLM$LLMOutputImpl(this);
            lLM$LLMOutputImpl.setErrCode(initCode);
        }
        lLM$LLMOutputImpl.setErrMsg(str2);
        return lLM$LLMOutputImpl;
    }

    public LLM$LLMOutputImpl runWithJson(String str, int i) {
        String str2;
        LLM$LLMOutputImpl lLM$LLMOutputImpl;
        int initCode = SparkChain.getInst().getInitCode();
        if (str == null) {
            str2 = "body is null object";
            Log.e(TAG, "body is null object");
            lLM$LLMOutputImpl = new LLM$LLMOutputImpl(this);
            lLM$LLMOutputImpl.setErrCode(18501);
        } else {
            if (initCode == 0) {
                return llmRunWithJson(str, i);
            }
            str2 = "SparkChain not init";
            Log.e(TAG, "SparkChain not init");
            lLM$LLMOutputImpl = new LLM$LLMOutputImpl(this);
            lLM$LLMOutputImpl.setErrCode(initCode);
        }
        lLM$LLMOutputImpl.setErrMsg(str2);
        return lLM$LLMOutputImpl;
    }

    public int stop() {
        return llmStop();
    }

    public LLM(LLMConfig lLMConfig) {
        this(d.TEXT_GENERATION, lLMConfig, null);
    }

    public LLM(LLMConfig lLMConfig, Memory memory) {
        this(d.TEXT_GENERATION, lLMConfig, memory);
    }

    public LLM(Memory memory) {
        this(d.TEXT_GENERATION, LLMConfig.builder(), memory);
    }

    public LLM() {
        this(d.TEXT_GENERATION, LLMConfig.builder(), null);
    }

    public int arunWithJson(String str) {
        return arunWithJson(str, null);
    }

    public LLM$LLMOutputImpl runWithJson(String str) {
        return runWithJson(str, 60);
    }

    public int arun(String str) {
        return arun(str, (Object) null);
    }

    public int arun(String str, Object obj) {
        if (str == null) {
            Log.e(TAG, "question is null object");
            return 18501;
        }
        int initCode = SparkChain.getInst().getInitCode();
        if (initCode != 0) {
            Log.e(TAG, "SparkChain not init");
            return initCode;
        }
        int iIncrementAndGet = sessionId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return llmARun(str, "", "", iIncrementAndGet);
    }

    public int arun(String str, byte[] bArr) {
        return arun(str, bArr, (Object) null);
    }

    public int arun(String str, byte[] bArr, Object obj) {
        if (str == null) {
            Log.e(TAG, "question is null object");
            return 18501;
        }
        int initCode = SparkChain.getInst().getInitCode();
        if (initCode != 0) {
            Log.e(TAG, "SparkChain not init");
            return initCode;
        }
        int iIncrementAndGet = sessionId.incrementAndGet();
        this.contextMap.put(Integer.valueOf(iIncrementAndGet), obj);
        return llmARunImage(str, bArr, iIncrementAndGet);
    }

    public LLMOutput run(String str, int i) {
        String str2;
        LLM$LLMOutputImpl lLM$LLMOutputImpl;
        int initCode = SparkChain.getInst().getInitCode();
        if (str == null) {
            str2 = "question is null object";
            Log.e(TAG, "question is null object");
            lLM$LLMOutputImpl = new LLM$LLMOutputImpl(this);
            lLM$LLMOutputImpl.setErrCode(18501);
        } else {
            if (initCode == 0) {
                return llmRun(str, "", "", i);
            }
            str2 = "SparkChain not init";
            Log.e(TAG, "SparkChain not init");
            lLM$LLMOutputImpl = new LLM$LLMOutputImpl(this);
            lLM$LLMOutputImpl.setErrCode(initCode);
        }
        lLM$LLMOutputImpl.setErrMsg(str2);
        return lLM$LLMOutputImpl;
    }

    public LLMOutput run(String str) {
        return run(str, 60);
    }

    public LLMOutput run(String str, byte[] bArr) {
        return run(str, bArr, 60);
    }

    public LLMOutput run(String str, byte[] bArr, int i) {
        String str2;
        LLM$LLMOutputImpl lLM$LLMOutputImpl;
        int initCode = SparkChain.getInst().getInitCode();
        if (str == null) {
            str2 = "question is null object";
            Log.e(TAG, "question is null object");
            lLM$LLMOutputImpl = new LLM$LLMOutputImpl(this);
            lLM$LLMOutputImpl.setErrCode(18501);
        } else {
            if (initCode == 0) {
                return llmRunImage(str, bArr, i);
            }
            str2 = "SparkChain not init";
            Log.e(TAG, "SparkChain not init");
            lLM$LLMOutputImpl = new LLM$LLMOutputImpl(this);
            lLM$LLMOutputImpl.setErrCode(initCode);
        }
        lLM$LLMOutputImpl.setErrMsg(str2);
        return lLM$LLMOutputImpl;
    }
}
