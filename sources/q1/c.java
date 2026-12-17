package q1;

import com.huawei.hms.network.embedded.c4;
import java.io.IOException;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36060a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36061b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f36062c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f36063d;

    public c(byte[] bArr, int i11, int i12) {
        this(-1L, bArr, i11, i12);
    }

    public static c a(long j11, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[g.E[4]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putInt((int) new long[]{j11}[0]);
        return new c(byteBufferWrap.array(), 4, 1);
    }

    public static c b(e eVar, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[g.E[5]]);
        byteBufferWrap.order(byteOrder);
        e eVar2 = new e[]{eVar}[0];
        byteBufferWrap.putInt((int) eVar2.f36068a);
        byteBufferWrap.putInt((int) eVar2.f36069b);
        return new c(byteBufferWrap.array(), 5, 1);
    }

    public static c c(int i11, ByteOrder byteOrder) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[g.E[3]]);
        byteBufferWrap.order(byteOrder);
        byteBufferWrap.putShort((short) new int[]{i11}[0]);
        return new c(byteBufferWrap.array(), 3, 1);
    }

    /* JADX WARN: Unreachable blocks removed: 6, instructions: 6 */
    public final double d(ByteOrder byteOrder) throws Throwable {
        Object objG = g(byteOrder);
        if (objG == null) {
            throw new NumberFormatException("NULL can't be converted to a double value");
        }
        if (objG instanceof String) {
            return Double.parseDouble((String) objG);
        }
        if (objG instanceof long[]) {
            long[] jArr = (long[]) objG;
            if (jArr.length == 1) {
                return jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objG instanceof int[]) {
            int[] iArr = (int[]) objG;
            if (iArr.length == 1) {
                return iArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (objG instanceof double[]) {
            double[] dArr = (double[]) objG;
            if (dArr.length == 1) {
                return dArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objG instanceof e[])) {
            throw new NumberFormatException("Couldn't find a double value");
        }
        e[] eVarArr = (e[]) objG;
        if (eVarArr.length != 1) {
            throw new NumberFormatException("There are more than one component");
        }
        e eVar = eVarArr[0];
        return eVar.f36068a / eVar.f36069b;
    }

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    public final int e(ByteOrder byteOrder) throws Throwable {
        Object objG = g(byteOrder);
        if (objG == null) {
            throw new NumberFormatException("NULL can't be converted to a integer value");
        }
        if (objG instanceof String) {
            return Integer.parseInt((String) objG);
        }
        if (objG instanceof long[]) {
            long[] jArr = (long[]) objG;
            if (jArr.length == 1) {
                return (int) jArr[0];
            }
            throw new NumberFormatException("There are more than one component");
        }
        if (!(objG instanceof int[])) {
            throw new NumberFormatException("Couldn't find a integer value");
        }
        int[] iArr = (int[]) objG;
        if (iArr.length == 1) {
            return iArr[0];
        }
        throw new NumberFormatException("There are more than one component");
    }

    public final String f(ByteOrder byteOrder) throws Throwable {
        Object objG = g(byteOrder);
        if (objG != null) {
            if (objG instanceof String) {
                return (String) objG;
            }
            StringBuilder sb2 = new StringBuilder();
            int i11 = 0;
            if (objG instanceof long[]) {
                long[] jArr = (long[]) objG;
                while (true) {
                    while (i11 < jArr.length) {
                        sb2.append(jArr[i11]);
                        i11++;
                        if (i11 != jArr.length) {
                            sb2.append(",");
                        }
                    }
                    return sb2.toString();
                }
            }
            if (objG instanceof int[]) {
                int[] iArr = (int[]) objG;
                while (true) {
                    while (i11 < iArr.length) {
                        sb2.append(iArr[i11]);
                        i11++;
                        if (i11 != iArr.length) {
                            sb2.append(",");
                        }
                    }
                    return sb2.toString();
                }
            }
            if (objG instanceof double[]) {
                double[] dArr = (double[]) objG;
                while (true) {
                    while (i11 < dArr.length) {
                        sb2.append(dArr[i11]);
                        i11++;
                        if (i11 != dArr.length) {
                            sb2.append(",");
                        }
                    }
                    return sb2.toString();
                }
            }
            if (objG instanceof e[]) {
                e[] eVarArr = (e[]) objG;
                while (true) {
                    while (i11 < eVarArr.length) {
                        sb2.append(eVarArr[i11].f36068a);
                        sb2.append(c4.f11942n);
                        sb2.append(eVarArr[i11].f36069b);
                        i11++;
                        if (i11 != eVarArr.length) {
                            sb2.append(",");
                        }
                    }
                    return sb2.toString();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r15v17, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v18, types: [java.io.Serializable, long[]] */
    /* JADX WARN: Type inference failed for: r15v19, types: [java.io.Serializable, q1.e[]] */
    /* JADX WARN: Type inference failed for: r15v20, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v21, types: [int[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v22, types: [java.io.Serializable, q1.e[]] */
    /* JADX WARN: Type inference failed for: r15v23, types: [double[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r15v24, types: [double[], java.io.Serializable] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final Serializable g(ByteOrder byteOrder) throws Throwable {
        b bVar;
        byte b11;
        byte[] bArr = this.f36063d;
        b bVar2 = null;
        try {
            bVar = new b(bArr);
            try {
                bVar.f36057c = byteOrder;
                int i11 = this.f36060a;
                int length = 0;
                int i12 = this.f36061b;
                switch (i11) {
                    case 1:
                    case 6:
                        if (bArr.length != 1 || (b11 = bArr[0]) < 0 || b11 > 1) {
                            String str = new String(bArr, g.N);
                            try {
                                bVar.close();
                                break;
                            } catch (IOException unused) {
                            }
                            return str;
                        }
                        String str2 = new String(new char[]{(char) (b11 + 48)});
                        try {
                            bVar.close();
                            break;
                        } catch (IOException unused2) {
                        }
                        return str2;
                    case 2:
                    case 7:
                        if (i12 >= g.F.length) {
                            int i13 = 0;
                            while (true) {
                                byte[] bArr2 = g.F;
                                if (i13 >= bArr2.length) {
                                    length = bArr2.length;
                                } else {
                                    if (bArr[i13] != bArr2[i13]) {
                                        break;
                                    }
                                    i13++;
                                }
                            }
                        }
                        StringBuilder sb2 = new StringBuilder();
                        while (length < i12) {
                            byte b12 = bArr[length];
                            if (b12 == 0) {
                                break;
                            }
                            if (b12 >= 32) {
                                sb2.append((char) b12);
                            } else {
                                sb2.append('?');
                            }
                            length++;
                        }
                        String string = sb2.toString();
                        try {
                            bVar.close();
                            break;
                        } catch (IOException unused3) {
                        }
                        return string;
                    case 3:
                        ?? r15 = new int[i12];
                        while (length < i12) {
                            r15[length] = bVar.readUnsignedShort();
                            length++;
                        }
                        try {
                            bVar.close();
                            break;
                        } catch (IOException unused4) {
                        }
                        return r15;
                    case 4:
                        ?? r16 = new long[i12];
                        while (length < i12) {
                            r16[length] = ((long) bVar.readInt()) & 4294967295L;
                            length++;
                        }
                        try {
                            bVar.close();
                            break;
                        } catch (IOException unused5) {
                        }
                        return r16;
                    case 5:
                        ?? r17 = new e[i12];
                        while (length < i12) {
                            r17[length] = new e(((long) bVar.readInt()) & 4294967295L, ((long) bVar.readInt()) & 4294967295L);
                            length++;
                        }
                        try {
                            bVar.close();
                            break;
                        } catch (IOException unused6) {
                        }
                        return r17;
                    case 8:
                        ?? r18 = new int[i12];
                        while (length < i12) {
                            r18[length] = bVar.readShort();
                            length++;
                        }
                        try {
                            bVar.close();
                            break;
                        } catch (IOException unused7) {
                        }
                        return r18;
                    case 9:
                        ?? r19 = new int[i12];
                        while (length < i12) {
                            r19[length] = bVar.readInt();
                            length++;
                        }
                        try {
                            bVar.close();
                            break;
                        } catch (IOException unused8) {
                        }
                        return r19;
                    case 10:
                        ?? r110 = new e[i12];
                        while (length < i12) {
                            r110[length] = new e(bVar.readInt(), bVar.readInt());
                            length++;
                        }
                        try {
                            bVar.close();
                            break;
                        } catch (IOException unused9) {
                        }
                        return r110;
                    case 11:
                        ?? r111 = new double[i12];
                        while (length < i12) {
                            r111[length] = bVar.readFloat();
                            length++;
                        }
                        try {
                            bVar.close();
                            break;
                        } catch (IOException unused10) {
                        }
                        return r111;
                    case 12:
                        ?? r112 = new double[i12];
                        while (length < i12) {
                            r112[length] = bVar.readDouble();
                            length++;
                        }
                        try {
                            bVar.close();
                            break;
                        } catch (IOException unused11) {
                        }
                        return r112;
                    default:
                        try {
                            bVar.close();
                            break;
                        } catch (IOException unused12) {
                        }
                        return null;
                }
            } catch (IOException unused13) {
                if (bVar != null) {
                    try {
                        bVar.close();
                    } catch (IOException unused14) {
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                bVar2 = bVar;
                if (bVar2 != null) {
                    try {
                        bVar2.close();
                    } catch (IOException unused15) {
                    }
                }
                throw th;
            }
        } catch (IOException unused16) {
            bVar = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(g.D[this.f36060a]);
        sb2.append(", data length:");
        return a2.b.g(this.f36063d.length, ")", sb2);
    }

    public c(long j11, byte[] bArr, int i11, int i12) {
        this.f36060a = i11;
        this.f36061b = i12;
        this.f36062c = j11;
        this.f36063d = bArr;
    }
}
