package com.huawei.agconnect;

import com.huawei.agconnect.core.service.auth.CredentialsProvider;
import com.huawei.agconnect.core.service.auth.Token;
import com.huawei.hmf.tasks.Task;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AGConnectOptionsBuilder$1 implements CredentialsProvider {
    final /* synthetic */ AGConnectOptionsBuilder this$0;
    final /* synthetic */ CustomCredentialsProvider val$provider;

    public AGConnectOptionsBuilder$1(AGConnectOptionsBuilder aGConnectOptionsBuilder, CustomCredentialsProvider customCredentialsProvider) {
        this.this$0 = aGConnectOptionsBuilder;
        this.val$provider = customCredentialsProvider;
    }

    @Override // com.huawei.agconnect.core.service.auth.CredentialsProvider
    public Task<Token> getTokens() {
        return this.val$provider.getTokens(false);
    }

    @Override // com.huawei.agconnect.core.service.auth.CredentialsProvider
    public Task<Token> getTokens(boolean z) {
        return this.val$provider.getTokens(z);
    }
}
