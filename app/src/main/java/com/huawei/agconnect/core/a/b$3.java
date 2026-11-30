package com.huawei.agconnect.core.a;

import com.huawei.agconnect.CustomCredentialsProvider;
import com.huawei.agconnect.core.service.auth.CredentialsProvider;
import com.huawei.agconnect.core.service.auth.Token;
import com.huawei.hmf.tasks.Task;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$3 implements CredentialsProvider {
    final /* synthetic */ CustomCredentialsProvider a;
    final /* synthetic */ b b;

    public b$3(b bVar, CustomCredentialsProvider customCredentialsProvider) {
        this.b = bVar;
        this.a = customCredentialsProvider;
    }

    @Override // com.huawei.agconnect.core.service.auth.CredentialsProvider
    public Task<Token> getTokens() {
        return this.a.getTokens(false);
    }

    @Override // com.huawei.agconnect.core.service.auth.CredentialsProvider
    public Task<Token> getTokens(boolean z) {
        return this.a.getTokens(z);
    }
}
