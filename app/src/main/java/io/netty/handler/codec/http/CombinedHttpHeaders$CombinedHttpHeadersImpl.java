package io.netty.handler.codec.http;

import io.netty.handler.codec.DefaultHeaders;
import io.netty.handler.codec.DefaultHeaders$NameValidator;
import io.netty.handler.codec.DefaultHeaders$ValueValidator;
import io.netty.handler.codec.Headers;
import io.netty.handler.codec.ValueConverter;
import io.netty.util.HashingStrategy;
import io.netty.util.internal.StringUtil;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map$Entry;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class CombinedHttpHeaders$CombinedHttpHeadersImpl extends DefaultHeaders<CharSequence, CharSequence, CombinedHttpHeaders$CombinedHttpHeadersImpl> {
    private static final int VALUE_LENGTH_ESTIMATE = 10;
    private CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper<CharSequence> charSequenceEscaper;
    private CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper<Object> objectEscaper;

    public CombinedHttpHeaders$CombinedHttpHeadersImpl(HashingStrategy<CharSequence> hashingStrategy, ValueConverter<CharSequence> valueConverter, DefaultHeaders$NameValidator<CharSequence> defaultHeaders$NameValidator, DefaultHeaders$ValueValidator<CharSequence> defaultHeaders$ValueValidator) {
        super(hashingStrategy, valueConverter, defaultHeaders$NameValidator, 16, defaultHeaders$ValueValidator);
    }

    public static /* synthetic */ ValueConverter access$000(CombinedHttpHeaders$CombinedHttpHeadersImpl combinedHttpHeaders$CombinedHttpHeadersImpl) {
        return combinedHttpHeaders$CombinedHttpHeadersImpl.valueConverter();
    }

    private CombinedHttpHeaders$CombinedHttpHeadersImpl addEscapedValue(CharSequence charSequence, CharSequence charSequence2) {
        CharSequence charSequence3 = get(charSequence);
        if (charSequence3 == null || cannotBeCombined(charSequence)) {
            super.add(charSequence, charSequence2);
            return this;
        }
        set(charSequence, commaSeparateEscapedValues(charSequence3, charSequence2));
        return this;
    }

    private static boolean cannotBeCombined(CharSequence charSequence) {
        return HttpHeaderNames.SET_COOKIE.contentEqualsIgnoreCase(charSequence);
    }

    private CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper<CharSequence> charSequenceEscaper() {
        CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper<CharSequence> combinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper = this.charSequenceEscaper;
        if (combinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper != null) {
            return combinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper;
        }
        CombinedHttpHeaders$CombinedHttpHeadersImpl$2 combinedHttpHeaders$CombinedHttpHeadersImpl$2 = new CombinedHttpHeaders$CombinedHttpHeadersImpl$2(this);
        this.charSequenceEscaper = combinedHttpHeaders$CombinedHttpHeadersImpl$2;
        return combinedHttpHeaders$CombinedHttpHeadersImpl$2;
    }

    private static <T> CharSequence commaSeparate(CharSequence charSequence, CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper<T> combinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper, Iterable<? extends T> iterable) {
        StringBuilder sb = iterable instanceof Collection ? new StringBuilder(((Collection) iterable).size() * 10) : new StringBuilder();
        Iterator<? extends T> it = iterable.iterator();
        if (it.hasNext()) {
            T next = it.next();
            while (it.hasNext()) {
                sb.append(combinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper.escape(charSequence, next));
                sb.append(StringUtil.COMMA);
                next = it.next();
            }
            sb.append(combinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper.escape(charSequence, next));
        }
        return sb;
    }

    private static CharSequence commaSeparateEscapedValues(CharSequence charSequence, CharSequence charSequence2) {
        StringBuilder sb = new StringBuilder(charSequence.length() + 1 + charSequence2.length());
        sb.append(charSequence);
        sb.append(StringUtil.COMMA);
        sb.append(charSequence2);
        return sb;
    }

    private CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper<Object> objectEscaper() {
        CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper<Object> combinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper = this.objectEscaper;
        if (combinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper != null) {
            return combinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper;
        }
        CombinedHttpHeaders$CombinedHttpHeadersImpl$1 combinedHttpHeaders$CombinedHttpHeadersImpl$1 = new CombinedHttpHeaders$CombinedHttpHeadersImpl$1(this);
        this.objectEscaper = combinedHttpHeaders$CombinedHttpHeadersImpl$1;
        return combinedHttpHeaders$CombinedHttpHeadersImpl$1;
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public CombinedHttpHeaders$CombinedHttpHeadersImpl add(Headers<? extends CharSequence, ? extends CharSequence, ?> headers) {
        if (headers == this) {
            xm5.a("can't add to itself.");
            return null;
        }
        if (!(headers instanceof CombinedHttpHeaders$CombinedHttpHeadersImpl)) {
            for (Map$Entry<? extends CharSequence, ? extends CharSequence> map$Entry : headers) {
                add(map$Entry.getKey(), map$Entry.getValue());
            }
        } else {
            if (isEmpty()) {
                addImpl(headers);
                return this;
            }
            for (Map$Entry<? extends CharSequence, ? extends CharSequence> map$Entry2 : headers) {
                addEscapedValue(map$Entry2.getKey(), map$Entry2.getValue());
            }
        }
        return this;
    }

    public CombinedHttpHeaders$CombinedHttpHeadersImpl addObject(CharSequence charSequence, Object obj) {
        return addEscapedValue(charSequence, commaSeparate(charSequence, objectEscaper(), obj));
    }

    public List<CharSequence> getAll(CharSequence charSequence) {
        List<CharSequence> all = super.getAll(charSequence);
        if (all.isEmpty() || cannotBeCombined(charSequence)) {
            return all;
        }
        if (all.size() == 1) {
            return StringUtil.unescapeCsvFields(all.get(0));
        }
        uk5.a("CombinedHttpHeaders should only have one value");
        return null;
    }

    public CombinedHttpHeaders$CombinedHttpHeadersImpl set(CharSequence charSequence, CharSequence... charSequenceArr) {
        set(charSequence, commaSeparate(charSequence, charSequenceEscaper(), charSequenceArr));
        return this;
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public CombinedHttpHeaders$CombinedHttpHeadersImpl setAll(Headers<? extends CharSequence, ? extends CharSequence, ?> headers) {
        if (headers == this) {
            return this;
        }
        Iterator<? extends CharSequence> it = headers.names().iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
        return add(headers);
    }

    public CombinedHttpHeaders$CombinedHttpHeadersImpl setObject(CharSequence charSequence, Object obj) {
        set(charSequence, commaSeparate(charSequence, objectEscaper(), obj));
        return this;
    }

    /* JADX INFO: renamed from: valueIterator, reason: avoid collision after fix types in other method */
    public Iterator<CharSequence> valueIterator2(CharSequence charSequence) {
        Iterator<CharSequence> itValueIterator = super.valueIterator(charSequence);
        if (!itValueIterator.hasNext() || cannotBeCombined(charSequence)) {
            return itValueIterator;
        }
        Iterator<CharSequence> it = StringUtil.unescapeCsvFields(itValueIterator.next()).iterator();
        if (!itValueIterator.hasNext()) {
            return it;
        }
        uk5.a("CombinedHttpHeaders should only have one value");
        return null;
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers set(Object obj, Iterable iterable) {
        return set((CharSequence) obj, (Iterable<? extends CharSequence>) iterable);
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers set(Object obj, Object[] objArr) {
        return set((CharSequence) obj, (CharSequence[]) objArr);
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public CombinedHttpHeaders$CombinedHttpHeadersImpl set(Headers<? extends CharSequence, ? extends CharSequence, ?> headers) {
        if (headers == this) {
            return this;
        }
        clear();
        return add(headers);
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers set(Headers headers) {
        return set((Headers<? extends CharSequence, ? extends CharSequence, ?>) headers);
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers setObject(Object obj, Object obj2) {
        return setObject((CharSequence) obj, obj2);
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers addObject(Object obj, Object obj2) {
        return addObject((CharSequence) obj, obj2);
    }

    public CombinedHttpHeaders$CombinedHttpHeadersImpl set(CharSequence charSequence, Iterable<? extends CharSequence> iterable) {
        set(charSequence, commaSeparate(charSequence, charSequenceEscaper(), iterable));
        return this;
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers setObject(Object obj, Object[] objArr) {
        return setObject((CharSequence) obj, objArr);
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers addObject(Object obj, Object[] objArr) {
        return addObject((CharSequence) obj, objArr);
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers setObject(Object obj, Iterable iterable) {
        return setObject((CharSequence) obj, (Iterable<?>) iterable);
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers addObject(Object obj, Iterable iterable) {
        return addObject((CharSequence) obj, (Iterable<?>) iterable);
    }

    public CombinedHttpHeaders$CombinedHttpHeadersImpl setObject(CharSequence charSequence, Object... objArr) {
        set(charSequence, commaSeparate(charSequence, objectEscaper(), objArr));
        return this;
    }

    public CombinedHttpHeaders$CombinedHttpHeadersImpl addObject(CharSequence charSequence, Iterable<?> iterable) {
        return addEscapedValue(charSequence, commaSeparate(charSequence, objectEscaper(), iterable));
    }

    public CombinedHttpHeaders$CombinedHttpHeadersImpl setObject(CharSequence charSequence, Iterable<?> iterable) {
        set(charSequence, commaSeparate(charSequence, objectEscaper(), iterable));
        return this;
    }

    public CombinedHttpHeaders$CombinedHttpHeadersImpl addObject(CharSequence charSequence, Object... objArr) {
        return addEscapedValue(charSequence, commaSeparate(charSequence, objectEscaper(), objArr));
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers setAll(Headers headers) {
        return setAll((Headers<? extends CharSequence, ? extends CharSequence, ?>) headers);
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ List getAll(Object obj) {
        return getAll((CharSequence) obj);
    }

    @Override // io.netty.handler.codec.DefaultHeaders
    public /* bridge */ /* synthetic */ Iterator<CharSequence> valueIterator(CharSequence charSequence) {
        return valueIterator2(charSequence);
    }

    private static <T> CharSequence commaSeparate(CharSequence charSequence, CombinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper<T> combinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper, T... tArr) {
        StringBuilder sb = new StringBuilder(tArr.length * 10);
        if (tArr.length > 0) {
            int length = tArr.length - 1;
            for (int i = 0; i < length; i++) {
                sb.append(combinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper.escape(charSequence, tArr[i]));
                sb.append(StringUtil.COMMA);
            }
            sb.append(combinedHttpHeaders$CombinedHttpHeadersImpl$CsvValueEscaper.escape(charSequence, tArr[length]));
        }
        return sb;
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers add(Object obj, Iterable iterable) {
        return add((CharSequence) obj, (Iterable<? extends CharSequence>) iterable);
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers add(Object obj, Object obj2) {
        return add((CharSequence) obj, (CharSequence) obj2);
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers add(Object obj, Object[] objArr) {
        return add((CharSequence) obj, (CharSequence[]) objArr);
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers add(Headers headers) {
        return add((Headers<? extends CharSequence, ? extends CharSequence, ?>) headers);
    }

    public CombinedHttpHeaders$CombinedHttpHeadersImpl add(CharSequence charSequence, CharSequence charSequence2) {
        return addEscapedValue(charSequence, charSequenceEscaper().escape(charSequence, charSequence2));
    }

    public CombinedHttpHeaders$CombinedHttpHeadersImpl add(CharSequence charSequence, CharSequence... charSequenceArr) {
        return addEscapedValue(charSequence, commaSeparate(charSequence, charSequenceEscaper(), charSequenceArr));
    }

    public CombinedHttpHeaders$CombinedHttpHeadersImpl add(CharSequence charSequence, Iterable<? extends CharSequence> iterable) {
        return addEscapedValue(charSequence, commaSeparate(charSequence, charSequenceEscaper(), iterable));
    }
}
