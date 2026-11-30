package com.huawei.agconnect.config.impl;

import android.content.Context;
import com.huawei.agconnect.config.LazyInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public class c$1 extends LazyInputStream {
    final /* synthetic */ InputStream a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c$1(Context context, InputStream inputStream) {
        super(context);
        this.a = inputStream;
    }

    @Override // com.huawei.agconnect.config.LazyInputStream
    public InputStream get(Context context) {
        return this.a;
    }
}
