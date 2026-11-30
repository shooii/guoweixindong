package io.netty.handler.codec.http;

import defpackage.qg2;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.compression.Brotli;
import io.netty.handler.codec.compression.BrotliOptions;
import io.netty.handler.codec.compression.CompressionOptions;
import io.netty.handler.codec.compression.DeflateOptions;
import io.netty.handler.codec.compression.GzipOptions;
import io.netty.handler.codec.compression.StandardCompressionOptions;
import io.netty.handler.codec.compression.ZlibCodecFactory;
import io.netty.handler.codec.compression.ZlibWrapper;
import io.netty.handler.codec.compression.Zstd;
import io.netty.handler.codec.compression.ZstdOptions;
import io.netty.util.internal.ObjectUtil;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public class HttpContentCompressor extends HttpContentEncoder {
    private final BrotliOptions brotliOptions;
    private final int compressionLevel;
    private final int contentSizeThreshold;
    private ChannelHandlerContext ctx;
    private final DeflateOptions deflateOptions;
    private final Map<String, CompressionEncoderFactory> factories;
    private final GzipOptions gzipOptions;
    private final int memLevel;
    private final boolean supportsCompressionOptions;
    private final int windowBits;
    private final ZstdOptions zstdOptions;

    public HttpContentCompressor(int i, CompressionOptions... compressionOptionsArr) {
        BrotliOptions brotliOptionsBrotli;
        GzipOptions gzipOptionsGzip;
        DeflateOptions deflateOptionsDeflate;
        ZstdOptions zstdOptionsZstd;
        this.contentSizeThreshold = ObjectUtil.checkPositiveOrZero(i, "contentSizeThreshold");
        if (compressionOptionsArr == null || compressionOptionsArr.length == 0) {
            brotliOptionsBrotli = Brotli.isAvailable() ? StandardCompressionOptions.brotli() : null;
            gzipOptionsGzip = StandardCompressionOptions.gzip();
            deflateOptionsDeflate = StandardCompressionOptions.deflate();
            zstdOptionsZstd = Zstd.isAvailable() ? StandardCompressionOptions.zstd() : null;
        } else {
            ObjectUtil.deepCheckNotNull("compressionOptions", compressionOptionsArr);
            brotliOptionsBrotli = null;
            gzipOptionsGzip = null;
            deflateOptionsDeflate = null;
            zstdOptionsZstd = null;
            for (CompressionOptions compressionOptions : compressionOptionsArr) {
                if (Brotli.isAvailable() && (compressionOptions instanceof BrotliOptions)) {
                    brotliOptionsBrotli = (BrotliOptions) compressionOptions;
                } else if (compressionOptions instanceof GzipOptions) {
                    gzipOptionsGzip = (GzipOptions) compressionOptions;
                } else if (compressionOptions instanceof DeflateOptions) {
                    deflateOptionsDeflate = (DeflateOptions) compressionOptions;
                } else {
                    if (!(compressionOptions instanceof ZstdOptions)) {
                        qg2.a("Unsupported ", CompressionOptions.class.getSimpleName(), ": ", compressionOptions);
                        throw null;
                    }
                    zstdOptionsZstd = (ZstdOptions) compressionOptions;
                }
            }
        }
        this.gzipOptions = gzipOptionsGzip;
        this.deflateOptions = deflateOptionsDeflate;
        this.brotliOptions = brotliOptionsBrotli;
        this.zstdOptions = zstdOptionsZstd;
        HashMap map = new HashMap();
        this.factories = map;
        if (gzipOptionsGzip != null) {
            map.put("gzip", new HttpContentCompressor$GzipEncoderFactory(this, null));
        }
        if (deflateOptionsDeflate != null) {
            map.put("deflate", new HttpContentCompressor$DeflateEncoderFactory(this, null));
        }
        if (Brotli.isAvailable() && brotliOptionsBrotli != null) {
            map.put("br", new HttpContentCompressor$BrEncoderFactory(this, null));
        }
        if (zstdOptionsZstd != null) {
            map.put("zstd", new HttpContentCompressor$ZstdEncoderFactory(this, null));
        }
        this.compressionLevel = -1;
        this.windowBits = -1;
        this.memLevel = -1;
        this.supportsCompressionOptions = true;
    }

    public static /* synthetic */ GzipOptions access$400(HttpContentCompressor httpContentCompressor) {
        return httpContentCompressor.gzipOptions;
    }

    public static /* synthetic */ DeflateOptions access$500(HttpContentCompressor httpContentCompressor) {
        return httpContentCompressor.deflateOptions;
    }

    public static /* synthetic */ BrotliOptions access$600(HttpContentCompressor httpContentCompressor) {
        return httpContentCompressor.brotliOptions;
    }

    public static /* synthetic */ ZstdOptions access$700(HttpContentCompressor httpContentCompressor) {
        return httpContentCompressor.zstdOptions;
    }

    @Override // io.netty.handler.codec.http.HttpContentEncoder
    public HttpContentEncoder$Result beginEncode(HttpResponse httpResponse, String str) throws Exception {
        String str2;
        if ((this.contentSizeThreshold > 0 && (httpResponse instanceof HttpContent) && ((HttpContent) httpResponse).content().readableBytes() < this.contentSizeThreshold) || httpResponse.headers().get(HttpHeaderNames.CONTENT_ENCODING) != null) {
            return null;
        }
        if (this.supportsCompressionOptions) {
            String strDetermineEncoding = determineEncoding(str);
            if (strDetermineEncoding == null) {
                return null;
            }
            CompressionEncoderFactory compressionEncoderFactory = this.factories.get(strDetermineEncoding);
            if (compressionEncoderFactory != null) {
                return new HttpContentEncoder$Result(strDetermineEncoding, new EmbeddedChannel(this.ctx.channel().id(), this.ctx.channel().metadata().hasDisconnect(), this.ctx.channel().config(), new ChannelHandler[]{compressionEncoderFactory.createEncoder()}));
            }
            nv3.a();
            return null;
        }
        ZlibWrapper zlibWrapperDetermineWrapper = determineWrapper(str);
        if (zlibWrapperDetermineWrapper == null) {
            return null;
        }
        int i = HttpContentCompressor$1.$SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[zlibWrapperDetermineWrapper.ordinal()];
        if (i == 1) {
            str2 = "gzip";
        } else {
            if (i != 2) {
                nv3.a();
                return null;
            }
            str2 = "deflate";
        }
        return new HttpContentEncoder$Result(str2, new EmbeddedChannel(this.ctx.channel().id(), this.ctx.channel().metadata().hasDisconnect(), this.ctx.channel().config(), new ChannelHandler[]{ZlibCodecFactory.newZlibEncoder(zlibWrapperDetermineWrapper, this.compressionLevel, this.windowBits, this.memLevel)}));
    }

    public String determineEncoding(String str) {
        float f;
        float f2 = -1.0f;
        float f3 = -1.0f;
        float f4 = -1.0f;
        float f5 = -1.0f;
        float f6 = -1.0f;
        for (String str2 : str.split(",")) {
            int iIndexOf = str2.indexOf(61);
            if (iIndexOf != -1) {
                try {
                    f = Float.parseFloat(str2.substring(iIndexOf + 1));
                } catch (NumberFormatException unused) {
                    f = 0.0f;
                }
            } else {
                f = 1.0f;
            }
            if (str2.contains("*")) {
                f6 = f;
            } else if (str2.contains("br") && f > f2) {
                f2 = f;
            } else if (str2.contains("zstd") && f > f3) {
                f3 = f;
            } else if (str2.contains("gzip") && f > f4) {
                f4 = f;
            } else if (str2.contains("deflate") && f > f5) {
                f5 = f;
            }
        }
        if (f2 > 0.0f || f3 > 0.0f || f4 > 0.0f || f5 > 0.0f) {
            if (f2 != -1.0f && f2 >= f3 && this.brotliOptions != null) {
                return "br";
            }
            if (f3 != -1.0f && f3 >= f4 && this.zstdOptions != null) {
                return "zstd";
            }
            if (f4 != -1.0f && f4 >= f5 && this.gzipOptions != null) {
                return "gzip";
            }
            if (f5 != -1.0f && this.deflateOptions != null) {
                return "deflate";
            }
        }
        if (f6 <= 0.0f) {
            return null;
        }
        if (f2 == -1.0f && this.brotliOptions != null) {
            return "br";
        }
        if (f3 == -1.0f && this.zstdOptions != null) {
            return "zstd";
        }
        if (f4 == -1.0f && this.gzipOptions != null) {
            return "gzip";
        }
        if (f5 != -1.0f || this.deflateOptions == null) {
            return null;
        }
        return "deflate";
    }

    @Deprecated
    public ZlibWrapper determineWrapper(String str) {
        String[] strArrSplit = str.split(",");
        int length = strArrSplit.length;
        int i = 0;
        float f = -1.0f;
        float f2 = -1.0f;
        float f3 = -1.0f;
        while (true) {
            float f4 = 0.0f;
            if (i >= length) {
                break;
            }
            String str2 = strArrSplit[i];
            int iIndexOf = str2.indexOf(61);
            if (iIndexOf != -1) {
                try {
                    f4 = Float.parseFloat(str2.substring(iIndexOf + 1));
                } catch (NumberFormatException unused) {
                }
            } else {
                f4 = 1.0f;
            }
            if (str2.contains("*")) {
                f3 = f4;
            } else if (str2.contains("gzip") && f4 > f) {
                f = f4;
            } else if (str2.contains("deflate") && f4 > f2) {
                f2 = f4;
            }
            i++;
        }
        if (f > 0.0f || f2 > 0.0f) {
            return f >= f2 ? ZlibWrapper.GZIP : ZlibWrapper.ZLIB;
        }
        if (f3 <= 0.0f) {
            return null;
        }
        if (f == -1.0f) {
            return ZlibWrapper.GZIP;
        }
        if (f2 == -1.0f) {
            return ZlibWrapper.ZLIB;
        }
        return null;
    }

    public void handlerAdded(ChannelHandlerContext channelHandlerContext) throws Exception {
        this.ctx = channelHandlerContext;
    }

    @Deprecated
    public HttpContentCompressor(int i) {
        this(i, 15, 8, 0);
    }

    @Deprecated
    public HttpContentCompressor(int i, int i2, int i3) {
        this(i, i2, i3, 0);
    }

    @Deprecated
    public HttpContentCompressor(int i, int i2, int i3, int i4) {
        this.compressionLevel = ObjectUtil.checkInRange(i, 0, 9, "compressionLevel");
        this.windowBits = ObjectUtil.checkInRange(i2, 9, 15, "windowBits");
        this.memLevel = ObjectUtil.checkInRange(i3, 1, 9, "memLevel");
        this.contentSizeThreshold = ObjectUtil.checkPositiveOrZero(i4, "contentSizeThreshold");
        this.brotliOptions = null;
        this.gzipOptions = null;
        this.deflateOptions = null;
        this.zstdOptions = null;
        this.factories = null;
        this.supportsCompressionOptions = false;
    }

    public HttpContentCompressor(CompressionOptions... compressionOptionsArr) {
        this(0, compressionOptionsArr);
    }

    public HttpContentCompressor() {
        this(6);
    }
}
