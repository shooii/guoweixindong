package com.tencent.liteav.videobase.frame;

import android.graphics.Bitmap;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.l;
import com.tencent.liteav.videobase.base.GLConstants$ColorRange;
import com.tencent.liteav.videobase.base.GLConstants$ColorSpace;
import com.tencent.liteav.videobase.base.GLConstants$PixelFormatType;
import com.tencent.liteav.videobase.base.GLConstants$a;
import com.tencent.liteav.videobase.utils.ConsumerChainTimestamp;
import com.tencent.liteav.videobase.utils.OpenGlUtils;
import com.tencent.liteav.videobase.utils.ProducerChainTimestamp;
import java.nio.ByteBuffer;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes3.dex */
@JNINamespace("liteav::video")
public class PixelFrame extends i {
    protected ByteBuffer mBuffer;
    private GLConstants$ColorRange mColorRange;
    private GLConstants$ColorSpace mColorSpace;
    protected ConsumerChainTimestamp mConsumerChainTimestamp;
    protected byte[] mData;
    protected Object mGLContext;
    protected int mHeight;
    private boolean mIsMirrorHorizontal;
    private boolean mIsMirrorVertical;
    private float[] mMatrix;
    protected FrameMetaData mMetaData;
    protected GLConstants$a mPixelBufferType;
    protected GLConstants$PixelFormatType mPixelFormatType;
    protected ProducerChainTimestamp mProducerChainTimestamp;
    private l mRotation;
    protected int mTextureId;
    private long mTimestamp;
    protected int mWidth;

    public PixelFrame(g<PixelFrame> gVar, int i, int i2, int i3, GLConstants$a gLConstants$a, GLConstants$PixelFormatType gLConstants$PixelFormatType) {
        super(gVar);
        this.mTimestamp = 0L;
        this.mWidth = -1;
        this.mHeight = -1;
        this.mColorRange = GLConstants$ColorRange.UNKNOWN;
        this.mColorSpace = GLConstants$ColorSpace.UNKNOWN;
        this.mRotation = l.NORMAL;
        this.mIsMirrorHorizontal = false;
        this.mIsMirrorVertical = false;
        this.mMatrix = null;
        this.mData = null;
        this.mBuffer = null;
        this.mTextureId = -1;
        this.mGLContext = null;
        this.mProducerChainTimestamp = new ProducerChainTimestamp();
        this.mConsumerChainTimestamp = new ConsumerChainTimestamp();
        this.mWidth = i;
        this.mHeight = i2;
        this.mPixelFormatType = gLConstants$PixelFormatType;
        this.mPixelBufferType = gLConstants$a;
        if (gLConstants$a == GLConstants$a.BYTE_ARRAY) {
            this.mData = com.tencent.liteav.videobase.utils.d.a(i3);
        } else {
            this.mBuffer = com.tencent.liteav.videobase.utils.d.b(i3);
        }
    }

    public static PixelFrame createFromBitmap(Bitmap bitmap) {
        try {
            int width = (bitmap.getWidth() / 2) * 2;
            int height = (bitmap.getHeight() / 2) * 2;
            if (width != 0 && height != 0 && (bitmap.getWidth() % 2 != 0 || bitmap.getHeight() % 2 != 0)) {
                bitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height);
            }
            ByteBuffer byteBufferB = com.tencent.liteav.videobase.utils.d.b(bitmap.getWidth() * 4 * bitmap.getHeight());
            if (byteBufferB == null) {
                return null;
            }
            bitmap.copyPixelsToBuffer(byteBufferB);
            byteBufferB.position(0);
            PixelFrame pixelFrame = new PixelFrame();
            pixelFrame.setBuffer(byteBufferB);
            pixelFrame.setWidth(bitmap.getWidth());
            pixelFrame.setHeight(bitmap.getHeight());
            pixelFrame.setPixelBufferType(GLConstants$a.BYTE_BUFFER);
            pixelFrame.setPixelFormatType(GLConstants$PixelFormatType.RGBA);
            return pixelFrame;
        } catch (Throwable th) {
            LiteavLog.e("PixelFrame", "create pixel frame from bitmap fail", th);
            return null;
        }
    }

    private int getColorRangeValue() {
        return this.mColorRange.getValue();
    }

    private int getColorSpaceValue() {
        return this.mColorSpace.getValue();
    }

    private int getPixelBufferTypeValue() {
        return this.mPixelBufferType.mValue;
    }

    private int getPixelFormatTypeValue() {
        return this.mPixelFormatType.getValue();
    }

    private int getRotationValue() {
        return this.mRotation.mValue;
    }

    public static void releasePixelFrames(Collection<PixelFrame> collection) {
        if (collection == null) {
            return;
        }
        for (PixelFrame pixelFrame : collection) {
            if (pixelFrame != null) {
                pixelFrame.release();
            }
        }
        collection.clear();
    }

    public void copy(PixelFrame pixelFrame) {
        this.mTimestamp = pixelFrame.mTimestamp;
        this.mWidth = pixelFrame.mWidth;
        this.mHeight = pixelFrame.mHeight;
        this.mPixelBufferType = pixelFrame.mPixelBufferType;
        this.mPixelFormatType = pixelFrame.mPixelFormatType;
        this.mRotation = pixelFrame.mRotation;
        this.mIsMirrorHorizontal = pixelFrame.mIsMirrorHorizontal;
        this.mIsMirrorVertical = pixelFrame.mIsMirrorVertical;
        if (pixelFrame.mMatrix != null) {
            this.mMatrix = new float[16];
            float[] matrix = pixelFrame.getMatrix();
            float[] fArr = this.mMatrix;
            System.arraycopy(matrix, 0, fArr, 0, fArr.length);
        }
        this.mMatrix = pixelFrame.mMatrix;
        this.mData = pixelFrame.mData;
        this.mBuffer = pixelFrame.mBuffer;
        this.mTextureId = pixelFrame.mTextureId;
        this.mGLContext = pixelFrame.mGLContext;
        this.mMetaData = pixelFrame.mMetaData;
        this.mConsumerChainTimestamp = pixelFrame.mConsumerChainTimestamp;
        this.mProducerChainTimestamp = pixelFrame.mProducerChainTimestamp;
        this.mColorSpace = pixelFrame.mColorSpace;
        this.mColorRange = pixelFrame.mColorRange;
    }

    public ByteBuffer getBuffer() {
        return this.mBuffer;
    }

    public GLConstants$ColorRange getColorRange() {
        return this.mColorRange;
    }

    public GLConstants$ColorSpace getColorSpace() {
        return this.mColorSpace;
    }

    public ConsumerChainTimestamp getConsumerChainTimestamp() {
        ConsumerChainTimestamp consumerChainTimestamp = this.mConsumerChainTimestamp;
        if (consumerChainTimestamp != null) {
            return consumerChainTimestamp;
        }
        ConsumerChainTimestamp consumerChainTimestamp2 = new ConsumerChainTimestamp();
        this.mConsumerChainTimestamp = consumerChainTimestamp2;
        return consumerChainTimestamp2;
    }

    public byte[] getData() {
        return this.mData;
    }

    public Object getGLContext() {
        return this.mGLContext;
    }

    public long getGLContextNativeHandle() {
        return OpenGlUtils.getGLContextNativeHandle(this.mGLContext);
    }

    public int getHeight() {
        return this.mHeight;
    }

    public float[] getMatrix() {
        return this.mMatrix;
    }

    public FrameMetaData getMetaData() {
        return this.mMetaData;
    }

    public GLConstants$a getPixelBufferType() {
        return this.mPixelBufferType;
    }

    public GLConstants$PixelFormatType getPixelFormatType() {
        return this.mPixelFormatType;
    }

    public ProducerChainTimestamp getProducerChainTimestamp() {
        ProducerChainTimestamp producerChainTimestamp = this.mProducerChainTimestamp;
        if (producerChainTimestamp != null) {
            return producerChainTimestamp;
        }
        ProducerChainTimestamp producerChainTimestamp2 = new ProducerChainTimestamp();
        this.mProducerChainTimestamp = producerChainTimestamp2;
        return producerChainTimestamp2;
    }

    public l getRotation() {
        return this.mRotation;
    }

    public int getTextureId() {
        return this.mTextureId;
    }

    public long getTimestamp() {
        return this.mTimestamp;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public boolean hasTransformParams() {
        return this.mRotation != l.NORMAL || this.mIsMirrorHorizontal || this.mIsMirrorVertical || this.mMatrix != null;
    }

    public boolean isFrameDataValid() {
        GLConstants$a gLConstants$a = this.mPixelBufferType;
        if (gLConstants$a == GLConstants$a.TEXTURE_2D && this.mTextureId == -1) {
            return false;
        }
        if (gLConstants$a == GLConstants$a.BYTE_BUFFER && this.mBuffer == null) {
            return false;
        }
        return (gLConstants$a == GLConstants$a.BYTE_ARRAY && this.mData == null) ? false : true;
    }

    public boolean isMirrorHorizontal() {
        return this.mIsMirrorHorizontal;
    }

    public boolean isMirrorVertical() {
        return this.mIsMirrorVertical;
    }

    public void postRotate(l lVar) {
        if (lVar == l.ROTATION_90 || lVar == l.ROTATION_270) {
            swapWidthHeight();
        }
        setRotation(l.a((this.mRotation.mValue + lVar.mValue) % 360));
    }

    @Override // com.tencent.liteav.videobase.frame.i
    public void release() {
        super.release();
    }

    public void reset() {
        this.mTimestamp = 0L;
        this.mRotation = l.NORMAL;
        this.mIsMirrorHorizontal = false;
        this.mIsMirrorVertical = false;
        this.mMatrix = null;
        this.mTextureId = -1;
        this.mGLContext = null;
        this.mMetaData = null;
        this.mProducerChainTimestamp = null;
        this.mConsumerChainTimestamp = null;
        this.mColorRange = GLConstants$ColorRange.UNKNOWN;
        this.mColorSpace = GLConstants$ColorSpace.UNKNOWN;
    }

    @Override // com.tencent.liteav.videobase.frame.i
    public int retain() {
        return super.retain();
    }

    public void setBuffer(ByteBuffer byteBuffer) {
        this.mBuffer = byteBuffer;
    }

    public void setColorRange(GLConstants$ColorRange gLConstants$ColorRange) {
        this.mColorRange = gLConstants$ColorRange;
    }

    public void setColorSpace(GLConstants$ColorSpace gLConstants$ColorSpace) {
        this.mColorSpace = gLConstants$ColorSpace;
    }

    public void setConsumerChainTimestamp(ConsumerChainTimestamp consumerChainTimestamp) {
        this.mConsumerChainTimestamp = consumerChainTimestamp;
    }

    public void setData(byte[] bArr) {
        this.mData = bArr;
    }

    public void setGLContext(Object obj) {
        this.mGLContext = obj;
    }

    public void setHeight(int i) {
        this.mHeight = i;
    }

    public void setMatrix(float[] fArr) {
        this.mMatrix = fArr;
    }

    public void setMetaData(FrameMetaData frameMetaData) {
        this.mMetaData = frameMetaData;
    }

    public void setMirrorHorizontal(boolean z) {
        this.mIsMirrorHorizontal = z;
    }

    public void setMirrorVertical(boolean z) {
        this.mIsMirrorVertical = z;
    }

    public void setPixelBufferType(GLConstants$a gLConstants$a) {
        this.mPixelBufferType = gLConstants$a;
    }

    public void setPixelFormatType(GLConstants$PixelFormatType gLConstants$PixelFormatType) {
        this.mPixelFormatType = gLConstants$PixelFormatType;
    }

    public void setProducerChainTimestamp(ProducerChainTimestamp producerChainTimestamp) {
        this.mProducerChainTimestamp = producerChainTimestamp;
    }

    public void setRotation(l lVar) {
        this.mRotation = lVar;
    }

    public void setTextureId(int i) {
        this.mTextureId = i;
    }

    public void setTimestamp(long j) {
        this.mTimestamp = j;
    }

    public void setWidth(int i) {
        this.mWidth = i;
    }

    public void swapWidthHeight() {
        int i = this.mWidth;
        this.mWidth = this.mHeight;
        this.mHeight = i;
    }

    public PixelFrame(PixelFrame pixelFrame) {
        super(null);
        this.mTimestamp = 0L;
        this.mWidth = -1;
        this.mHeight = -1;
        this.mColorRange = GLConstants$ColorRange.UNKNOWN;
        this.mColorSpace = GLConstants$ColorSpace.UNKNOWN;
        this.mRotation = l.NORMAL;
        this.mIsMirrorHorizontal = false;
        this.mIsMirrorVertical = false;
        this.mMatrix = null;
        this.mData = null;
        this.mBuffer = null;
        this.mTextureId = -1;
        this.mGLContext = null;
        this.mProducerChainTimestamp = new ProducerChainTimestamp();
        this.mConsumerChainTimestamp = new ConsumerChainTimestamp();
        copy(pixelFrame);
    }

    public PixelFrame(int i, int i2, int i3, int i4, int i5) {
        this(null, i, i2, i3, GLConstants$a.a(i4), GLConstants$PixelFormatType.a(i5));
    }

    public PixelFrame(g<PixelFrame> gVar, int i, int i2, GLConstants$a gLConstants$a, GLConstants$PixelFormatType gLConstants$PixelFormatType) {
        this(gVar, i, i2, gLConstants$PixelFormatType == GLConstants$PixelFormatType.RGBA ? i * i2 * 4 : ((i * i2) * 3) / 2, gLConstants$a, gLConstants$PixelFormatType);
    }

    public PixelFrame() {
        super(null);
        this.mTimestamp = 0L;
        this.mWidth = -1;
        this.mHeight = -1;
        this.mColorRange = GLConstants$ColorRange.UNKNOWN;
        this.mColorSpace = GLConstants$ColorSpace.UNKNOWN;
        this.mRotation = l.NORMAL;
        this.mIsMirrorHorizontal = false;
        this.mIsMirrorVertical = false;
        this.mMatrix = null;
        this.mData = null;
        this.mBuffer = null;
        this.mTextureId = -1;
        this.mGLContext = null;
        this.mProducerChainTimestamp = new ProducerChainTimestamp();
        this.mConsumerChainTimestamp = new ConsumerChainTimestamp();
    }

    public PixelFrame(g<? extends PixelFrame> gVar) {
        super(gVar);
        this.mTimestamp = 0L;
        this.mWidth = -1;
        this.mHeight = -1;
        this.mColorRange = GLConstants$ColorRange.UNKNOWN;
        this.mColorSpace = GLConstants$ColorSpace.UNKNOWN;
        this.mRotation = l.NORMAL;
        this.mIsMirrorHorizontal = false;
        this.mIsMirrorVertical = false;
        this.mMatrix = null;
        this.mData = null;
        this.mBuffer = null;
        this.mTextureId = -1;
        this.mGLContext = null;
        this.mProducerChainTimestamp = new ProducerChainTimestamp();
        this.mConsumerChainTimestamp = new ConsumerChainTimestamp();
    }
}
