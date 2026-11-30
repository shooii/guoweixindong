package io.netty.handler.codec;

import io.netty.util.internal.ObjectUtil;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHeaders$NameValidator$1 implements DefaultHeaders$NameValidator {
    @Override // io.netty.handler.codec.DefaultHeaders$NameValidator
    public void validateName(Object obj) {
        ObjectUtil.checkNotNull(obj, "name");
    }
}
