package okhttp3.internal.http2;

/* JADX INFO: compiled from: r8-map-id-169cdfdd905709914693fe000b05c52c626cea2f31dd7d563f66bdedd6d7e576 */
/* JADX INFO: loaded from: D:\XYT\逆向比特灵动\extracted\classes4.dex */
public final class Huffman$Node {
    private final Huffman$Node[] children;
    private final int symbol;
    private final int terminalBitCount;

    public Huffman$Node(int i, int i2) {
        this.children = null;
        this.symbol = i;
        int i3 = i2 & 7;
        this.terminalBitCount = i3 == 0 ? 8 : i3;
    }

    public final Huffman$Node[] getChildren() {
        return this.children;
    }

    public final int getSymbol() {
        return this.symbol;
    }

    public final int getTerminalBitCount() {
        return this.terminalBitCount;
    }

    public Huffman$Node() {
        this.children = new Huffman$Node[256];
        this.symbol = 0;
        this.terminalBitCount = 0;
    }
}
