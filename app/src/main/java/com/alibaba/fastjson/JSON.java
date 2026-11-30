package com.alibaba.fastjson;

import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.deserializer.ParseProcess;
import com.alibaba.fastjson.serializer.AfterFilter;
import com.alibaba.fastjson.serializer.BeforeFilter;
import com.alibaba.fastjson.serializer.ContextValueFilter;
import com.alibaba.fastjson.serializer.LabelFilter;
import com.alibaba.fastjson.serializer.NameFilter;
import com.alibaba.fastjson.serializer.SerializeConfig;
import com.alibaba.fastjson.serializer.SerializeFilter;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alibaba.fastjson.util.IOUtils;
import com.alibaba.fastjson.util.TypeUtils;
import defpackage.ae2;
import defpackage.ce2;
import defpackage.cz3;
import defpackage.ez3;
import defpackage.hd3;
import defpackage.ig2;
import defpackage.ig2$a;
import defpackage.ig2$b;
import defpackage.kp3;
import defpackage.m85;
import defpackage.md2;
import defpackage.ml;
import defpackage.pd2;
import defpackage.qd2;
import defpackage.rd2;
import defpackage.sd2;
import defpackage.td2;
import defpackage.tl;
import defpackage.xf2;
import defpackage.xf2$c;
import defpackage.xf2$d;
import defpackage.yh3;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Writer;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes.dex */
public abstract class JSON implements JSONAware {
    public static final String VERSION = "2.0.37";
    private static TimeZone DEFAULT_TIME_ZONE = TimeZone.getDefault();
    static final JSON$Cache CACHE = new JSON$Cache();
    static final AtomicReferenceFieldUpdater<JSON$Cache, char[]> CHARS_UPDATER = AtomicReferenceFieldUpdater.newUpdater(JSON$Cache.class, char[].class, "chars");
    public static TimeZone defaultTimeZone = DEFAULT_TIME_ZONE;
    public static Locale defaultLocale = Locale.getDefault();
    public static String DEFAULT_TYPE_KEY = "@type";
    public static String DEFFAULT_DATE_FORMAT = "yyyy-MM-dd HH:mm:ss";
    public static int DEFAULT_PARSER_FEATURE = ((((((Feature.AutoCloseSource.getMask() | Feature.InternFieldNames.getMask()) | Feature.UseBigDecimal.getMask()) | Feature.AllowUnQuotedFieldNames.getMask()) | Feature.AllowSingleQuotes.getMask()) | Feature.AllowArbitraryCommas.getMask()) | Feature.SortFeidFastMatch.getMask()) | Feature.IgnoreNotMatch.getMask();
    public static int DEFAULT_GENERATE_FEATURE = ((SerializerFeature.QuoteFieldNames.getMask() | SerializerFeature.SkipTransientField.getMask()) | SerializerFeature.WriteEnumUsingName.getMask()) | SerializerFeature.SortField.getMask();
    static final Supplier<List> arraySupplier = new qd2();
    static final Supplier<Map> defaultSupplier = new rd2();
    static final Supplier<Map> orderedSupplier = new sd2();

    static {
        boolean z = md2.p;
        hd3 hd3VarI = ce2.i();
        if (!z) {
            hd3VarI.x(ml.f);
        }
        hd3VarI.x(new Fastjson1xReaderModule(hd3VarI));
        yh3 yh3Var = SerializeConfig.DEFAULT_PROVIDER;
        if (!z) {
            yh3Var.r(tl.a);
        }
        yh3Var.r(new Fastjson1xWriterModule(yh3Var));
    }

    public static /* synthetic */ Map a() {
        return new JSONObject(true);
    }

    public static void addMixInAnnotations(Type type, Type type2) {
        if (type == null || type2 == null) {
            return;
        }
        Class cls = (Class) type;
        Class cls2 = (Class) type2;
        ce2.i().v(cls, cls2);
        SerializeConfig.DEFAULT_PROVIDER.p(cls, cls2);
    }

    public static void clearMixInAnnotations() {
        ce2.i().f();
        ce2.j().b();
    }

    public static void configFilter(ig2$a ig2_a, SerializeFilter serializeFilter) {
        if (serializeFilter instanceof NameFilter) {
            ig2_a.E((NameFilter) serializeFilter);
        }
        if (serializeFilter instanceof m85) {
            ig2_a.H((m85) serializeFilter);
        }
        if (serializeFilter instanceof ez3) {
            ig2_a.G((ez3) serializeFilter);
        }
        if (serializeFilter instanceof cz3) {
            ig2_a.F((cz3) serializeFilter);
        }
        if (serializeFilter instanceof BeforeFilter) {
            ig2_a.A((BeforeFilter) serializeFilter);
        }
        if (serializeFilter instanceof AfterFilter) {
            ig2_a.z((AfterFilter) serializeFilter);
        }
        if (serializeFilter instanceof LabelFilter) {
            ig2_a.D((LabelFilter) serializeFilter);
        }
        if (serializeFilter instanceof ContextValueFilter) {
            ig2_a.B((ContextValueFilter) serializeFilter);
        }
    }

    public static xf2$c createReadContext(hd3 hd3Var, int i, Feature... featureArr) {
        for (Feature feature : featureArr) {
            i |= feature.mask;
        }
        xf2$c xf2_c = new xf2$c(hd3Var);
        if ((Feature.UseBigDecimal.mask & i) == 0) {
            xf2_c.c(xf2$d.UseBigDecimalForDoubles);
        }
        if ((Feature.SupportArrayToBean.mask & i) != 0) {
            xf2_c.c(xf2$d.SupportArrayToBean);
        }
        if ((Feature.ErrorOnEnumNotMatch.mask & i) != 0) {
            xf2_c.c(xf2$d.ErrorOnEnumNotMatch);
        }
        if ((Feature.SupportNonPublicField.mask & i) != 0) {
            xf2_c.c(xf2$d.FieldBased);
        }
        if ((Feature.SupportClassForName.mask & i) != 0) {
            xf2_c.c(xf2$d.SupportClassForName);
        }
        if ((Feature.TrimStringFieldValue.mask & i) != 0) {
            xf2_c.c(xf2$d.TrimString);
        }
        if ((Feature.ErrorOnNotSupportAutoType.mask & i) != 0) {
            xf2_c.c(xf2$d.ErrorOnNotSupportAutoType);
        }
        if ((Feature.AllowUnQuotedFieldNames.mask & i) != 0) {
            xf2_c.c(xf2$d.AllowUnQuotedFieldNames);
        }
        if ((Feature.UseNativeJavaObject.mask & i) != 0) {
            xf2_c.c(xf2$d.UseNativeObject);
        } else {
            xf2_c.t(arraySupplier);
            xf2_c.w((Feature.OrderedField.mask & i) != 0 ? orderedSupplier : defaultSupplier);
        }
        if ((Feature.NonStringKeyAsString.mask & i) != 0) {
            xf2_c.c(xf2$d.NonStringKeyAsString);
        }
        if ((Feature.DisableFieldSmartMatch.mask & i) == 0) {
            xf2_c.c(xf2$d.SupportSmartMatch);
        }
        if ((Feature.SupportAutoType.mask & i) != 0) {
            xf2_c.c(xf2$d.SupportAutoType);
        }
        String str = DEFFAULT_DATE_FORMAT;
        if (!"yyyy-MM-dd HH:mm:ss".equals(str)) {
            xf2_c.u(str);
        }
        xf2_c.c(xf2$d.Base64StringAsByteArray);
        return xf2_c;
    }

    public static ig2$a createWriteContext(SerializeConfig serializeConfig, int i, SerializerFeature... serializerFeatureArr) {
        for (SerializerFeature serializerFeature : serializerFeatureArr) {
            i |= serializerFeature.mask;
        }
        yh3 provider = serializeConfig.getProvider();
        provider.s(TypeUtils.compatibleWithFieldName);
        ig2$a ig2_a = new ig2$a(provider);
        if (serializeConfig.fieldBased) {
            ig2_a.b(ig2$b.FieldBased);
        }
        PropertyNamingStrategy propertyNamingStrategy = serializeConfig.propertyNamingStrategy;
        if (propertyNamingStrategy != null && propertyNamingStrategy != PropertyNamingStrategy.NeverUseThisValueExceptDefaultValue && propertyNamingStrategy != PropertyNamingStrategy.CamelCase1x) {
            configFilter(ig2_a, NameFilter.of(propertyNamingStrategy));
        }
        if ((SerializerFeature.DisableCircularReferenceDetect.mask & i) == 0) {
            ig2_a.b(ig2$b.ReferenceDetection);
        }
        if ((SerializerFeature.UseISO8601DateFormat.mask & i) != 0) {
            ig2_a.C("iso8601");
        } else {
            ig2_a.C("millis");
        }
        if ((SerializerFeature.WriteMapNullValue.mask & i) != 0) {
            ig2_a.b(ig2$b.WriteMapNullValue);
        }
        if ((SerializerFeature.WriteNullListAsEmpty.mask & i) != 0) {
            ig2_a.b(ig2$b.WriteNullListAsEmpty);
        }
        if ((SerializerFeature.WriteNullStringAsEmpty.mask & i) != 0) {
            ig2_a.b(ig2$b.WriteNullStringAsEmpty);
        }
        if ((SerializerFeature.WriteNullNumberAsZero.mask & i) != 0) {
            ig2_a.b(ig2$b.WriteNullNumberAsZero);
        }
        if ((SerializerFeature.WriteNullBooleanAsFalse.mask & i) != 0) {
            ig2_a.b(ig2$b.WriteNullBooleanAsFalse);
        }
        if ((SerializerFeature.BrowserCompatible.mask & i) != 0) {
            ig2_a.b(ig2$b.BrowserCompatible);
        }
        if ((SerializerFeature.BrowserSecure.mask & i) != 0) {
            ig2_a.b(ig2$b.BrowserSecure);
        }
        if ((SerializerFeature.WriteClassName.mask & i) != 0) {
            ig2_a.b(ig2$b.WriteClassName);
        }
        if ((SerializerFeature.WriteNonStringValueAsString.mask & i) != 0) {
            ig2_a.b(ig2$b.WriteNonStringValueAsString);
        }
        if ((SerializerFeature.WriteEnumUsingToString.mask & i) != 0) {
            ig2_a.b(ig2$b.WriteEnumUsingToString);
        }
        if ((SerializerFeature.WriteEnumUsingName.mask & i) != 0) {
            ig2_a.b(ig2$b.WriteEnumsUsingName);
        }
        if ((SerializerFeature.NotWriteRootClassName.mask & i) != 0) {
            ig2_a.b(ig2$b.NotWriteRootClassName);
        }
        if ((SerializerFeature.IgnoreErrorGetter.mask & i) != 0) {
            ig2_a.b(ig2$b.IgnoreErrorGetter);
        }
        if ((SerializerFeature.WriteDateUseDateFormat.mask & i) != 0) {
            ig2_a.C(DEFFAULT_DATE_FORMAT);
        }
        if ((SerializerFeature.BeanToArray.mask & i) != 0) {
            ig2_a.b(ig2$b.BeanToArray);
        }
        SerializerFeature serializerFeature2 = SerializerFeature.UseSingleQuotes;
        if ((serializerFeature2.mask & i) != 0) {
            ig2_a.b(ig2$b.UseSingleQuotes);
        }
        if ((SerializerFeature.MapSortField.mask & i) != 0) {
            ig2_a.b(ig2$b.MapSortField);
        }
        if ((SerializerFeature.PrettyFormat.mask & i) != 0) {
            ig2_a.b(ig2$b.PrettyFormat);
        }
        if ((SerializerFeature.WriteNonStringKeyAsString.mask & i) != 0) {
            ig2_a.b(ig2$b.WriteNonStringKeyAsString);
        }
        if ((SerializerFeature.IgnoreNonFieldGetter.mask & i) != 0) {
            ig2_a.b(ig2$b.IgnoreNonFieldGetter);
        }
        if ((SerializerFeature.NotWriteDefaultValue.mask & i) != 0) {
            ig2_a.b(ig2$b.NotWriteDefaultValue);
        }
        if ((SerializerFeature.WriteBigDecimalAsPlain.mask & i) != 0) {
            ig2_a.b(ig2$b.WriteBigDecimalAsPlain);
        }
        if ((SerializerFeature.QuoteFieldNames.mask & i) == 0 && (serializerFeature2.mask & i) == 0) {
            ig2_a.b(ig2$b.UnquoteFieldName);
        }
        TimeZone timeZone = defaultTimeZone;
        if (timeZone != null && timeZone != DEFAULT_TIME_ZONE) {
            ig2_a.I(timeZone.toZoneId());
        }
        ig2_a.b(ig2$b.WriteByteArrayAsBase64);
        ig2_a.b(ig2$b.WriteThrowableClassName);
        return ig2_a;
    }

    public static Type getMixInAnnotations(Type type) {
        Class cls = (Class) type;
        Class clsA = ce2.i().a(cls);
        return clsA == null ? ce2.j().a(cls) : clsA;
    }

    public static boolean isValid(String str) {
        return td2.r(str);
    }

    public static boolean isValidArray(String str) {
        return td2.o(str);
    }

    public static boolean isValidObject(String str) {
        return td2.a(str);
    }

    public static Object parse(byte[] bArr, int i, int i2, CharsetDecoder charsetDecoder, int i3) {
        charsetDecoder.reset();
        int iMaxCharsPerByte = (int) (((double) i2) * ((double) charsetDecoder.maxCharsPerByte()));
        char[] andSet = CHARS_UPDATER.getAndSet(CACHE, null);
        if (andSet == null || andSet.length < iMaxCharsPerByte) {
            andSet = new char[iMaxCharsPerByte];
        }
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, i2);
            CharBuffer charBufferWrap = CharBuffer.wrap(andSet);
            IOUtils.decode(charsetDecoder, byteBufferWrap, charBufferWrap);
            int iPosition = charBufferWrap.position();
            xf2$c xf2_cCreateReadContext = createReadContext(ce2.i(), i3, new Feature[0]);
            xf2 xf2VarN1 = xf2.n1(andSet, 0, iPosition, xf2_cCreateReadContext);
            for (Feature feature : Feature.values()) {
                if ((feature.mask & i3) != 0) {
                    int i4 = JSON$1.$SwitchMap$com$alibaba$fastjson$parser$Feature[feature.ordinal()];
                    if (i4 == 1) {
                        xf2_cCreateReadContext.c(xf2$d.SupportArrayToBean);
                    } else if (i4 != 2) {
                        if (i4 == 3) {
                            xf2_cCreateReadContext.c(xf2$d.ErrorOnEnumNotMatch);
                        } else if (i4 != 4) {
                        }
                        xf2_cCreateReadContext.c(xf2$d.FieldBased);
                    } else {
                        xf2_cCreateReadContext.c(xf2$d.SupportAutoType);
                    }
                }
            }
            Object objQ1 = xf2VarN1.q1(Object.class);
            if (objQ1 != null) {
                xf2VarN1.p0(objQ1);
            }
            return objQ1;
        } finally {
            if (andSet.length <= 65536) {
                CHARS_UPDATER.set(CACHE, andSet);
            }
        }
    }

    public static <T> List<T> parseArray(String str, Class<T> cls, ParserConfig parserConfig) {
        if (str != null && !str.isEmpty()) {
            if (parserConfig == null) {
                parserConfig = ParserConfig.global;
            }
            kp3 kp3Var = new kp3(new Type[]{cls}, null, List.class);
            try {
                xf2 xf2VarH1 = xf2.h1(str, createReadContext(parserConfig.getProvider(), DEFAULT_PARSER_FEATURE, new Feature[0]));
                try {
                    List<T> list = (List) xf2VarH1.r1(kp3Var);
                    xf2VarH1.close();
                    return list;
                } catch (Throwable th) {
                    if (xf2VarH1 != null) {
                        try {
                            xf2VarH1.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (ae2 e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = e;
                }
                pd2.a(e.getMessage(), cause);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0053  */
    public static JSONObject parseObject(String str, Feature... featureArr) {
        Map map;
        Throwable cause;
        if (str != null && !str.isEmpty()) {
            xf2$c xf2_cCreateReadContext = createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, featureArr);
            xf2 xf2VarH1 = xf2.h1(str, xf2_cCreateReadContext);
            String str2 = DEFFAULT_DATE_FORMAT;
            if (!"yyyy-MM-dd HH:mm:ss".equals(str2)) {
                xf2_cCreateReadContext.u(str2);
            }
            for (Feature feature : featureArr) {
                if (feature == Feature.OrderedField) {
                    map = new LinkedHashMap();
                    xf2VarH1.u1(map, 0L);
                    JSONObject jSONObject = new JSONObject((Map<String, Object>) map);
                    xf2VarH1.p0(jSONObject);
                    return jSONObject;
                }
                try {
                } catch (ae2 e) {
                    cause = e.getCause();
                    if (cause == null) {
                        cause = e;
                    }
                    pd2.a(e.getMessage(), cause);
                }
                cause = e.getCause();
                if (cause == null) {
                    cause = e;
                }
                pd2.a(e.getMessage(), cause);
            }
            map = new HashMap();
            xf2VarH1.u1(map, 0L);
            JSONObject jSONObject2 = new JSONObject((Map<String, Object>) map);
            xf2VarH1.p0(jSONObject2);
            return jSONObject2;
        }
        return null;
    }

    public static void removeMixInAnnotations(Type type) {
        Class cls = (Class) type;
        ce2.i().v(cls, null);
        ce2.j().p(cls, null);
    }

    public static Object toJSON(Object obj, SerializeConfig serializeConfig) {
        if (obj instanceof JSON) {
            return obj;
        }
        Object obj2 = parse(toJSONString(obj, serializeConfig, new SerializerFeature[0]));
        return obj2 instanceof List ? new JSONArray((List) obj2) : obj2;
    }

    public static byte[] toJSONBytes(Charset charset, Object obj, SerializeConfig serializeConfig, SerializeFilter[] serializeFilterArr, String str, int i, SerializerFeature... serializerFeatureArr) {
        ig2$a ig2_aCreateWriteContext = createWriteContext(serializeConfig, i, serializerFeatureArr);
        if (str != null && !str.isEmpty()) {
            ig2_aCreateWriteContext.C(str);
        }
        try {
            ig2 ig2VarV0 = ig2.v0(ig2_aCreateWriteContext);
            try {
                for (SerializeFilter serializeFilter : serializeFilterArr) {
                    configFilter(ig2_aCreateWriteContext, serializeFilter);
                }
                if (obj == null) {
                    ig2VarV0.G1();
                } else {
                    ig2VarV0.B0(obj);
                    Class<?> cls = obj.getClass();
                    ig2_aCreateWriteContext.m(cls, cls).write(ig2VarV0, obj, null, null, 0L);
                }
                byte[] bArrR = ig2VarV0.R(charset);
                ig2VarV0.close();
                return bArrR;
            } catch (Throwable th) {
                if (ig2VarV0 == null) {
                    throw th;
                }
                try {
                    ig2VarV0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            Throwable cause = e;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            pd2.a("toJSONBytes error", cause);
            return null;
        } catch (RuntimeException e2) {
            pd2.a("toJSONBytes error", e2);
            return null;
        }
    }

    public static String toJSONString(Object obj, SerializeFilter serializeFilter, SerializeFilter serializeFilter2, SerializeFilter... serializeFilterArr) {
        ig2$a ig2_aCreateWriteContext = createWriteContext(SerializeConfig.global, DEFAULT_GENERATE_FEATURE, new SerializerFeature[0]);
        configFilter(ig2_aCreateWriteContext, serializeFilter);
        configFilter(ig2_aCreateWriteContext, serializeFilter2);
        for (SerializeFilter serializeFilter3 : serializeFilterArr) {
            configFilter(ig2_aCreateWriteContext, serializeFilter3);
        }
        try {
            ig2 ig2VarR0 = ig2.r0(ig2_aCreateWriteContext);
            try {
                if (obj == null) {
                    ig2VarR0.G1();
                } else {
                    ig2VarR0.B0(obj);
                    Class<?> cls = obj.getClass();
                    ig2_aCreateWriteContext.m(cls, cls).write(ig2VarR0, obj, null, null, 0L);
                }
                String string = ig2VarR0.toString();
                ig2VarR0.close();
                return string;
            } catch (Throwable th) {
                if (ig2VarR0 == null) {
                    throw th;
                }
                try {
                    ig2VarR0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            Throwable cause = e;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            pd2.a("toJSONString error", cause);
            return null;
        } catch (RuntimeException e2) {
            pd2.a("toJSONString error", e2);
            return null;
        }
    }

    public static String toJSONStringWithDateFormat(Object obj, String str, SerializerFeature... serializerFeatureArr) {
        ig2$a ig2_aCreateWriteContext = createWriteContext(SerializeConfig.global, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        ig2 ig2VarR0 = ig2.r0(ig2_aCreateWriteContext);
        try {
            ig2_aCreateWriteContext.C(str);
            if (obj == null) {
                ig2VarR0.G1();
            } else {
                ig2VarR0.B0(obj);
                ig2_aCreateWriteContext.l(obj.getClass()).write(ig2VarR0, obj, null, null, 0L);
            }
            String string = ig2VarR0.toString();
            ig2VarR0.close();
            return string;
        } catch (Throwable th) {
            if (ig2VarR0 == null) {
                throw th;
            }
            try {
                ig2VarR0.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static String toJSONStringZ(Object obj, SerializeConfig serializeConfig, SerializerFeature... serializerFeatureArr) {
        return toJSONString(obj, serializeConfig, new SerializeFilter[0], null, 0, serializerFeatureArr);
    }

    public static <T> T toJavaObject(JSON json, Class<T> cls) {
        return json instanceof JSONObject ? (T) ((JSONObject) json).toJavaObject((Class) cls) : (T) parseObject(toJSONString(json), cls);
    }

    public static final int writeJSONString(OutputStream outputStream, Charset charset, Object obj, SerializeConfig serializeConfig, SerializeFilter[] serializeFilterArr, String str, int i, SerializerFeature... serializerFeatureArr) throws IOException {
        ig2$a ig2_aCreateWriteContext = createWriteContext(serializeConfig, i, serializerFeatureArr);
        if (str != null && !str.isEmpty()) {
            ig2_aCreateWriteContext.C(str);
        }
        try {
            ig2 ig2VarV0 = ig2.v0(ig2_aCreateWriteContext);
            try {
                for (SerializeFilter serializeFilter : serializeFilterArr) {
                    configFilter(ig2_aCreateWriteContext, serializeFilter);
                }
                if (obj == null) {
                    ig2VarV0.G1();
                } else {
                    ig2VarV0.B0(obj);
                    ig2_aCreateWriteContext.l(obj.getClass()).write(ig2VarV0, obj, null, null, 0L);
                }
                byte[] bArrR = ig2VarV0.R(charset);
                outputStream.write(bArrR);
                int length = bArrR.length;
                ig2VarV0.close();
                return length;
            } catch (Throwable th) {
                if (ig2VarV0 == null) {
                    throw th;
                }
                try {
                    ig2VarV0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            Throwable cause = e;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            pd2.a("writeJSONString error", cause);
            return 0;
        } catch (RuntimeException e2) {
            pd2.a("writeJSONString error", e2);
            return 0;
        }
    }

    public abstract <T> T toJavaObject(Class<T> cls);

    public abstract <T> T toJavaObject(Type type);

    public String toString(SerializerFeature... serializerFeatureArr) {
        return toJSONString(this, serializerFeatureArr);
    }

    public <T> T toJavaObject(TypeReference<T> typeReference) {
        return (T) toJavaObject(typeReference != null ? typeReference.getType() : Object.class);
    }

    public static Object toJSON(Object obj) {
        if (obj instanceof JSON) {
            return obj;
        }
        Object obj2 = parse(toJSONString(obj));
        return obj2 instanceof List ? new JSONArray((List) obj2) : obj2;
    }

    public static Object toJSON(Object obj, ParserConfig parserConfig) {
        if (obj instanceof JSON) {
            return obj;
        }
        Object obj2 = parse(toJSONString(obj), parserConfig);
        return obj2 instanceof List ? new JSONArray((List) obj2) : obj2;
    }

    public static JSONArray parseArray(String str) {
        if (str != null && !str.isEmpty()) {
            xf2 xf2VarH1 = xf2.h1(str, createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, new Feature[0]));
            try {
                ArrayList arrayList = new ArrayList();
                xf2VarH1.t1(arrayList);
                JSONArray jSONArray = new JSONArray(arrayList);
                xf2VarH1.p0(jSONArray);
                return jSONArray;
            } catch (ae2 e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = e;
                }
                pd2.a(e.getMessage(), cause);
            }
        }
        return null;
    }

    public static <T> List<T> parseArray(String str, Class<T> cls) {
        if (str != null && !str.isEmpty()) {
            kp3 kp3Var = new kp3(new Type[]{cls}, null, List.class);
            try {
                xf2 xf2VarH1 = xf2.h1(str, createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, new Feature[0]));
                try {
                    List<T> list = (List) xf2VarH1.r1(kp3Var);
                    xf2VarH1.close();
                    return list;
                } catch (Throwable th) {
                    if (xf2VarH1 != null) {
                        try {
                            xf2VarH1.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (ae2 e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = e;
                }
                pd2.a(e.getMessage(), cause);
            }
        }
        return null;
    }

    public static JSONObject parseObject(String str) {
        if (str != null && !str.isEmpty()) {
            xf2 xf2VarH1 = xf2.h1(str, createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, new Feature[0]));
            try {
                HashMap map = new HashMap();
                xf2VarH1.u1(map, 0L);
                JSONObject jSONObject = new JSONObject(map);
                xf2VarH1.p0(jSONObject);
                return jSONObject;
            } catch (ae2 e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = e;
                }
                pd2.a(e.getMessage(), cause);
            }
        }
        return null;
    }

    public static JSONArray parseArray(String str, Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        xf2 xf2VarH1 = xf2.h1(str, createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            if (xf2VarH1.Z0()) {
                xf2VarH1.close();
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            xf2VarH1.t1(jSONArray);
            xf2VarH1.close();
            return jSONArray;
        } catch (Throwable th) {
            if (xf2VarH1 != null) {
                try {
                    xf2VarH1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static <T> T parseObject(byte[] bArr, Charset charset, Type type, ParserConfig parserConfig, ParseProcess parseProcess, int i, Feature... featureArr) {
        if (bArr != null && bArr.length != 0) {
            if (parserConfig == null) {
                parserConfig = ParserConfig.global;
            }
            xf2$c xf2_cCreateReadContext = createReadContext(parserConfig.getProvider(), i, featureArr);
            if (parseProcess != null) {
                xf2_cCreateReadContext.a(parseProcess);
            }
            xf2 xf2VarK1 = xf2.k1(bArr, 0, bArr.length, charset, xf2_cCreateReadContext);
            try {
                T t = (T) xf2VarK1.j0(type).readObject(xf2VarK1, null, null, 0L);
                if (t == null) {
                    return t;
                }
                xf2VarK1.p0(t);
                return t;
            } catch (ae2 e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = e;
                }
                pd2.a(e.getMessage(), cause);
            }
        }
        return null;
    }

    public static byte[] toJSONBytes(Object obj, SerializeConfig serializeConfig, SerializeFilter serializeFilter, SerializerFeature... serializerFeatureArr) {
        ig2$a ig2_aCreateWriteContext = createWriteContext(serializeConfig, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            ig2 ig2VarV0 = ig2.v0(ig2_aCreateWriteContext);
            try {
                configFilter(ig2_aCreateWriteContext, serializeFilter);
                if (obj == null) {
                    ig2VarV0.G1();
                } else {
                    ig2VarV0.B0(obj);
                    Class<?> cls = obj.getClass();
                    ig2_aCreateWriteContext.m(cls, cls).write(ig2VarV0, obj, null, null, 0L);
                }
                byte[] bArrL = ig2VarV0.l();
                ig2VarV0.close();
                return bArrL;
            } catch (Throwable th) {
                if (ig2VarV0 == null) {
                    throw th;
                }
                try {
                    ig2VarV0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            Throwable cause = e;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            pd2.a("toJSONBytes error", cause);
            return null;
        } catch (RuntimeException e2) {
            pd2.a("toJSONBytes error", e2);
            return null;
        }
    }

    public static String toJSONString(Object obj, SerializeConfig serializeConfig, SerializeFilter[] serializeFilterArr, SerializerFeature... serializerFeatureArr) {
        return toJSONString(obj, serializeConfig, serializeFilterArr, null, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
    }

    public static String toJSONString(Object obj, SerializeFilter[] serializeFilterArr, SerializerFeature... serializerFeatureArr) {
        ig2$a ig2_aCreateWriteContext = createWriteContext(SerializeConfig.global, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            ig2 ig2VarR0 = ig2.r0(ig2_aCreateWriteContext);
            try {
                for (SerializeFilter serializeFilter : serializeFilterArr) {
                    configFilter(ig2_aCreateWriteContext, serializeFilter);
                }
                if (obj == null) {
                    ig2VarR0.G1();
                } else {
                    ig2VarR0.B0(obj);
                    Class<?> cls = obj.getClass();
                    ig2_aCreateWriteContext.m(cls, cls).write(ig2VarR0, obj, null, null, 0L);
                }
                String string = ig2VarR0.toString();
                ig2VarR0.close();
                return string;
            } catch (Throwable th) {
                if (ig2VarR0 == null) {
                    throw th;
                }
                try {
                    ig2VarR0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            Throwable cause = e;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            pd2.a("toJSONString error", cause);
            return null;
        } catch (RuntimeException e2) {
            pd2.a("toJSONString error", e2);
            return null;
        }
    }

    public static <T> List<T> parseArray(String str, Class<T> cls, Feature... featureArr) {
        if (str != null && !str.isEmpty()) {
            kp3 kp3Var = new kp3(new Type[]{cls}, null, List.class);
            try {
                xf2 xf2VarH1 = xf2.h1(str, createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, featureArr));
                try {
                    List<T> list = (List) xf2VarH1.r1(kp3Var);
                    xf2VarH1.close();
                    return list;
                } catch (Throwable th) {
                    if (xf2VarH1 != null) {
                        try {
                            xf2VarH1.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (ae2 e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = e;
                }
                pd2.a(e.getMessage(), cause);
            }
        }
        return null;
    }

    public static final int writeJSONString(OutputStream outputStream, Object obj, SerializeFilter[] serializeFilterArr) throws IOException {
        return writeJSONString(outputStream, obj, serializeFilterArr, new SerializerFeature[0]);
    }

    public static <T> T parseObject(byte[] bArr, int i, int i2, Charset charset, Type type, ParserConfig parserConfig, ParseProcess parseProcess, int i3, Feature... featureArr) {
        if (bArr != null && bArr.length != 0 && i2 != 0) {
            xf2$c xf2_cCreateReadContext = createReadContext((parserConfig == null ? ParserConfig.global : parserConfig).getProvider(), i3, featureArr);
            if (parseProcess != null) {
                xf2_cCreateReadContext.a(parseProcess);
            }
            xf2 xf2VarK1 = xf2.k1(bArr, i, i2, charset, xf2_cCreateReadContext);
            try {
                T t = (T) xf2VarK1.j0(type).readObject(xf2VarK1, null, null, 0L);
                if (t == null) {
                    return t;
                }
                xf2VarK1.p0(t);
                return t;
            } catch (ae2 e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = e;
                }
                pd2.a(e.getMessage(), cause);
            }
        }
        return null;
    }

    public static final int writeJSONString(OutputStream outputStream, Charset charset, Object obj, SerializerFeature... serializerFeatureArr) throws IOException {
        ig2$a ig2_aCreateWriteContext = createWriteContext(SerializeConfig.global, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            ig2 ig2VarV0 = ig2.v0(ig2_aCreateWriteContext);
            try {
                if (obj == null) {
                    ig2VarV0.G1();
                } else {
                    ig2VarV0.B0(obj);
                    ig2_aCreateWriteContext.l(obj.getClass()).write(ig2VarV0, obj, null, null, 0L);
                }
                byte[] bArrR = ig2VarV0.R(charset);
                outputStream.write(bArrR);
                int length = bArrR.length;
                ig2VarV0.close();
                return length;
            } catch (Throwable th) {
                if (ig2VarV0 == null) {
                    throw th;
                }
                try {
                    ig2VarV0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            Throwable cause = e;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            pd2.a("writeJSONString error", cause);
            return 0;
        } catch (RuntimeException e2) {
            pd2.a("writeJSONString error", e2);
            return 0;
        }
    }

    public static List<Object> parseArray(String str, Type[] typeArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray(typeArr.length);
        xf2 xf2VarH1 = xf2.h1(str, createReadContext(ce2.i(), DEFAULT_GENERATE_FEATURE, new Feature[0]));
        try {
            xf2VarH1.Q2();
            for (Type type : typeArr) {
                jSONArray.add(xf2VarH1.r1(type));
            }
            xf2VarH1.W();
            xf2VarH1.p0(jSONArray);
            xf2VarH1.close();
            return jSONArray;
        } catch (Throwable th) {
            if (xf2VarH1 != null) {
                try {
                    xf2VarH1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static byte[] toJSONBytes(Object obj, SerializeConfig serializeConfig, SerializeFilter[] serializeFilterArr, int i, SerializerFeature... serializerFeatureArr) {
        ig2$a ig2_aCreateWriteContext = createWriteContext(serializeConfig, i, serializerFeatureArr);
        try {
            ig2 ig2VarV0 = ig2.v0(ig2_aCreateWriteContext);
            try {
                for (SerializeFilter serializeFilter : serializeFilterArr) {
                    configFilter(ig2_aCreateWriteContext, serializeFilter);
                }
                if (obj == null) {
                    ig2VarV0.G1();
                } else {
                    ig2VarV0.B0(obj);
                    Class<?> cls = obj.getClass();
                    ig2_aCreateWriteContext.m(cls, cls).write(ig2VarV0, obj, null, null, 0L);
                }
                byte[] bArrL = ig2VarV0.l();
                ig2VarV0.close();
                return bArrL;
            } catch (Throwable th) {
                if (ig2VarV0 == null) {
                    throw th;
                }
                try {
                    ig2VarV0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            Throwable cause = e;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            pd2.a("toJSONBytes error", cause);
            return null;
        } catch (RuntimeException e2) {
            pd2.a("toJSONBytes error", e2);
            return null;
        }
    }

    public static String toJSONString(Object obj, boolean z) {
        SerializerFeature[] serializerFeatureArr;
        if (z) {
            serializerFeatureArr = new SerializerFeature[]{SerializerFeature.PrettyFormat};
        } else {
            serializerFeatureArr = new SerializerFeature[0];
        }
        ig2$a ig2_aCreateWriteContext = createWriteContext(SerializeConfig.global, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            ig2 ig2VarR0 = ig2.r0(ig2_aCreateWriteContext);
            try {
                if (obj == null) {
                    ig2VarR0.G1();
                } else {
                    ig2VarR0.B0(obj);
                    Class<?> cls = obj.getClass();
                    ig2_aCreateWriteContext.m(cls, cls).write(ig2VarR0, obj, null, null, 0L);
                }
                String string = ig2VarR0.toString();
                ig2VarR0.close();
                return string;
            } catch (Throwable th) {
                if (ig2VarR0 == null) {
                    throw th;
                }
                try {
                    ig2VarR0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            Throwable cause = e;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            pd2.a("toJSONString error", cause);
            return null;
        } catch (RuntimeException e2) {
            pd2.a("toJSONString error", e2);
            return null;
        }
    }

    public static <T> T parseObject(char[] cArr, int i, Type type, Feature... featureArr) {
        if (cArr != null && cArr.length != 0) {
            xf2 xf2VarN1 = xf2.n1(cArr, 0, i, createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, featureArr));
            try {
                T t = (T) xf2VarN1.j0(type).readObject(xf2VarN1, null, null, 0L);
                if (t == null) {
                    return t;
                }
                xf2VarN1.p0(t);
                return t;
            } catch (ae2 e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = e;
                }
                pd2.a(e.getMessage(), cause);
            }
        }
        return null;
    }

    public static void writeJSONString(Writer writer, Object obj, SerializerFeature... serializerFeatureArr) {
        writeJSONString(writer, obj, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
    }

    public static void writeJSONString(Writer writer, Object obj, int i, SerializerFeature... serializerFeatureArr) {
        ig2$a ig2_aCreateWriteContext = createWriteContext(SerializeConfig.global, i, serializerFeatureArr);
        try {
            ig2 ig2VarV0 = ig2.v0(ig2_aCreateWriteContext);
            try {
                ig2VarV0.B0(obj);
                if (obj == null) {
                    ig2VarV0.G1();
                } else {
                    ig2VarV0.B0(obj);
                    ig2_aCreateWriteContext.l(obj.getClass()).write(ig2VarV0, obj, null, null, 0L);
                }
                ig2VarV0.k(writer);
                ig2VarV0.close();
            } catch (Throwable th) {
                if (ig2VarV0 == null) {
                    throw th;
                }
                try {
                    ig2VarV0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            Throwable cause = e;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            pd2.a("writeJSONString error", cause);
        } catch (RuntimeException e2) {
            pd2.a("writeJSONString error", e2);
        }
    }

    public static <T> T parseObject(char[] cArr, Class<T> cls, Feature... featureArr) {
        if (cArr != null && cArr.length != 0) {
            xf2 xf2VarO1 = xf2.o1(cArr, createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, featureArr));
            try {
                T t = (T) xf2VarO1.j0(cls).readObject(xf2VarO1, null, null, 0L);
                if (t == null) {
                    return t;
                }
                xf2VarO1.p0(t);
                return t;
            } catch (ae2 e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = e;
                }
                pd2.a(e.getMessage(), cause);
            }
        }
        return null;
    }

    public static byte[] toJSONBytes(Object obj, SerializeFilter[] serializeFilterArr, SerializerFeature... serializerFeatureArr) {
        ig2$a ig2_aCreateWriteContext = createWriteContext(SerializeConfig.global, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            ig2 ig2VarV0 = ig2.v0(ig2_aCreateWriteContext);
            try {
                for (SerializeFilter serializeFilter : serializeFilterArr) {
                    configFilter(ig2_aCreateWriteContext, serializeFilter);
                }
                if (obj == null) {
                    ig2VarV0.G1();
                } else {
                    ig2VarV0.B0(obj);
                    Class<?> cls = obj.getClass();
                    ig2_aCreateWriteContext.m(cls, cls).write(ig2VarV0, obj, null, null, 0L);
                }
                byte[] bArrL = ig2VarV0.l();
                ig2VarV0.close();
                return bArrL;
            } catch (Throwable th) {
                if (ig2VarV0 == null) {
                    throw th;
                }
                try {
                    ig2VarV0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            Throwable cause = e;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            pd2.a("toJSONBytes error", cause);
            return null;
        } catch (RuntimeException e2) {
            pd2.a("toJSONBytes error", e2);
            return null;
        }
    }

    public static String toJSONString(Object obj) {
        ig2$a ig2_aCreateWriteContext = createWriteContext(SerializeConfig.global, DEFAULT_GENERATE_FEATURE, new SerializerFeature[0]);
        try {
            ig2 ig2VarR0 = ig2.r0(ig2_aCreateWriteContext);
            try {
                if (obj == null) {
                    ig2VarR0.G1();
                } else {
                    ig2VarR0.B0(obj);
                    Class<?> cls = obj.getClass();
                    ig2_aCreateWriteContext.m(cls, cls).write(ig2VarR0, obj, null, null, 0L);
                }
                String string = ig2VarR0.toString();
                ig2VarR0.close();
                return string;
            } catch (Throwable th) {
                if (ig2VarR0 == null) {
                    throw th;
                }
                try {
                    ig2VarR0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            pd2.a(e.getMessage(), e.getCause() != null ? e.getCause() : e);
            return null;
        } catch (RuntimeException e2) {
            pd2.a("toJSONString error", e2);
            return null;
        }
    }

    public static final int writeJSONString(OutputStream outputStream, Object obj, int i, SerializerFeature... serializerFeatureArr) throws IOException {
        ig2$a ig2_aCreateWriteContext = createWriteContext(SerializeConfig.global, i, serializerFeatureArr);
        try {
            ig2 ig2VarV0 = ig2.v0(ig2_aCreateWriteContext);
            try {
                ig2VarV0.B0(obj);
                if (obj == null) {
                    ig2VarV0.G1();
                } else {
                    ig2VarV0.B0(obj);
                    ig2_aCreateWriteContext.l(obj.getClass()).write(ig2VarV0, obj, null, null, 0L);
                }
                byte[] bArrL = ig2VarV0.l();
                outputStream.write(bArrL);
                int length = bArrL.length;
                ig2VarV0.close();
                return length;
            } catch (Throwable th) {
                if (ig2VarV0 == null) {
                    throw th;
                }
                try {
                    ig2VarV0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            Throwable cause = e;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            pd2.a("writeJSONString error", cause);
            return 0;
        } catch (RuntimeException e2) {
            pd2.a("writeJSONString error", e2);
            return 0;
        }
    }

    public static <T> T parseObject(String str, Type type, ParserConfig parserConfig, ParseProcess parseProcess, int i, Feature... featureArr) {
        if (str != null && !str.isEmpty()) {
            if (parserConfig == null) {
                parserConfig = ParserConfig.global;
            }
            xf2$c xf2_cCreateReadContext = createReadContext(parserConfig.getProvider(), i, featureArr);
            xf2 xf2VarH1 = xf2.h1(str, xf2_cCreateReadContext);
            xf2_cCreateReadContext.a(parseProcess);
            try {
                T t = (T) xf2VarH1.j0(type).readObject(xf2VarH1, null, null, 0L);
                if (t == null) {
                    return t;
                }
                xf2VarH1.p0(t);
                return t;
            } catch (ae2 e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = e;
                }
                pd2.a(e.getMessage(), cause);
            }
        }
        return null;
    }

    public static byte[] toJSONBytes(Object obj, SerializeConfig serializeConfig, SerializerFeature... serializerFeatureArr) {
        ig2$a ig2_aCreateWriteContext = createWriteContext(serializeConfig, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            ig2 ig2VarV0 = ig2.v0(ig2_aCreateWriteContext);
            try {
                if (obj == null) {
                    ig2VarV0.G1();
                } else {
                    ig2VarV0.B0(obj);
                    Class<?> cls = obj.getClass();
                    ig2_aCreateWriteContext.m(cls, cls).write(ig2VarV0, obj, null, null, 0L);
                }
                byte[] bArrL = ig2VarV0.l();
                ig2VarV0.close();
                return bArrL;
            } catch (Throwable th) {
                if (ig2VarV0 == null) {
                    throw th;
                }
                try {
                    ig2VarV0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            Throwable cause = e;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            pd2.a("toJSONBytes error", cause);
            return null;
        } catch (RuntimeException e2) {
            pd2.a("toJSONBytes error", e2);
            return null;
        }
    }

    public static <T> T parseObject(String str, Type type, ParserConfig parserConfig, int i, Feature... featureArr) {
        return (T) parseObject(str, type, parserConfig, (ParseProcess) null, i, featureArr);
    }

    public static String toJSONString(Object obj, SerializeConfig serializeConfig, SerializeFilter[] serializeFilterArr, String str, int i, SerializerFeature... serializerFeatureArr) {
        ig2$a ig2_aCreateWriteContext = createWriteContext(serializeConfig, i, serializerFeatureArr);
        if (str != null && !str.isEmpty()) {
            ig2_aCreateWriteContext.C(str);
        }
        try {
            ig2 ig2VarR0 = ig2.r0(ig2_aCreateWriteContext);
            try {
                for (SerializeFilter serializeFilter : serializeFilterArr) {
                    configFilter(ig2_aCreateWriteContext, serializeFilter);
                }
                if (obj == null) {
                    ig2VarR0.G1();
                } else {
                    ig2VarR0.B0(obj);
                    Class<?> cls = obj.getClass();
                    ig2_aCreateWriteContext.m(cls, cls).write(ig2VarR0, obj, null, null, 0L);
                }
                String string = ig2VarR0.toString();
                ig2VarR0.close();
                return string;
            } catch (Throwable th) {
                if (ig2VarR0 == null) {
                    throw th;
                }
                try {
                    ig2VarR0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            Throwable cause = e;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            pd2.a("toJSONString error", cause);
            return null;
        } catch (RuntimeException e2) {
            pd2.a("toJSONString error", e2);
            return null;
        }
    }

    public static <T> T parseObject(String str, Type type, ParseProcess parseProcess, Feature... featureArr) {
        if (str != null && !str.isEmpty()) {
            xf2$c xf2_cCreateReadContext = createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, featureArr);
            xf2 xf2VarH1 = xf2.h1(str, xf2_cCreateReadContext);
            xf2_cCreateReadContext.a(parseProcess);
            try {
                T t = (T) xf2VarH1.j0(type).readObject(xf2VarH1, null, null, 0L);
                if (t == null) {
                    return t;
                }
                xf2VarH1.p0(t);
                return t;
            } catch (ae2 e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = e;
                }
                pd2.a(e.getMessage(), cause);
            }
        }
        return null;
    }

    public static final int writeJSONString(OutputStream outputStream, Object obj, SerializerFeature... serializerFeatureArr) throws IOException {
        return writeJSONString(outputStream, obj, new SerializeFilter[0], serializerFeatureArr);
    }

    public static final int writeJSONString(OutputStream outputStream, Object obj, SerializeFilter[] serializeFilterArr, SerializerFeature... serializerFeatureArr) throws IOException {
        ig2$a ig2_aCreateWriteContext = createWriteContext(SerializeConfig.global, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            ig2 ig2VarV0 = ig2.v0(ig2_aCreateWriteContext);
            try {
                for (SerializeFilter serializeFilter : serializeFilterArr) {
                    configFilter(ig2_aCreateWriteContext, serializeFilter);
                }
                if (obj == null) {
                    ig2VarV0.G1();
                } else {
                    ig2VarV0.B0(obj);
                    ig2_aCreateWriteContext.l(obj.getClass()).write(ig2VarV0, obj, null, null, 0L);
                }
                byte[] bArrL = ig2VarV0.l();
                outputStream.write(bArrL);
                int length = bArrL.length;
                ig2VarV0.close();
                return length;
            } catch (Throwable th) {
                if (ig2VarV0 == null) {
                    throw th;
                }
                try {
                    ig2VarV0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            Throwable cause = e;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            pd2.a("writeJSONString error", cause);
            return 0;
        } catch (RuntimeException e2) {
            pd2.a("writeJSONString error", e2);
            return 0;
        }
    }

    public static byte[] toJSONBytes(Object obj) {
        ig2$a ig2_aCreateWriteContext = createWriteContext(SerializeConfig.global, DEFAULT_GENERATE_FEATURE, new SerializerFeature[0]);
        try {
            ig2 ig2VarV0 = ig2.v0(ig2_aCreateWriteContext);
            try {
                if (obj == null) {
                    ig2VarV0.G1();
                } else {
                    ig2VarV0.B0(obj);
                    Class<?> cls = obj.getClass();
                    ig2_aCreateWriteContext.m(cls, cls).write(ig2VarV0, obj, null, null, 0L);
                }
                byte[] bArrL = ig2VarV0.l();
                ig2VarV0.close();
                return bArrL;
            } catch (Throwable th) {
                if (ig2VarV0 == null) {
                    throw th;
                }
                try {
                    ig2VarV0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            Throwable cause = e;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            pd2.a("toJSONBytes error", cause);
            return null;
        } catch (RuntimeException e2) {
            pd2.a("toJSONBytes error", e2);
            return null;
        }
    }

    public static <T> T parseObject(String str, Class<T> cls, ParseProcess parseProcess, Feature... featureArr) {
        if (str != null && !str.isEmpty()) {
            xf2$c xf2_cCreateReadContext = createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, featureArr);
            xf2 xf2VarH1 = xf2.h1(str, xf2_cCreateReadContext);
            xf2_cCreateReadContext.a(parseProcess);
            try {
                T t = (T) xf2VarH1.j0(cls).readObject(xf2VarH1, null, null, 0L);
                if (t == null) {
                    return t;
                }
                xf2VarH1.p0(t);
                return t;
            } catch (ae2 e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = e;
                }
                pd2.a(e.getMessage(), cause);
            }
        }
        return null;
    }

    public static String toJSONString(Object obj, SerializerFeature... serializerFeatureArr) {
        ig2$a ig2_aCreateWriteContext = createWriteContext(SerializeConfig.global, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            ig2 ig2VarR0 = ig2.r0(ig2_aCreateWriteContext);
            try {
                if (obj == null) {
                    ig2VarR0.G1();
                } else {
                    ig2VarR0.B0(obj);
                    Class<?> cls = obj.getClass();
                    ig2_aCreateWriteContext.m(cls, cls).write(ig2VarR0, obj, null, null, 0L);
                }
                String string = ig2VarR0.toString();
                ig2VarR0.close();
                return string;
            } catch (Throwable th) {
                if (ig2VarR0 == null) {
                    throw th;
                }
                try {
                    ig2VarR0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            Throwable cause = e;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            pd2.a("toJSONString error", cause);
            return null;
        } catch (RuntimeException e2) {
            pd2.a("toJSONString error", e2);
            return null;
        }
    }

    public static Object parse(String str, int i) {
        return parse(str, ParserConfig.global, i);
    }

    public static Object parse(String str, Feature... featureArr) {
        Object objW1;
        if (str != null && !str.isEmpty()) {
            try {
                xf2 xf2VarH1 = xf2.h1(str, createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, featureArr));
                try {
                    if (xf2VarH1.D0() && !xf2VarH1.G0(0L)) {
                        objW1 = xf2VarH1.q1(JSONObject.class);
                    } else {
                        objW1 = xf2VarH1.w1();
                    }
                    xf2VarH1.close();
                    return objW1;
                } catch (Throwable th) {
                    if (xf2VarH1 != null) {
                        try {
                            xf2VarH1.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e) {
                pd2.a(e.getMessage(), e);
            }
        }
        return null;
    }

    public void writeJSONString(Appendable appendable) {
        if (appendable instanceof Writer) {
            writeJSONString((Writer) appendable, this, new SerializerFeature[0]);
            return;
        }
        try {
            appendable.append(toJSONString(this));
        } catch (IOException e) {
            pd2.a(e.getMessage(), e);
        }
    }

    public static <T> T parseObject(String str, TypeReference<T> typeReference, Feature... featureArr) {
        return (T) parseObject(str, typeReference.getType(), featureArr);
    }

    public static <T> T parseObject(String str, Type type, int i, Feature... featureArr) {
        return (T) parseObject(str, type, ParserConfig.global, i, featureArr);
    }

    public static <T> T parseObject(String str, Class<T> cls) {
        if (str != null && !str.isEmpty()) {
            xf2 xf2VarH1 = xf2.h1(str, createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, new Feature[0]));
            try {
                T t = (T) xf2VarH1.j0(cls).readObject(xf2VarH1, null, null, 0L);
                if (t == null) {
                    return t;
                }
                xf2VarH1.p0(t);
                return t;
            } catch (ae2 e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = e;
                }
                pd2.a(e.getMessage(), cause);
            }
        }
        return null;
    }

    public static byte[] toJSONBytes(Object obj, SerializeFilter... serializeFilterArr) {
        return toJSONBytes(obj, serializeFilterArr, new SerializerFeature[0]);
    }

    public static byte[] toJSONBytes(Object obj, int i, SerializerFeature... serializerFeatureArr) {
        ig2$a ig2_aCreateWriteContext = createWriteContext(SerializeConfig.global, i, serializerFeatureArr);
        try {
            ig2 ig2VarV0 = ig2.v0(ig2_aCreateWriteContext);
            try {
                if (obj == null) {
                    ig2VarV0.G1();
                } else {
                    ig2VarV0.B0(obj);
                    Class<?> cls = obj.getClass();
                    ig2_aCreateWriteContext.m(cls, cls).write(ig2VarV0, obj, null, null, 0L);
                }
                byte[] bArrL = ig2VarV0.l();
                ig2VarV0.close();
                return bArrL;
            } catch (Throwable th) {
                if (ig2VarV0 == null) {
                    throw th;
                }
                try {
                    ig2VarV0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            Throwable cause = e;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            pd2.a("toJSONBytes error", cause);
            return null;
        } catch (RuntimeException e2) {
            pd2.a("toJSONBytes error", e2);
            return null;
        }
    }

    public static Object parse(String str, ParserConfig parserConfig, Feature... featureArr) {
        Object objQ1;
        if (str != null && !str.isEmpty()) {
            try {
                xf2 xf2VarH1 = xf2.h1(str, createReadContext(parserConfig.getProvider(), DEFAULT_PARSER_FEATURE, featureArr));
                try {
                    if (xf2VarH1.D0() && !xf2VarH1.G0(0L)) {
                        objQ1 = xf2VarH1.q1(JSONObject.class);
                    } else {
                        objQ1 = xf2VarH1.q1(Object.class);
                    }
                    xf2VarH1.close();
                    return objQ1;
                } catch (Throwable th) {
                    if (xf2VarH1 != null) {
                        try {
                            xf2VarH1.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e) {
                pd2.a(e.getMessage(), e);
            }
        }
        return null;
    }

    public static String toJSONString(Object obj, SerializeConfig serializeConfig, SerializerFeature... serializerFeatureArr) {
        ig2 ig2VarR0 = ig2.r0(createWriteContext(serializeConfig, DEFAULT_GENERATE_FEATURE, serializerFeatureArr));
        try {
            ig2VarR0.B0(obj);
            ig2VarR0.J0(obj);
            String string = ig2VarR0.toString();
            ig2VarR0.close();
            return string;
        } catch (Throwable th) {
            if (ig2VarR0 != null) {
                try {
                    ig2VarR0.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public static <T> T parseObject(String str, Class<T> cls, Feature... featureArr) {
        if (str != null && !str.isEmpty()) {
            xf2 xf2VarH1 = xf2.h1(str, createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, featureArr));
            try {
                T t = (T) xf2VarH1.j0(cls).readObject(xf2VarH1, null, null, 0L);
                if (t == null) {
                    return t;
                }
                xf2VarH1.p0(t);
                return t;
            } catch (ae2 e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = e;
                }
                pd2.a(e.getMessage(), cause);
            }
        }
        return null;
    }

    public static byte[] toJSONBytes(Object obj, SerializeFilter serializeFilter) {
        return toJSONBytes(obj, SerializeConfig.global, new SerializeFilter[]{serializeFilter}, DEFAULT_GENERATE_FEATURE, new SerializerFeature[0]);
    }

    public static String toJSONString(Object obj, SerializeConfig serializeConfig, SerializeFilter serializeFilter, SerializerFeature... serializerFeatureArr) {
        ig2$a ig2_aCreateWriteContext = createWriteContext(serializeConfig, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        ig2 ig2VarR0 = ig2.r0(ig2_aCreateWriteContext);
        try {
            PropertyNamingStrategy propertyNamingStrategy = serializeConfig.propertyNamingStrategy;
            if (propertyNamingStrategy != null && propertyNamingStrategy != PropertyNamingStrategy.NeverUseThisValueExceptDefaultValue) {
                NameFilter nameFilterOf = NameFilter.of(propertyNamingStrategy);
                if (serializeFilter instanceof NameFilter) {
                    serializeFilter = NameFilter.compose(nameFilterOf, (NameFilter) serializeFilter);
                } else {
                    configFilter(ig2_aCreateWriteContext, nameFilterOf);
                }
            }
            configFilter(ig2_aCreateWriteContext, serializeFilter);
            if (obj == null) {
                ig2VarR0.G1();
            } else {
                ig2VarR0.B0(obj);
                Class<?> cls = obj.getClass();
                ig2_aCreateWriteContext.m(cls, cls).write(ig2VarR0, obj, null, null, 0L);
            }
            String string = ig2VarR0.toString();
            ig2VarR0.close();
            return string;
        } catch (Throwable th) {
            if (ig2VarR0 == null) {
                throw th;
            }
            try {
                ig2VarR0.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static byte[] toJSONBytes(Object obj, SerializeFilter serializeFilter, SerializerFeature... serializerFeatureArr) {
        return toJSONBytes(obj, SerializeConfig.global, new SerializeFilter[]{serializeFilter}, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
    }

    public static Object parse(String str, ParserConfig parserConfig) {
        Object objW1;
        if (str != null && !str.isEmpty()) {
            try {
                xf2 xf2VarH1 = xf2.h1(str, createReadContext(parserConfig.getProvider(), DEFAULT_PARSER_FEATURE, new Feature[0]));
                try {
                    if (xf2VarH1.D0() && !xf2VarH1.G0(0L)) {
                        objW1 = xf2VarH1.q1(JSONObject.class);
                    } else {
                        objW1 = xf2VarH1.w1();
                    }
                    xf2VarH1.close();
                    return objW1;
                } catch (Throwable th) {
                    if (xf2VarH1 != null) {
                        try {
                            xf2VarH1.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e) {
                pd2.a(e.getMessage(), e);
            }
        }
        return null;
    }

    public static byte[] toJSONBytes(Object obj, SerializeConfig serializeConfig, SerializeFilter[] serializeFilterArr, String str, int i, SerializerFeature... serializerFeatureArr) {
        ig2$a ig2_aCreateWriteContext = createWriteContext(serializeConfig, i, serializerFeatureArr);
        if (str != null && !str.isEmpty()) {
            ig2_aCreateWriteContext.C(str);
        }
        for (SerializeFilter serializeFilter : serializeFilterArr) {
            configFilter(ig2_aCreateWriteContext, serializeFilter);
        }
        try {
            ig2 ig2VarV0 = ig2.v0(ig2_aCreateWriteContext);
            try {
                if (obj == null) {
                    ig2VarV0.G1();
                } else {
                    ig2VarV0.B0(obj);
                    Class<?> cls = obj.getClass();
                    ig2_aCreateWriteContext.m(cls, cls).write(ig2VarV0, obj, null, null, 0L);
                }
                byte[] bArrL = ig2VarV0.l();
                ig2VarV0.close();
                return bArrL;
            } catch (Throwable th) {
                if (ig2VarV0 == null) {
                    throw th;
                }
                try {
                    ig2VarV0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            Throwable cause = e;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            pd2.a("toJSONBytes error", cause);
            return null;
        } catch (RuntimeException e2) {
            pd2.a("toJSONBytes error", e2);
            return null;
        }
    }

    public static <T> T parseObject(String str, Type type, Feature... featureArr) {
        if (str != null && !str.isEmpty()) {
            xf2 xf2VarH1 = xf2.h1(str, createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, featureArr));
            try {
                T t = (T) xf2VarH1.j0(type).readObject(xf2VarH1, null, null, 0L);
                if (t == null) {
                    return t;
                }
                xf2VarH1.p0(t);
                return t;
            } catch (ae2 e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = e;
                }
                pd2.a(e.getMessage(), cause);
            }
        }
        return null;
    }

    public static Object parse(String str, ParserConfig parserConfig, int i) {
        Object objW1;
        if (str != null && !str.isEmpty()) {
            try {
                xf2 xf2VarH1 = xf2.h1(str, createReadContext(parserConfig.getProvider(), i, new Feature[0]));
                try {
                    if (xf2VarH1.D0() && !xf2VarH1.G0(0L)) {
                        objW1 = xf2VarH1.q1(JSONObject.class);
                    } else {
                        objW1 = xf2VarH1.w1();
                    }
                    xf2VarH1.close();
                    return objW1;
                } catch (Throwable th) {
                    if (xf2VarH1 != null) {
                        try {
                            xf2VarH1.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e) {
                pd2.a(e.getMessage(), e);
            }
        }
        return null;
    }

    public static <T> T parseObject(String str, Type type, ParserConfig parserConfig, Feature... featureArr) {
        if (str != null && !str.isEmpty()) {
            xf2$c xf2_cCreateReadContext = createReadContext(parserConfig.getProvider(), DEFAULT_PARSER_FEATURE, featureArr);
            if (parserConfig.fieldBase) {
                xf2_cCreateReadContext.c(xf2$d.FieldBased);
            }
            xf2 xf2VarH1 = xf2.h1(str, xf2_cCreateReadContext);
            try {
                T t = (T) xf2VarH1.j0(type).readObject(xf2VarH1, null, null, 0L);
                if (t == null) {
                    return t;
                }
                xf2VarH1.p0(t);
                return t;
            } catch (ae2 e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    cause = e;
                }
                pd2.a(e.getMessage(), cause);
            }
        }
        return null;
    }

    public static String toJSONString(Object obj, SerializeFilter serializeFilter, SerializerFeature... serializerFeatureArr) {
        ig2$a ig2_aCreateWriteContext = createWriteContext(SerializeConfig.global, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        configFilter(ig2_aCreateWriteContext, serializeFilter);
        ig2 ig2VarR0 = ig2.r0(ig2_aCreateWriteContext);
        try {
            if (obj == null) {
                ig2VarR0.G1();
            } else {
                ig2VarR0.B0(obj);
                ig2_aCreateWriteContext.l(obj.getClass()).write(ig2VarR0, obj, null, null, 0L);
            }
            String string = ig2VarR0.toString();
            ig2VarR0.close();
            return string;
        } catch (Throwable th) {
            if (ig2VarR0 == null) {
                throw th;
            }
            try {
                ig2VarR0.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static byte[] toJSONBytes(Object obj, SerializerFeature... serializerFeatureArr) {
        ig2$a ig2_aCreateWriteContext = createWriteContext(SerializeConfig.global, DEFAULT_GENERATE_FEATURE, serializerFeatureArr);
        try {
            ig2 ig2VarV0 = ig2.v0(ig2_aCreateWriteContext);
            try {
                if (obj == null) {
                    ig2VarV0.G1();
                } else {
                    ig2VarV0.B0(obj);
                    Class<?> cls = obj.getClass();
                    ig2_aCreateWriteContext.m(cls, cls).write(ig2VarV0, obj, null, null, 0L);
                }
                byte[] bArrL = ig2VarV0.l();
                ig2VarV0.close();
                return bArrL;
            } catch (Throwable th) {
                if (ig2VarV0 == null) {
                    throw th;
                }
                try {
                    ig2VarV0.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (ae2 e) {
            Throwable cause = e;
            if (cause.getCause() != null) {
                cause = cause.getCause();
            }
            pd2.a("toJSONBytes error", cause);
            return null;
        } catch (RuntimeException e2) {
            pd2.a("toJSONBytes error", e2);
            return null;
        }
    }

    public static Object parse(byte[] bArr, Feature... featureArr) {
        Object objW1;
        if (bArr != null && bArr.length != 0) {
            try {
                xf2 xf2VarL1 = xf2.l1(bArr, createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, featureArr));
                try {
                    if (xf2VarL1.D0() && !xf2VarL1.G0(0L)) {
                        objW1 = xf2VarL1.q1(JSONObject.class);
                    } else {
                        objW1 = xf2VarL1.w1();
                    }
                    xf2VarL1.close();
                    return objW1;
                } catch (Throwable th) {
                    if (xf2VarL1 != null) {
                        try {
                            xf2VarL1.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e) {
                pd2.a(e.getMessage(), e);
            }
        }
        return null;
    }

    public static <T> T parseObject(InputStream inputStream, Type type, Feature... featureArr) throws IOException {
        return (T) parseObject(inputStream, StandardCharsets.UTF_8, type, featureArr);
    }

    public static <T> T parseObject(InputStream inputStream, Class<T> cls, Feature... featureArr) throws IOException {
        return (T) parseObject(inputStream, StandardCharsets.UTF_8, cls, featureArr);
    }

    public static <T> T parseObject(InputStream inputStream, Charset charset, Type type, ParserConfig parserConfig, ParseProcess parseProcess, int i, Feature... featureArr) throws IOException {
        if (inputStream == null) {
            return null;
        }
        if (parserConfig == null) {
            parserConfig = ParserConfig.global;
        }
        xf2$c xf2_cCreateReadContext = createReadContext(parserConfig.getProvider(), i, featureArr);
        if (parseProcess != null) {
            xf2_cCreateReadContext.a(parseProcess);
        }
        xf2 xf2VarE1 = xf2.e1(inputStream, charset, xf2_cCreateReadContext);
        try {
            T t = (T) xf2VarE1.j0(type).readObject(xf2VarE1, null, null, 0L);
            if (t == null) {
                return t;
            }
            xf2VarE1.p0(t);
            return t;
        } catch (ae2 e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                cause = e;
            }
            pd2.a(e.getMessage(), cause);
            return null;
        }
    }

    public static String toJSONString(Object obj, int i, SerializerFeature... serializerFeatureArr) {
        ig2$a ig2_aCreateWriteContext = createWriteContext(SerializeConfig.global, i, serializerFeatureArr);
        ig2 ig2VarR0 = ig2.r0(ig2_aCreateWriteContext);
        try {
            if (obj == null) {
                ig2VarR0.G1();
            } else {
                ig2VarR0.B0(obj);
                ig2_aCreateWriteContext.l(obj.getClass()).write(ig2VarR0, obj, null, null, 0L);
            }
            String string = ig2VarR0.toString();
            ig2VarR0.close();
            return string;
        } catch (Throwable th) {
            if (ig2VarR0 == null) {
                throw th;
            }
            try {
                ig2VarR0.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public static Object parse(byte[] bArr, int i, int i2, CharsetDecoder charsetDecoder, Feature... featureArr) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        int iConfig = DEFAULT_PARSER_FEATURE;
        for (Feature feature : featureArr) {
            iConfig = Feature.config(iConfig, feature, true);
        }
        return parse(bArr, i, i2, charsetDecoder, iConfig);
    }

    public static byte[] toJSONBytes(Object obj, SerializeConfig serializeConfig, int i, SerializerFeature... serializerFeatureArr) {
        return toJSONBytes(obj, serializeConfig, new SerializeFilter[0], i, serializerFeatureArr);
    }

    public static Object parse(String str) {
        Object objW1;
        if (str != null && !str.isEmpty()) {
            try {
                xf2 xf2VarH1 = xf2.h1(str, createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, new Feature[0]));
                try {
                    if (xf2VarH1.D0() && !xf2VarH1.G0(0L)) {
                        objW1 = xf2VarH1.q1(JSONObject.class);
                    } else {
                        objW1 = xf2VarH1.w1();
                    }
                    xf2VarH1.close();
                    return objW1;
                } catch (Throwable th) {
                    if (xf2VarH1 != null) {
                        try {
                            xf2VarH1.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e) {
                pd2.a(e.getMessage(), e);
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson.JSONAware
    public String toJSONString() {
        return td2.u(this, ig2$b.ReferenceDetection);
    }

    public static <T> T parseObject(InputStream inputStream, Charset charset, Type type, ParserConfig parserConfig, Feature... featureArr) throws IOException {
        return (T) parseObject(inputStream, charset, type, parserConfig, (ParseProcess) null, DEFAULT_PARSER_FEATURE, featureArr);
    }

    public static <T> T parseObject(InputStream inputStream, Charset charset, Type type, Feature... featureArr) throws IOException {
        if (inputStream == null) {
            return null;
        }
        xf2 xf2VarE1 = xf2.e1(inputStream, charset, createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            T t = (T) xf2VarE1.j0(type).readObject(xf2VarE1, null, null, 0L);
            if (t == null) {
                return t;
            }
            xf2VarE1.p0(t);
            return t;
        } catch (ae2 e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                cause = e;
            }
            pd2.a(e.getMessage(), cause);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0043  */
    public static <T> JSONObject parseObject(byte[] bArr, Feature... featureArr) {
        Map map;
        Throwable cause;
        if (bArr != null && bArr.length != 0) {
            xf2 xf2VarL1 = xf2.l1(bArr, createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, featureArr));
            for (Feature feature : featureArr) {
                if (feature == Feature.OrderedField) {
                    map = new LinkedHashMap();
                    xf2VarL1.u1(map, 0L);
                    JSONObject jSONObject = new JSONObject((Map<String, Object>) map);
                    xf2VarL1.p0(jSONObject);
                    return jSONObject;
                }
                try {
                } catch (ae2 e) {
                    cause = e.getCause();
                    if (cause == null) {
                        cause = e;
                    }
                    pd2.a(e.getMessage(), cause);
                }
                cause = e.getCause();
                if (cause == null) {
                    cause = e;
                }
                pd2.a(e.getMessage(), cause);
            }
            map = new HashMap();
            xf2VarL1.u1(map, 0L);
            JSONObject jSONObject2 = new JSONObject((Map<String, Object>) map);
            xf2VarL1.p0(jSONObject2);
            return jSONObject2;
        }
        return null;
    }

    public static <T> T parseObject(byte[] bArr, Type type, Feature... featureArr) {
        if (bArr == null) {
            return null;
        }
        xf2 xf2VarL1 = xf2.l1(bArr, createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            T t = (T) xf2VarL1.j0(type).readObject(xf2VarL1, null, null, 0L);
            if (t == null) {
                return t;
            }
            xf2VarL1.p0(t);
            return t;
        } catch (ae2 e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                cause = e;
            }
            pd2.a(e.getMessage(), cause);
            return null;
        }
    }

    public static xf2$c createReadContext(int i, Feature... featureArr) {
        return createReadContext(ce2.i(), i, featureArr);
    }

    public static <T> T parseObject(byte[] bArr, Type type, SerializeFilter serializeFilter, Feature... featureArr) {
        if (bArr == null) {
            return null;
        }
        xf2$c xf2_cCreateReadContext = createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, featureArr);
        xf2 xf2VarL1 = xf2.l1(bArr, xf2_cCreateReadContext);
        if (serializeFilter != null) {
            xf2_cCreateReadContext.a(serializeFilter);
        }
        try {
            T t = (T) xf2VarL1.j0(type).readObject(xf2VarL1, null, null, 0L);
            if (t == null) {
                return t;
            }
            xf2VarL1.p0(t);
            return t;
        } catch (ae2 e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                cause = e;
            }
            pd2.a(e.getMessage(), cause);
            return null;
        }
    }

    public static <T> T parseObject(byte[] bArr, int i, int i2, CharsetDecoder charsetDecoder, Type type, Feature... featureArr) {
        charsetDecoder.reset();
        int iMaxCharsPerByte = (int) (((double) i2) * ((double) charsetDecoder.maxCharsPerByte()));
        char[] andSet = CHARS_UPDATER.getAndSet(CACHE, null);
        if (andSet == null || andSet.length < iMaxCharsPerByte) {
            andSet = new char[iMaxCharsPerByte];
        }
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, i2);
            CharBuffer charBufferWrap = CharBuffer.wrap(andSet);
            IOUtils.decode(charsetDecoder, byteBufferWrap, charBufferWrap);
            xf2 xf2VarN1 = xf2.n1(andSet, 0, charBufferWrap.position(), createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, featureArr));
            T t = (T) xf2VarN1.r1(type);
            if (t != null) {
                xf2VarN1.p0(t);
            }
            if (andSet.length <= 65536) {
            }
            return t;
        } finally {
            if (andSet.length <= 65536) {
                CHARS_UPDATER.set(CACHE, andSet);
            }
        }
    }

    public static <T> T parseObject(byte[] bArr, int i, int i2, Charset charset, Type type, Feature... featureArr) {
        xf2 xf2VarK1 = xf2.k1(bArr, i, i2, charset, createReadContext(ce2.i(), DEFAULT_PARSER_FEATURE, featureArr));
        try {
            T t = (T) xf2VarK1.r1(type);
            if (t != null) {
                xf2VarK1.p0(t);
            }
            xf2VarK1.close();
            return t;
        } catch (Throwable th) {
            if (xf2VarK1 != null) {
                try {
                    xf2VarK1.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }
}
