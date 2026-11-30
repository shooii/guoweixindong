package com.google.gson.internal.bind;

import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.reflect.TypeToken;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URL;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
public final class TypeAdapters {
    public static final TypeAdapter<AtomicBoolean> ATOMIC_BOOLEAN;
    public static final TypeAdapterFactory ATOMIC_BOOLEAN_FACTORY;
    public static final TypeAdapter<AtomicInteger> ATOMIC_INTEGER;
    public static final TypeAdapter<AtomicIntegerArray> ATOMIC_INTEGER_ARRAY;
    public static final TypeAdapterFactory ATOMIC_INTEGER_ARRAY_FACTORY;
    public static final TypeAdapterFactory ATOMIC_INTEGER_FACTORY;
    public static final TypeAdapter<BigDecimal> BIG_DECIMAL;
    public static final TypeAdapter<BigInteger> BIG_INTEGER;
    public static final TypeAdapter<BitSet> BIT_SET;
    public static final TypeAdapterFactory BIT_SET_FACTORY;
    public static final TypeAdapter<Boolean> BOOLEAN;
    public static final TypeAdapter<Boolean> BOOLEAN_AS_STRING;
    public static final TypeAdapterFactory BOOLEAN_FACTORY;
    public static final TypeAdapter<Number> BYTE;
    public static final TypeAdapterFactory BYTE_FACTORY;
    public static final TypeAdapter<Calendar> CALENDAR;
    public static final TypeAdapterFactory CALENDAR_FACTORY;
    public static final TypeAdapter<Character> CHARACTER;
    public static final TypeAdapterFactory CHARACTER_FACTORY;
    public static final TypeAdapter<Class> CLASS;
    public static final TypeAdapterFactory CLASS_FACTORY;
    public static final TypeAdapter<Currency> CURRENCY;
    public static final TypeAdapterFactory CURRENCY_FACTORY;
    public static final TypeAdapter<Number> DOUBLE;
    public static final TypeAdapterFactory ENUM_FACTORY;
    public static final TypeAdapter<Number> FLOAT;
    public static final TypeAdapter<InetAddress> INET_ADDRESS;
    public static final TypeAdapterFactory INET_ADDRESS_FACTORY;
    public static final TypeAdapter<Number> INTEGER;
    public static final TypeAdapterFactory INTEGER_FACTORY;
    public static final TypeAdapter<JsonElement> JSON_ELEMENT;
    public static final TypeAdapterFactory JSON_ELEMENT_FACTORY;
    public static final TypeAdapter<LazilyParsedNumber> LAZILY_PARSED_NUMBER;
    public static final TypeAdapter<Locale> LOCALE;
    public static final TypeAdapterFactory LOCALE_FACTORY;
    public static final TypeAdapter<Number> LONG;
    public static final TypeAdapter<Number> SHORT;
    public static final TypeAdapterFactory SHORT_FACTORY;
    public static final TypeAdapter<String> STRING;
    public static final TypeAdapter<StringBuffer> STRING_BUFFER;
    public static final TypeAdapterFactory STRING_BUFFER_FACTORY;
    public static final TypeAdapter<StringBuilder> STRING_BUILDER;
    public static final TypeAdapterFactory STRING_BUILDER_FACTORY;
    public static final TypeAdapterFactory STRING_FACTORY;
    public static final TypeAdapter<URI> URI;
    public static final TypeAdapterFactory URI_FACTORY;
    public static final TypeAdapter<URL> URL;
    public static final TypeAdapterFactory URL_FACTORY;
    public static final TypeAdapter<UUID> UUID;
    public static final TypeAdapterFactory UUID_FACTORY;

    static {
        TypeAdapter<Class> typeAdapterNullSafe = new TypeAdapters$1().nullSafe();
        CLASS = typeAdapterNullSafe;
        CLASS_FACTORY = newFactory(Class.class, typeAdapterNullSafe);
        TypeAdapter<BitSet> typeAdapterNullSafe2 = new TypeAdapters$2().nullSafe();
        BIT_SET = typeAdapterNullSafe2;
        BIT_SET_FACTORY = newFactory(BitSet.class, typeAdapterNullSafe2);
        TypeAdapters$3 typeAdapters$3 = new TypeAdapters$3();
        BOOLEAN = typeAdapters$3;
        BOOLEAN_AS_STRING = new TypeAdapters$4();
        BOOLEAN_FACTORY = newFactory(Boolean.TYPE, Boolean.class, typeAdapters$3);
        TypeAdapters$5 typeAdapters$5 = new TypeAdapters$5();
        BYTE = typeAdapters$5;
        BYTE_FACTORY = newFactory(Byte.TYPE, Byte.class, typeAdapters$5);
        TypeAdapters$6 typeAdapters$6 = new TypeAdapters$6();
        SHORT = typeAdapters$6;
        SHORT_FACTORY = newFactory(Short.TYPE, Short.class, typeAdapters$6);
        TypeAdapters$7 typeAdapters$7 = new TypeAdapters$7();
        INTEGER = typeAdapters$7;
        INTEGER_FACTORY = newFactory(Integer.TYPE, Integer.class, typeAdapters$7);
        TypeAdapter<AtomicInteger> typeAdapterNullSafe3 = new TypeAdapters$8().nullSafe();
        ATOMIC_INTEGER = typeAdapterNullSafe3;
        ATOMIC_INTEGER_FACTORY = newFactory(AtomicInteger.class, typeAdapterNullSafe3);
        TypeAdapter<AtomicBoolean> typeAdapterNullSafe4 = new TypeAdapters$9().nullSafe();
        ATOMIC_BOOLEAN = typeAdapterNullSafe4;
        ATOMIC_BOOLEAN_FACTORY = newFactory(AtomicBoolean.class, typeAdapterNullSafe4);
        TypeAdapter<AtomicIntegerArray> typeAdapterNullSafe5 = new TypeAdapters$10().nullSafe();
        ATOMIC_INTEGER_ARRAY = typeAdapterNullSafe5;
        ATOMIC_INTEGER_ARRAY_FACTORY = newFactory(AtomicIntegerArray.class, typeAdapterNullSafe5);
        LONG = new TypeAdapters$11();
        FLOAT = new TypeAdapters$12();
        DOUBLE = new TypeAdapters$13();
        TypeAdapters$14 typeAdapters$14 = new TypeAdapters$14();
        CHARACTER = typeAdapters$14;
        CHARACTER_FACTORY = newFactory(Character.TYPE, Character.class, typeAdapters$14);
        TypeAdapters$15 typeAdapters$15 = new TypeAdapters$15();
        STRING = typeAdapters$15;
        BIG_DECIMAL = new TypeAdapters$16();
        BIG_INTEGER = new TypeAdapters$17();
        LAZILY_PARSED_NUMBER = new TypeAdapters$18();
        STRING_FACTORY = newFactory(String.class, typeAdapters$15);
        TypeAdapters$19 typeAdapters$19 = new TypeAdapters$19();
        STRING_BUILDER = typeAdapters$19;
        STRING_BUILDER_FACTORY = newFactory(StringBuilder.class, typeAdapters$19);
        TypeAdapters$20 typeAdapters$20 = new TypeAdapters$20();
        STRING_BUFFER = typeAdapters$20;
        STRING_BUFFER_FACTORY = newFactory(StringBuffer.class, typeAdapters$20);
        TypeAdapters$21 typeAdapters$21 = new TypeAdapters$21();
        URL = typeAdapters$21;
        URL_FACTORY = newFactory(URL.class, typeAdapters$21);
        TypeAdapters$22 typeAdapters$22 = new TypeAdapters$22();
        URI = typeAdapters$22;
        URI_FACTORY = newFactory(URI.class, typeAdapters$22);
        TypeAdapters$23 typeAdapters$23 = new TypeAdapters$23();
        INET_ADDRESS = typeAdapters$23;
        INET_ADDRESS_FACTORY = newTypeHierarchyFactory(InetAddress.class, typeAdapters$23);
        TypeAdapters$24 typeAdapters$24 = new TypeAdapters$24();
        UUID = typeAdapters$24;
        UUID_FACTORY = newFactory(UUID.class, typeAdapters$24);
        TypeAdapter<Currency> typeAdapterNullSafe6 = new TypeAdapters$25().nullSafe();
        CURRENCY = typeAdapterNullSafe6;
        CURRENCY_FACTORY = newFactory(Currency.class, typeAdapterNullSafe6);
        TypeAdapters$26 typeAdapters$26 = new TypeAdapters$26();
        CALENDAR = typeAdapters$26;
        CALENDAR_FACTORY = newFactoryForMultipleTypes(Calendar.class, GregorianCalendar.class, typeAdapters$26);
        TypeAdapters$27 typeAdapters$27 = new TypeAdapters$27();
        LOCALE = typeAdapters$27;
        LOCALE_FACTORY = newFactory(Locale.class, typeAdapters$27);
        JsonElementTypeAdapter jsonElementTypeAdapter = JsonElementTypeAdapter.ADAPTER;
        JSON_ELEMENT = jsonElementTypeAdapter;
        JSON_ELEMENT_FACTORY = newTypeHierarchyFactory(JsonElement.class, jsonElementTypeAdapter);
        ENUM_FACTORY = EnumTypeAdapter.FACTORY;
    }

    private TypeAdapters() {
        throw new UnsupportedOperationException();
    }

    public static <TT> TypeAdapterFactory newFactory(TypeToken<TT> typeToken, TypeAdapter<TT> typeAdapter) {
        return new TypeAdapters$28(typeToken, typeAdapter);
    }

    public static <TT> TypeAdapterFactory newFactoryForMultipleTypes(Class<TT> cls, Class<? extends TT> cls2, TypeAdapter<? super TT> typeAdapter) {
        return new TypeAdapters$31(cls, cls2, typeAdapter);
    }

    public static <T1> TypeAdapterFactory newTypeHierarchyFactory(Class<T1> cls, TypeAdapter<T1> typeAdapter) {
        return new TypeAdapters$32(cls, typeAdapter);
    }

    public static <TT> TypeAdapterFactory newFactory(Class<TT> cls, TypeAdapter<TT> typeAdapter) {
        return new TypeAdapters$29(cls, typeAdapter);
    }

    public static <TT> TypeAdapterFactory newFactory(Class<TT> cls, Class<TT> cls2, TypeAdapter<? super TT> typeAdapter) {
        return new TypeAdapters$30(cls, cls2, typeAdapter);
    }
}
