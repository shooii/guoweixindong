package com.iflytek.sparkchain.core.chain.qa;

import com.iflytek.sparkchain.core.Memory;
import com.iflytek.sparkchain.core.chain.base.Chain;
import com.iflytek.sparkchain.core.chain.base.ChainCallbacks;
import defpackage.bj5;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class KnowBot implements Chain<KnowBotCallbacks> {
    private static final String TAG = "SparkChain";
    private ChainCallbacks callback;
    private a chainType = a.REFINE;
    private int index;
    private bj5 prompt;

    public KnowBot(String str) {
        this.index = knowBotCreate(str, null);
    }

    public int arun(String str, Object obj) {
        new Thread(new KnowBot$1(this, str, obj)).start();
        return 0;
    }

    public void finalize() throws Throwable {
        super.finalize();
        knowBotDestroy();
    }

    public native int knowBotArun(String str, Object obj);

    public native int knowBotCreate(String str, Memory memory);

    public native int knowBotDestroy();

    public void knowBotErrorCallback(KnowBot$KnowBotErrorImpl knowBot$KnowBotErrorImpl, Object obj) {
        ChainCallbacks chainCallbacks = this.callback;
        if (chainCallbacks != null) {
            chainCallbacks.onError(knowBot$KnowBotErrorImpl, obj);
        }
    }

    public void knowBotEventCallback(KnowBot$KnowBotEventImpl knowBot$KnowBotEventImpl, Object obj) {
        ChainCallbacks chainCallbacks = this.callback;
        if (chainCallbacks != null) {
            chainCallbacks.onEvent(knowBot$KnowBotEventImpl, obj);
        }
    }

    public void knowBotResultCallback(KnowBot$KnowBotResultImpl knowBot$KnowBotResultImpl, Object obj) {
        ChainCallbacks chainCallbacks = this.callback;
        if (chainCallbacks != null) {
            chainCallbacks.onOutput(knowBot$KnowBotResultImpl, obj);
        }
    }

    @Override // com.iflytek.sparkchain.core.chain.base.Chain
    public /* bridge */ /* synthetic */ void registerCallback(ChainCallbacks chainCallbacks) {
        registerCallback((KnowBotCallbacks) chainCallbacks);
    }

    public void setBotId(String str) {
        setKnowBotString("botId", str);
    }

    public void setChat_id(String str) {
        setKnowBotString("chat_id", str);
    }

    public native void setKnowBotDouble(String str, double d);

    public native void setKnowBotInteger(String str, int i);

    public native void setKnowBotString(String str, String str2);

    public void setMax_tokens(int i) {
        setKnowBotInteger("max_tokens", i);
    }

    public void setPrompt(String str) {
        setKnowBotString("prompt", str);
    }

    public void setScore(double d) {
        setKnowBotDouble("score", d);
    }

    public void setTemperature(double d) {
        setKnowBotDouble("temperature", d);
    }

    public void setTop_k(int i) {
        setKnowBotInteger("top_k", i);
    }

    public void registerCallback(KnowBotCallbacks knowBotCallbacks) {
        this.callback = knowBotCallbacks;
    }

    public KnowBot(String str, Memory memory) {
        this.index = knowBotCreate(str, memory);
    }

    public int arun(String str) {
        return arun(str, null);
    }

    public void prompt(bj5 bj5Var) {
    }
}
