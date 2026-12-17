package f00;

import h00.a3;
import h00.q3;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.security.cert.Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class i implements j, x0, i1, u0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f18781c = new i(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f18782d = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18783b;

    public /* synthetic */ i(int i11) {
        this.f18783b = i11;
    }

    @Override // f00.u0
    public String a(Object obj) {
        return (String) obj;
    }

    @Override // f00.j
    public OutputStream b(a3 a3Var) {
        switch (this.f18783b) {
            case 0:
                return a3Var;
            default:
                return new GZIPOutputStream(a3Var);
        }
    }

    @Override // f00.i1
    public boolean c(Object obj) {
        switch (this.f18783b) {
            case 6:
                ((n0) obj).getClass();
                break;
            case 7:
                ((q0) obj).getClass();
                break;
            default:
                ((d1) obj).getClass();
                break;
        }
        return true;
    }

    @Override // f00.i1
    public int d(Object obj) {
        switch (this.f18783b) {
            case 6:
                ((n0) obj).getClass();
                return 5;
            case 7:
                ((i00.h) ((q0) obj)).getClass();
                try {
                    Class.forName("android.app.Application", false, i00.h.class.getClassLoader());
                    return 8;
                } catch (Exception unused) {
                    return 3;
                }
            default:
                ((d1) obj).getClass();
                return 5;
        }
    }

    @Override // f00.j
    public String e() {
        switch (this.f18783b) {
            case 0:
                return sl.c.IDENTITY_NAME_SPACE;
            default:
                return "gzip";
        }
    }

    @Override // f00.x0
    public Object g(byte[] bArr) {
        int i11;
        byte b11;
        switch (this.f18783b) {
            case 1:
                int i12 = 0;
                while (true) {
                    if (i12 >= bArr.length) {
                        return new String(bArr, 0);
                    }
                    byte b12 = bArr[i12];
                    if (b12 < 32 || b12 >= 126 || (b12 == 37 && i12 + 2 < bArr.length)) {
                        break;
                    }
                    i12++;
                }
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length);
                int i13 = 0;
                while (i13 < bArr.length) {
                    if (bArr[i13] == 37 && i13 + 2 < bArr.length) {
                        try {
                            byteBufferAllocate.put((byte) Integer.parseInt(new String(bArr, i13 + 1, 2, tc.j.f40214a), 16));
                            i13 += 3;
                        } catch (NumberFormatException unused) {
                            byteBufferAllocate.put(bArr[i13]);
                            i13++;
                        }
                    }
                    byteBufferAllocate.put(bArr[i13]);
                    i13++;
                }
                return new String(byteBufferAllocate.array(), 0, byteBufferAllocate.position(), tc.j.f40215b);
            default:
                char c8 = 0;
                if (bArr.length == 1 && bArr[0] == 48) {
                    return k1.f18814e;
                }
                int length = bArr.length;
                if (length != 1) {
                    if (length == 2 && (b11 = bArr[0]) >= 48 && b11 <= 57) {
                        i11 = (b11 - 48) * 10;
                        c8 = 1;
                    }
                    return k1.f18816g.g("Unknown code ".concat(new String(bArr, tc.j.f40214a)));
                }
                i11 = 0;
                byte b13 = bArr[c8];
                if (b13 >= 48 && b13 <= 57) {
                    int i14 = (b13 - 48) + i11;
                    List list = k1.f18813d;
                    if (i14 < list.size()) {
                        return (k1) list.get(i14);
                    }
                }
                return k1.f18816g.g("Unknown code ".concat(new String(bArr, tc.j.f40214a)));
        }
    }

    @Override // f00.j
    public InputStream h(q3 q3Var) {
        switch (this.f18783b) {
            case 0:
                return q3Var;
            default:
                return new GZIPInputStream(q3Var);
        }
    }

    public String toString() {
        switch (this.f18783b) {
            case 5:
                return "internal:health-check-consumer-listener";
            default:
                return super.toString();
        }
    }

    public i(SSLSession sSLSession) {
        this.f18783b = 4;
        sSLSession.getCipherSuite();
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        if (localCertificates != null) {
            Certificate certificate = localCertificates[0];
        }
        try {
            Certificate[] peerCertificates = sSLSession.getPeerCertificates();
            if (peerCertificates != null) {
                Certificate certificate2 = peerCertificates[0];
            }
        } catch (SSLPeerUnverifiedException e10) {
            b0.f18737d.log(Level.FINE, "Peer cert not available for peerHost=" + sSLSession.getPeerHost(), (Throwable) e10);
        }
    }

    @Override // f00.x0
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public byte[] mo275a(Object obj) {
        switch (this.f18783b) {
            case 1:
                byte[] bytes = ((String) obj).getBytes(tc.j.f40215b);
                int i11 = 0;
                while (true) {
                    if (i11 >= bytes.length) {
                        return bytes;
                    }
                    byte b11 = bytes[i11];
                    if (b11 < 32 || b11 >= 126 || b11 == 37) {
                        byte[] bArr = new byte[((bytes.length - i11) * 3) + i11];
                        if (i11 != 0) {
                            System.arraycopy(bytes, 0, bArr, 0, i11);
                        }
                        int i12 = i11;
                        while (i11 < bytes.length) {
                            byte b12 = bytes[i11];
                            if (b12 < 32 || b12 >= 126 || b12 == 37) {
                                bArr[i12] = 37;
                                byte[] bArr2 = f18782d;
                                bArr[i12 + 1] = bArr2[(b12 >> 4) & 15];
                                bArr[i12 + 2] = bArr2[b12 & 15];
                                i12 += 3;
                            } else {
                                bArr[i12] = b12;
                                i12++;
                            }
                            i11++;
                        }
                        return Arrays.copyOf(bArr, i12);
                    }
                    i11++;
                }
                break;
            default:
                return ((k1) obj).f18825a.f18810c;
        }
    }

    @Override // f00.u0
    public Object f(String str) {
        return str;
    }
}
