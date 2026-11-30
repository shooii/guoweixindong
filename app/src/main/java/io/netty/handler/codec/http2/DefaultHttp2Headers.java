package io.netty.handler.codec.http2;

import io.netty.handler.codec.CharSequenceValueConverter;
import io.netty.handler.codec.DefaultHeaders;
import io.netty.handler.codec.DefaultHeaders$HeaderEntry;
import io.netty.handler.codec.DefaultHeaders$NameValidator;
import io.netty.handler.codec.DefaultHeaders$ValueValidator;
import io.netty.handler.codec.Headers;
import io.netty.util.AsciiString;
import io.netty.util.ByteProcessor;
import io.netty.util.internal.PlatformDependent;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class DefaultHttp2Headers extends DefaultHeaders<CharSequence, CharSequence, Http2Headers> implements Http2Headers {
    private DefaultHeaders$HeaderEntry<CharSequence, CharSequence> firstNonPseudo;
    private static final ByteProcessor HTTP2_NAME_VALIDATOR_PROCESSOR = new DefaultHttp2Headers$1();
    static final DefaultHeaders$NameValidator<CharSequence> HTTP2_NAME_VALIDATOR = new DefaultHttp2Headers$2();
    private static final DefaultHeaders$ValueValidator<CharSequence> VALUE_VALIDATOR = new DefaultHttp2Headers$3();

    public DefaultHttp2Headers(boolean z, boolean z2, int i) {
        super(AsciiString.CASE_SENSITIVE_HASHER, CharSequenceValueConverter.INSTANCE, z ? HTTP2_NAME_VALIDATOR : DefaultHeaders$NameValidator.NOT_NULL, i, z2 ? VALUE_VALIDATOR : DefaultHeaders$ValueValidator.NO_VALIDATION);
        this.firstNonPseudo = this.head;
    }

    public static /* synthetic */ ByteProcessor access$000() {
        return HTTP2_NAME_VALIDATOR_PROCESSOR;
    }

    public static /* synthetic */ DefaultHeaders$HeaderEntry access$100(DefaultHttp2Headers defaultHttp2Headers) {
        return defaultHttp2Headers.firstNonPseudo;
    }

    public static /* synthetic */ DefaultHeaders$HeaderEntry access$102(DefaultHttp2Headers defaultHttp2Headers, DefaultHeaders$HeaderEntry defaultHeaders$HeaderEntry) {
        defaultHttp2Headers.firstNonPseudo = defaultHeaders$HeaderEntry;
        return defaultHeaders$HeaderEntry;
    }

    public static /* synthetic */ DefaultHeaders$HeaderEntry access$200(DefaultHttp2Headers defaultHttp2Headers) {
        return defaultHttp2Headers.head;
    }

    public static /* synthetic */ DefaultHeaders$HeaderEntry access$300(DefaultHttp2Headers defaultHttp2Headers) {
        return defaultHttp2Headers.head;
    }

    public static /* synthetic */ DefaultHeaders$HeaderEntry access$400(DefaultHttp2Headers defaultHttp2Headers) {
        return defaultHttp2Headers.head;
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public CharSequence authority() {
        return get(Http2Headers$PseudoHeaderName.AUTHORITY.value());
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public Http2Headers clear() {
        this.firstNonPseudo = this.head;
        return (Http2Headers) super.clear();
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public boolean contains(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        return contains(charSequence, charSequence2, z ? AsciiString.CASE_INSENSITIVE_HASHER : AsciiString.CASE_SENSITIVE_HASHER);
    }

    @Override // io.netty.handler.codec.DefaultHeaders
    public boolean equals(Object obj) {
        return (obj instanceof Http2Headers) && equals((Http2Headers) obj, AsciiString.CASE_SENSITIVE_HASHER);
    }

    @Override // io.netty.handler.codec.DefaultHeaders
    public int hashCode() {
        return hashCode(AsciiString.CASE_SENSITIVE_HASHER);
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public CharSequence method() {
        return get(Http2Headers$PseudoHeaderName.METHOD.value());
    }

    /* JADX INFO: renamed from: newHeaderEntry, reason: avoid collision after fix types in other method */
    public final DefaultHeaders$HeaderEntry<CharSequence, CharSequence> newHeaderEntry2(int i, CharSequence charSequence, CharSequence charSequence2, DefaultHeaders$HeaderEntry<CharSequence, CharSequence> defaultHeaders$HeaderEntry) {
        return new DefaultHttp2Headers$Http2HeaderEntry(this, i, charSequence, charSequence2, defaultHeaders$HeaderEntry);
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public CharSequence path() {
        return get(Http2Headers$PseudoHeaderName.PATH.value());
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public CharSequence scheme() {
        return get(Http2Headers$PseudoHeaderName.SCHEME.value());
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public CharSequence status() {
        return get(Http2Headers$PseudoHeaderName.STATUS.value());
    }

    /* JADX INFO: renamed from: validateName, reason: avoid collision after fix types in other method */
    public void validateName2(DefaultHeaders$NameValidator<CharSequence> defaultHeaders$NameValidator, boolean z, CharSequence charSequence) {
        super.validateName(defaultHeaders$NameValidator, z, charSequence);
        if (nameValidator() == HTTP2_NAME_VALIDATOR && z && Http2Headers$PseudoHeaderName.hasPseudoHeaderFormat(charSequence) && contains(charSequence)) {
            PlatformDependent.throwException(Http2Exception.connectionError(Http2Error.PROTOCOL_ERROR, "Duplicate HTTP/2 pseudo-header '%s' encountered.", charSequence));
        }
    }

    @Override // io.netty.handler.codec.DefaultHeaders
    public /* bridge */ /* synthetic */ void validateValue(DefaultHeaders$ValueValidator<CharSequence> defaultHeaders$ValueValidator, CharSequence charSequence, CharSequence charSequence2) {
        validateValue2(defaultHeaders$ValueValidator, charSequence, charSequence2);
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public /* bridge */ /* synthetic */ Iterator valueIterator(CharSequence charSequence) {
        return super.valueIterator(charSequence);
    }

    /* JADX INFO: renamed from: validateValue, reason: avoid collision after fix types in other method */
    public void validateValue2(DefaultHeaders$ValueValidator<CharSequence> defaultHeaders$ValueValidator, CharSequence charSequence, CharSequence charSequence2) {
        super.validateValue(defaultHeaders$ValueValidator, charSequence, charSequence2);
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ Headers clear() {
        return clear();
    }

    @Override // io.netty.handler.codec.DefaultHeaders
    public /* bridge */ /* synthetic */ DefaultHeaders$HeaderEntry<CharSequence, CharSequence> newHeaderEntry(int i, CharSequence charSequence, CharSequence charSequence2, DefaultHeaders$HeaderEntry<CharSequence, CharSequence> defaultHeaders$HeaderEntry) {
        return newHeaderEntry2(i, charSequence, charSequence2, defaultHeaders$HeaderEntry);
    }

    /* JADX INFO: renamed from: contains, reason: avoid collision after fix types in other method */
    public boolean contains2(CharSequence charSequence, CharSequence charSequence2) {
        return contains(charSequence, charSequence2, false);
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public Http2Headers authority(CharSequence charSequence) {
        set(Http2Headers$PseudoHeaderName.AUTHORITY.value(), charSequence);
        return this;
    }

    @Override // io.netty.handler.codec.DefaultHeaders, io.netty.handler.codec.Headers
    public /* bridge */ /* synthetic */ boolean contains(CharSequence charSequence, CharSequence charSequence2) {
        return contains2(charSequence, charSequence2);
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public Http2Headers method(CharSequence charSequence) {
        set(Http2Headers$PseudoHeaderName.METHOD.value(), charSequence);
        return this;
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public Http2Headers path(CharSequence charSequence) {
        set(Http2Headers$PseudoHeaderName.PATH.value(), charSequence);
        return this;
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public Http2Headers scheme(CharSequence charSequence) {
        set(Http2Headers$PseudoHeaderName.SCHEME.value(), charSequence);
        return this;
    }

    @Override // io.netty.handler.codec.http2.Http2Headers
    public Http2Headers status(CharSequence charSequence) {
        set(Http2Headers$PseudoHeaderName.STATUS.value(), charSequence);
        return this;
    }

    public DefaultHttp2Headers(boolean z) {
        super(AsciiString.CASE_SENSITIVE_HASHER, CharSequenceValueConverter.INSTANCE, z ? HTTP2_NAME_VALIDATOR : DefaultHeaders$NameValidator.NOT_NULL);
        this.firstNonPseudo = this.head;
    }

    public DefaultHttp2Headers(boolean z, int i) {
        super(AsciiString.CASE_SENSITIVE_HASHER, CharSequenceValueConverter.INSTANCE, z ? HTTP2_NAME_VALIDATOR : DefaultHeaders$NameValidator.NOT_NULL, i);
        this.firstNonPseudo = this.head;
    }

    public DefaultHttp2Headers() {
        this(true);
    }

    @Override // io.netty.handler.codec.DefaultHeaders
    public /* bridge */ /* synthetic */ void validateName(DefaultHeaders$NameValidator<CharSequence> defaultHeaders$NameValidator, boolean z, CharSequence charSequence) {
        validateName2(defaultHeaders$NameValidator, z, charSequence);
    }
}
