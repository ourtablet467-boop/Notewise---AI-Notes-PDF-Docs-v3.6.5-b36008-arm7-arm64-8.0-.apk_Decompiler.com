package w60;

import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CodingErrorAction;
import org.msgpack.core.MessagePack;
import org.msgpack.core.MessageStringCodingException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends b implements v60.i {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final char[] f44061e = "0123456789ABCDEF".toCharArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f44062b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile String f44063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile CharacterCodingException f44064d;

    public a(String str) {
        this.f44063c = str;
        this.f44062b = str.getBytes(MessagePack.UTF8);
    }

    public static void F(StringBuilder sb2, String str) {
        sb2.append("\"");
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < ' ') {
                switch (cCharAt) {
                    case '\b':
                        sb2.append("\\b");
                        break;
                    case '\t':
                        sb2.append("\\t");
                        break;
                    case '\n':
                        sb2.append("\\n");
                        break;
                    case 11:
                    default:
                        I(cCharAt, sb2);
                        break;
                    case '\f':
                        sb2.append("\\f");
                        break;
                    case '\r':
                        sb2.append("\\r");
                        break;
                }
            } else if (cCharAt <= 127) {
                if (cCharAt == '\"') {
                    sb2.append("\\\"");
                } else if (cCharAt != '\\') {
                    sb2.append(cCharAt);
                } else {
                    sb2.append("\\\\");
                }
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                sb2.append(cCharAt);
            } else {
                I(cCharAt, sb2);
            }
        }
        sb2.append("\"");
    }

    public static void I(int i11, StringBuilder sb2) {
        sb2.append("\\u");
        char[] cArr = f44061e;
        sb2.append(cArr[(i11 >> 12) & 15]);
        sb2.append(cArr[(i11 >> 8) & 15]);
        sb2.append(cArr[(i11 >> 4) & 15]);
        sb2.append(cArr[i11 & 15]);
    }

    public final String G() {
        if (this.f44063c == null) {
            H();
        }
        if (this.f44064d == null) {
            return this.f44063c;
        }
        throw new MessageStringCodingException(this.f44064d);
    }

    public final void H() {
        synchronized (this.f44062b) {
            if (this.f44063c != null) {
                return;
            }
            try {
                CharsetDecoder charsetDecoderNewDecoder = MessagePack.UTF8.newDecoder();
                CodingErrorAction codingErrorAction = CodingErrorAction.REPORT;
                this.f44063c = charsetDecoderNewDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction).decode(ByteBuffer.wrap(this.f44062b).asReadOnlyBuffer()).toString();
            } catch (CharacterCodingException e10) {
                try {
                    CharsetDecoder charsetDecoderNewDecoder2 = MessagePack.UTF8.newDecoder();
                    CodingErrorAction codingErrorAction2 = CodingErrorAction.REPLACE;
                    this.f44063c = charsetDecoderNewDecoder2.onMalformedInput(codingErrorAction2).onUnmappableCharacter(codingErrorAction2).decode(ByteBuffer.wrap(this.f44062b).asReadOnlyBuffer()).toString();
                    this.f44064d = e10;
                } catch (CharacterCodingException e11) {
                    throw new MessageStringCodingException(e11);
                }
            }
        }
    }

    @Override // v60.i
    public final String b() {
        StringBuilder sb2 = new StringBuilder();
        F(sb2, toString());
        return sb2.toString();
    }

    public final String toString() {
        if (this.f44063c == null) {
            H();
        }
        return this.f44063c;
    }

    public a(byte[] bArr) {
        this.f44062b = bArr;
    }
}
