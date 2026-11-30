package io.netty.handler.codec;

import io.netty.util.AsciiString;
import io.netty.util.internal.PlatformDependent;
import java.text.ParseException;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class CharSequenceValueConverter implements ValueConverter<CharSequence> {
    public static final CharSequenceValueConverter INSTANCE = new CharSequenceValueConverter();
    private static final AsciiString TRUE_ASCII = new AsciiString("true");

    @Override // io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ CharSequence convertBoolean(boolean z) {
        return convertBoolean(z);
    }

    @Override // io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ CharSequence convertByte(byte b) {
        return convertByte(b);
    }

    @Override // io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ CharSequence convertChar(char c) {
        return convertChar(c);
    }

    @Override // io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ CharSequence convertDouble(double d) {
        return convertDouble(d);
    }

    @Override // io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ CharSequence convertFloat(float f) {
        return convertFloat(f);
    }

    @Override // io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ CharSequence convertInt(int i) {
        return convertInt(i);
    }

    @Override // io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ CharSequence convertLong(long j) {
        return convertLong(j);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.handler.codec.ValueConverter
    public CharSequence convertObject(Object obj) {
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    @Override // io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ CharSequence convertShort(short s) {
        return convertShort(s);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.handler.codec.ValueConverter
    public CharSequence convertTimeMillis(long j) {
        return DateFormatter.format(new Date(j));
    }

    @Override // io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ boolean convertToBoolean(CharSequence charSequence) {
        return convertToBoolean2(charSequence);
    }

    /* JADX INFO: renamed from: convertToByte, reason: avoid collision after fix types in other method */
    public byte convertToByte2(CharSequence charSequence) {
        return ((charSequence instanceof AsciiString) && charSequence.length() == 1) ? ((AsciiString) charSequence).byteAt(0) : Byte.parseByte(charSequence.toString());
    }

    @Override // io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ char convertToChar(CharSequence charSequence) {
        return convertToChar2(charSequence);
    }

    /* JADX INFO: renamed from: convertToDouble, reason: avoid collision after fix types in other method */
    public double convertToDouble2(CharSequence charSequence) {
        return charSequence instanceof AsciiString ? ((AsciiString) charSequence).parseDouble() : Double.parseDouble(charSequence.toString());
    }

    /* JADX INFO: renamed from: convertToFloat, reason: avoid collision after fix types in other method */
    public float convertToFloat2(CharSequence charSequence) {
        return charSequence instanceof AsciiString ? ((AsciiString) charSequence).parseFloat() : Float.parseFloat(charSequence.toString());
    }

    /* JADX INFO: renamed from: convertToInt, reason: avoid collision after fix types in other method */
    public int convertToInt2(CharSequence charSequence) {
        return charSequence instanceof AsciiString ? ((AsciiString) charSequence).parseInt() : Integer.parseInt(charSequence.toString());
    }

    /* JADX INFO: renamed from: convertToLong, reason: avoid collision after fix types in other method */
    public long convertToLong2(CharSequence charSequence) {
        return charSequence instanceof AsciiString ? ((AsciiString) charSequence).parseLong() : Long.parseLong(charSequence.toString());
    }

    /* JADX INFO: renamed from: convertToShort, reason: avoid collision after fix types in other method */
    public short convertToShort2(CharSequence charSequence) {
        return charSequence instanceof AsciiString ? ((AsciiString) charSequence).parseShort() : Short.parseShort(charSequence.toString());
    }

    /* JADX INFO: renamed from: convertToTimeMillis, reason: avoid collision after fix types in other method */
    public long convertToTimeMillis2(CharSequence charSequence) {
        Date httpDate = DateFormatter.parseHttpDate(charSequence);
        if (httpDate != null) {
            return httpDate.getTime();
        }
        PlatformDependent.throwException(new ParseException("header can't be parsed into a Date: " + ((Object) charSequence), 0));
        return 0L;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.handler.codec.ValueConverter
    public CharSequence convertBoolean(boolean z) {
        return String.valueOf(z);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.handler.codec.ValueConverter
    public CharSequence convertByte(byte b) {
        return String.valueOf((int) b);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.handler.codec.ValueConverter
    public CharSequence convertChar(char c) {
        return String.valueOf(c);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.handler.codec.ValueConverter
    public CharSequence convertDouble(double d) {
        return String.valueOf(d);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.handler.codec.ValueConverter
    public CharSequence convertFloat(float f) {
        return String.valueOf(f);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.handler.codec.ValueConverter
    public CharSequence convertInt(int i) {
        return String.valueOf(i);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.handler.codec.ValueConverter
    public CharSequence convertLong(long j) {
        return String.valueOf(j);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // io.netty.handler.codec.ValueConverter
    public CharSequence convertShort(short s) {
        return String.valueOf((int) s);
    }

    /* JADX INFO: renamed from: convertToBoolean, reason: avoid collision after fix types in other method */
    public boolean convertToBoolean2(CharSequence charSequence) {
        return AsciiString.contentEqualsIgnoreCase(charSequence, TRUE_ASCII);
    }

    /* JADX INFO: renamed from: convertToChar, reason: avoid collision after fix types in other method */
    public char convertToChar2(CharSequence charSequence) {
        return charSequence.charAt(0);
    }

    @Override // io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ CharSequence convertTimeMillis(long j) {
        return convertTimeMillis(j);
    }

    @Override // io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ CharSequence convertObject(Object obj) {
        return convertObject(obj);
    }

    @Override // io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ double convertToDouble(CharSequence charSequence) {
        return convertToDouble2(charSequence);
    }

    @Override // io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ float convertToFloat(CharSequence charSequence) {
        return convertToFloat2(charSequence);
    }

    @Override // io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ int convertToInt(CharSequence charSequence) {
        return convertToInt2(charSequence);
    }

    @Override // io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ long convertToLong(CharSequence charSequence) {
        return convertToLong2(charSequence);
    }

    @Override // io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ short convertToShort(CharSequence charSequence) {
        return convertToShort2(charSequence);
    }

    @Override // io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ byte convertToByte(CharSequence charSequence) {
        return convertToByte2(charSequence);
    }

    @Override // io.netty.handler.codec.ValueConverter
    public /* bridge */ /* synthetic */ long convertToTimeMillis(CharSequence charSequence) {
        return convertToTimeMillis2(charSequence);
    }
}
