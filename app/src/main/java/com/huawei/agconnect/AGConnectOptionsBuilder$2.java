package com.huawei.agconnect;

import com.huawei.agconnect.core.service.auth.AuthProvider;
import com.huawei.agconnect.core.service.auth.OnTokenListener;
import com.huawei.agconnect.core.service.auth.Token;
import com.huawei.hmf.tasks.Task;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class AGConnectOptionsBuilder$2 implements AuthProvider {
    final /* synthetic */ AGConnectOptionsBuilder this$0;
    final /* synthetic */ CustomAuthProvider val$provider;

    public AGConnectOptionsBuilder$2(AGConnectOptionsBuilder aGConnectOptionsBuilder, CustomAuthProvider customAuthProvider) {
        this.this$0 = aGConnectOptionsBuilder;
        this.val$provider = customAuthProvider;
    }

    @Override // com.huawei.agconnect.core.service.auth.AuthProvider
    public Task<Token> getTokens() {
        return this.val$provider.getTokens(false);
    }

    @Override // com.huawei.agconnect.core.service.auth.AuthProvider
    public String getUid() {
        return this.val$provider.getUid();
    }

    @Override // com.huawei.agconnect.core.service.auth.AuthProvider
    public Task<Token> getTokens(boolean z) {
        return this.val$provider.getTokens(z);
    }

    @Override // com.huawei.agconnect.core.service.auth.AuthProvider
    public void addTokenListener(OnTokenListener onTokenListener) {
    }

    @Override // com.huawei.agconnect.core.service.auth.AuthProvider
    public void removeTokenListener(OnTokenListener onTokenListener) {
    }
}
