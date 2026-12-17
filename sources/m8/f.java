package m8;

import com.davidehrmann.vcdiff.util.VarInt$VarIntEndOfBufferException;
import com.davidehrmann.vcdiff.util.VarInt$VarIntParseException;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c70.a f28606f = c70.b.e(f.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IOException f28608b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ByteBuffer f28610d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ByteBuffer f28611e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short f28607a = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Integer f28609c = 0;

    public f(ByteBuffer byteBuffer) {
        this.f28610d = byteBuffer.duplicate();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Byte a() {
        if (this.f28607a != 0) {
            return null;
        }
        IOException iOException = this.f28608b;
        if (iOException != null) {
            throw iOException;
        }
        ByteBuffer byteBuffer = this.f28610d;
        if (byteBuffer.hasRemaining()) {
            return Byte.valueOf(byteBuffer.get());
        }
        this.f28607a = (short) -2;
        return null;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final Integer b(String str) {
        if (this.f28607a != 0) {
            return null;
        }
        IOException iOException = this.f28608b;
        if (iOException != null) {
            throw iOException;
        }
        ByteBuffer byteBuffer = this.f28610d;
        byteBuffer.mark();
        try {
            return Integer.valueOf(n8.a.b(byteBuffer));
        } catch (VarInt$VarIntEndOfBufferException unused) {
            byteBuffer.reset();
            this.f28607a = (short) -2;
            return null;
        } catch (VarInt$VarIntParseException unused2) {
            byteBuffer.reset();
            IOException iOException2 = new IOException(df.f.l("Expected ", str, "; found invalid variable-length integer"));
            this.f28608b = iOException2;
            throw iOException2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public final d c(long j11, byte b11, String str, String str2) {
        Integer numB = b("source segment length");
        if (numB != null) {
            if (numB.intValue() > j11) {
                IOException iOException = new IOException(String.format("Source segment length (%d) is larger than %s (%d)", numB, str2, Long.valueOf(j11)));
                this.f28608b = iOException;
                throw iOException;
            }
            Integer numB2 = b("source segment position");
            if (numB2 != null) {
                if (numB2.intValue() >= j11 && numB.intValue() > 0) {
                    IOException iOException2 = new IOException(String.format("Source segment position (%d) is past %s (%d)", numB2, str, Long.valueOf(j11)));
                    this.f28608b = iOException2;
                    throw iOException2;
                }
                if (numB.intValue() + numB2.intValue() <= j11) {
                    return new d(numB.intValue(), numB2.intValue(), b11);
                }
                IOException iOException3 = new IOException("Source segment end position ({}) is past {} ({})");
                this.f28608b = iOException3;
                throw iOException3;
            }
        }
        return null;
    }
}
