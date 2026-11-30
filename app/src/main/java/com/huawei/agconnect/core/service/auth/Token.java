package com.huawei.agconnect.core.service.auth;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public interface Token {
    long getExpiration();

    long getIssuedAt();

    long getNotBefore();

    String getTokenString();
}
