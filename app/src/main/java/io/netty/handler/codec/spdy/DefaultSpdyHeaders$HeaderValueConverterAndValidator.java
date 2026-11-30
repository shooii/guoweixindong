package io.netty.handler.codec.spdy;

import io.netty.handler.codec.CharSequenceValueConverter;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class DefaultSpdyHeaders$HeaderValueConverterAndValidator extends CharSequenceValueConverter {
    public static final DefaultSpdyHeaders$HeaderValueConverterAndValidator INSTANCE = new DefaultSpdyHeaders$HeaderValueConverterAndValidator();

    private DefaultSpdyHeaders$HeaderValueConverterAndValidator() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.handler.codec.CharSequenceValueConverter, io.netty.handler.codec.ValueConverter
    public CharSequence convertObject(Object obj) {
        CharSequence charSequenceConvertObject = super.convertObject(obj);
        SpdyCodecUtil.validateHeaderValue(charSequenceConvertObject);
        return charSequenceConvertObject;
    }

    @Override // io.netty.handler.codec.CharSequenceValueConverter, io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ CharSequence convertObject(Object obj) {
        return convertObject(obj);
    }
}
