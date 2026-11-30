package com.huawei.agconnect.core.a;

import com.huawei.agconnect.CustomAuthProvider;
import com.huawei.agconnect.core.service.auth.AuthProvider;
import com.huawei.agconnect.core.service.auth.OnTokenListener;
import com.huawei.agconnect.core.service.auth.Token;
import com.huawei.hmf.tasks.Task;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class b$4 implements AuthProvider {
    final /* synthetic */ CustomAuthProvider a;
    final /* synthetic */ b b;

    public b$4(b bVar, CustomAuthProvider customAuthProvider) {
        this.b = bVar;
        this.a = customAuthProvider;
    }

    @Override // com.huawei.agconnect.core.service.auth.AuthProvider
    public Task<Token> getTokens() {
        return this.a.getTokens(false);
    }

    @Override // com.huawei.agconnect.core.service.auth.AuthProvider
    public String getUid() {
        return "";
    }

    @Override // com.huawei.agconnect.core.service.auth.AuthProvider
    public Task<Token> getTokens(boolean z) {
        return this.a.getTokens(z);
    }

    @Override // com.huawei.agconnect.core.service.auth.AuthProvider
    public void addTokenListener(OnTokenListener onTokenListener) {
    }

    @Override // com.huawei.agconnect.core.service.auth.AuthProvider
    public void removeTokenListener(OnTokenListener onTokenListener) {
    }
}
