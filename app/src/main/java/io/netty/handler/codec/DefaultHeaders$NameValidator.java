package io.netty.handler.codec;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public interface DefaultHeaders$NameValidator<K> {
    public static final DefaultHeaders$NameValidator NOT_NULL = new DefaultHeaders$NameValidator$1();

    void validateName(K k);
}
