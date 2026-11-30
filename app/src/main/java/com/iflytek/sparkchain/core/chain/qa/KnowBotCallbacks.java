package com.iflytek.sparkchain.core.chain.qa;

import com.iflytek.sparkchain.core.chain.base.ChainCallbacks;
import com.iflytek.sparkchain.core.chain.base.ChainError;
import com.iflytek.sparkchain.core.chain.base.ChainEvent;
import com.iflytek.sparkchain.core.chain.base.ChainResult;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface KnowBotCallbacks extends ChainCallbacks<KnowBotResult, KnowBotEvent, KnowBotError> {
    @Override // com.iflytek.sparkchain.core.chain.base.ChainCallbacks
    /* bridge */ /* synthetic */ default void onError(ChainError chainError, Object obj) {
        onError((KnowBotError) chainError, obj);
    }

    void onError(KnowBotError knowBotError, Object obj);

    @Override // com.iflytek.sparkchain.core.chain.base.ChainCallbacks
    /* bridge */ /* synthetic */ default void onEvent(ChainEvent chainEvent, Object obj) {
        onEvent((KnowBotEvent) chainEvent, obj);
    }

    void onEvent(KnowBotEvent knowBotEvent, Object obj);

    @Override // com.iflytek.sparkchain.core.chain.base.ChainCallbacks
    /* bridge */ /* synthetic */ default void onOutput(ChainResult chainResult, Object obj) {
        onOutput((KnowBotResult) chainResult, obj);
    }

    void onOutput(KnowBotResult knowBotResult, Object obj);
}
