package io.netty.handler.codec.http;

import io.netty.handler.codec.CharSequenceValueConverter;
import io.netty.handler.codec.DateFormatter;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttpHeaders$HeaderValueConverter extends CharSequenceValueConverter {
    static final DefaultHttpHeaders$HeaderValueConverter INSTANCE = new DefaultHttpHeaders$HeaderValueConverter();

    private DefaultHttpHeaders$HeaderValueConverter() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.handler.codec.CharSequenceValueConverter, io.netty.handler.codec.ValueConverter
    public CharSequence convertObject(Object obj) {
        if (obj instanceof CharSequence) {
            return (CharSequence) obj;
        }
        if (obj instanceof Date) {
            return DateFormatter.format((Date) obj);
        }
        return obj instanceof Calendar ? DateFormatter.format(((Calendar) obj).getTime()) : obj.toString();
    }

    @Override // io.netty.handler.codec.CharSequenceValueConverter, io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ CharSequence convertObject(Object obj) {
        return convertObject(obj);
    }
}
