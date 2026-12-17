package ma;

import com.google.android.gms.internal.mlkit_vision_digital_ink_common.zzck;
import com.google.android.gms.internal.mlkit_vision_digital_ink_common.zzcq;
import java.io.Serializable;
import java.io.StringWriter;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import kv.zBv.URuwyANFoMYWXf;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class n1 extends g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n1 f28829b = new n1(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28830a;

    public /* synthetic */ n1(int i11) {
        this.f28830a = i11;
    }

    public static final b0 d(k2 k2Var, int i11) {
        int i12 = i11 - 1;
        if (i12 == 5) {
            return new e0(k2Var.S0());
        }
        if (i12 == 6) {
            return new e0(new v0(k2Var.S0()));
        }
        if (i12 == 7) {
            return new e0(Boolean.valueOf(k2Var.a1()));
        }
        if (i12 != 8) {
            throw new IllegalStateException("Unexpected token: ".concat(t0.c(i11)));
        }
        k2Var.X0();
        return c0.f28715b;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // ma.g0
    public final Object a(k2 k2Var) {
        b0 a0Var;
        b0 a0Var2;
        switch (this.f28830a) {
            case 0:
                int iB1 = k2Var.b1();
                int i11 = iB1 - 1;
                if (i11 == 0) {
                    k2Var.T0();
                    a0Var = new a0();
                } else if (i11 != 2) {
                    a0Var = null;
                } else {
                    k2Var.U0();
                    a0Var = new d0();
                }
                if (a0Var == null) {
                    return d(k2Var, iB1);
                }
                ArrayDeque arrayDeque = new ArrayDeque();
                while (true) {
                    if (k2Var.Z0()) {
                        String strK0 = a0Var instanceof d0 ? k2Var.K0() : null;
                        int iB2 = k2Var.b1();
                        int i12 = iB2 - 1;
                        if (i12 == 0) {
                            k2Var.T0();
                            a0Var2 = new a0();
                        } else if (i12 != 2) {
                            a0Var2 = null;
                        } else {
                            k2Var.U0();
                            a0Var2 = new d0();
                        }
                        b0 b0VarD = a0Var2 == null ? d(k2Var, iB2) : a0Var2;
                        if (a0Var instanceof a0) {
                            ((a0) a0Var).f28673b.add(b0VarD);
                        } else {
                            ((d0) a0Var).f28728b.put(strK0, b0VarD);
                        }
                        if (a0Var2 != null) {
                            arrayDeque.addLast(a0Var);
                            a0Var = b0VarD;
                        }
                    } else {
                        if (a0Var instanceof a0) {
                            k2Var.V0();
                        } else {
                            k2Var.W0();
                        }
                        if (arrayDeque.isEmpty()) {
                            return a0Var;
                        }
                        a0Var = (b0) arrayDeque.removeLast();
                    }
                }
                break;
            case 1:
                if (k2Var.b1() != 9) {
                    return Double.valueOf(k2Var.I());
                }
                k2Var.X0();
                return null;
            case 2:
                if (k2Var.b1() != 9) {
                    return Float.valueOf((float) k2Var.I());
                }
                k2Var.X0();
                return null;
            case 3:
                k2Var.Y0();
                return null;
            case 4:
                ArrayList arrayList = new ArrayList();
                k2Var.T0();
                while (k2Var.Z0()) {
                    try {
                        arrayList.add(Integer.valueOf(k2Var.w0()));
                    } catch (NumberFormatException e10) {
                        throw new zzcq(e10);
                    }
                }
                k2Var.V0();
                int size = arrayList.size();
                AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
                for (int i13 = 0; i13 < size; i13++) {
                    atomicIntegerArray.set(i13, ((Integer) arrayList.get(i13)).intValue());
                }
                return atomicIntegerArray;
            case 5:
                if (k2Var.b1() == 9) {
                    k2Var.X0();
                    return null;
                }
                try {
                    return Long.valueOf(k2Var.x0());
                } catch (NumberFormatException e11) {
                    throw new zzcq(e11);
                }
            case 6:
                if (k2Var.b1() == 9) {
                    k2Var.X0();
                    return null;
                }
                String strS0 = k2Var.S0();
                if (strS0.length() == 1) {
                    return Character.valueOf(strS0.charAt(0));
                }
                throw new zzcq(k2.a.W("Expecting character, got: ", strS0, "; at ", k2Var.g1(true)));
            case 7:
                int iB3 = k2Var.b1();
                if (iB3 != 9) {
                    return iB3 == 8 ? Boolean.toString(k2Var.a1()) : k2Var.S0();
                }
                k2Var.X0();
                return null;
            case 8:
                if (k2Var.b1() == 9) {
                    k2Var.X0();
                    return null;
                }
                String strS1 = k2Var.S0();
                try {
                    return t0.g(strS1);
                } catch (NumberFormatException e12) {
                    throw new zzcq(k2.a.W("Failed parsing '", strS1, "' as BigDecimal; at path ", k2Var.g1(true)), e12);
                }
            case 9:
                if (k2Var.b1() == 9) {
                    k2Var.X0();
                    return null;
                }
                String strS2 = k2Var.S0();
                try {
                    t0.x(strS2);
                    return new BigInteger(strS2);
                } catch (NumberFormatException e13) {
                    throw new zzcq(k2.a.W("Failed parsing '", strS2, "' as BigInteger; at path ", k2Var.g1(true)), e13);
                }
            case 10:
                if (k2Var.b1() != 9) {
                    return new v0(k2Var.S0());
                }
                k2Var.X0();
                return null;
            case 11:
                if (k2Var.b1() != 9) {
                    return new StringBuilder(k2Var.S0());
                }
                k2Var.X0();
                return null;
            case 12:
                throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?\nSee https://github.com/google/gson/blob/main/Troubleshooting.md#java-lang-class-unsupported");
            case 13:
                if (k2Var.b1() != 9) {
                    return new StringBuffer(k2Var.S0());
                }
                k2Var.X0();
                return null;
            case 14:
                if (k2Var.b1() == 9) {
                    k2Var.X0();
                } else {
                    String strS3 = k2Var.S0();
                    if (!strS3.equals("null")) {
                        return new URL(strS3);
                    }
                }
                return null;
            case 15:
                if (k2Var.b1() == 9) {
                    k2Var.X0();
                    return null;
                }
                try {
                    String strS4 = k2Var.S0();
                    if (strS4.equals("null")) {
                        return null;
                    }
                    return new URI(strS4);
                } catch (URISyntaxException e14) {
                    throw new zzck(e14);
                }
            case 16:
                if (k2Var.b1() != 9) {
                    return InetAddress.getByName(k2Var.S0());
                }
                k2Var.X0();
                return null;
            case 17:
                if (k2Var.b1() == 9) {
                    k2Var.X0();
                    return null;
                }
                String strS5 = k2Var.S0();
                try {
                    return UUID.fromString(strS5);
                } catch (IllegalArgumentException e15) {
                    throw new zzcq(k2.a.W("Failed parsing '", strS5, "' as UUID; at path ", k2Var.g1(true)), e15);
                }
            case 18:
                String strS6 = k2Var.S0();
                try {
                    return Currency.getInstance(strS6);
                } catch (IllegalArgumentException e16) {
                    throw new zzcq(k2.a.W("Failed parsing '", strS6, "' as Currency; at path ", k2Var.g1(true)), e16);
                }
            case 19:
                if (k2Var.b1() == 9) {
                    k2Var.X0();
                    return null;
                }
                k2Var.U0();
                int i14 = 0;
                int i15 = 0;
                int i16 = 0;
                int i17 = 0;
                int i18 = 0;
                int i19 = 0;
                while (k2Var.b1() != 4) {
                    String strK1 = k2Var.K0();
                    int iW0 = k2Var.w0();
                    switch (strK1.hashCode()) {
                        case -1181204563:
                            if (strK1.equals("dayOfMonth")) {
                                i16 = iW0;
                            }
                            break;
                        case -1074026988:
                            if (strK1.equals("minute")) {
                                i18 = iW0;
                            }
                            break;
                        case -906279820:
                            if (strK1.equals("second")) {
                                i19 = iW0;
                            }
                            break;
                        case 3704893:
                            if (strK1.equals("year")) {
                                i14 = iW0;
                            }
                            break;
                        case 104080000:
                            if (strK1.equals("month")) {
                                i15 = iW0;
                            }
                            break;
                        case 985252545:
                            if (strK1.equals("hourOfDay")) {
                                i17 = iW0;
                            }
                            break;
                    }
                }
                k2Var.W0();
                return new GregorianCalendar(i14, i15, i16, i17, i18, i19);
            case 20:
                if (k2Var.b1() == 9) {
                    k2Var.X0();
                    return null;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(k2Var.S0(), "_");
                String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
                if (strNextToken2 == null && strNextToken3 == null) {
                    return new Locale(strNextToken);
                }
                return strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
            case 21:
                BitSet bitSet = new BitSet();
                k2Var.T0();
                int iB4 = k2Var.b1();
                int i21 = 0;
                while (true) {
                    if (iB4 == 2) {
                        k2Var.V0();
                        return bitSet;
                    }
                    int i22 = iB4 - 1;
                    if (i22 == 5 || i22 == 6) {
                        int iW1 = k2Var.w0();
                        if (iW1 != 0) {
                            if (iW1 != 1) {
                                throw new zzcq("Invalid bitset value " + iW1 + ", expected 0 or 1; at path " + k2Var.g1(true));
                            }
                            bitSet.set(i21);
                        } else {
                            continue;
                        }
                    } else {
                        if (i22 != 7) {
                            throw new zzcq(k2.a.W("Invalid bitset value type: ", t0.c(iB4), "; at path ", k2Var.g1(false)));
                        }
                        if (k2Var.a1()) {
                            bitSet.set(i21);
                        }
                    }
                    i21++;
                    iB4 = k2Var.b1();
                }
                break;
            case 22:
                int iB5 = k2Var.b1();
                if (iB5 != 9) {
                    return iB5 == 6 ? Boolean.valueOf(Boolean.parseBoolean(k2Var.S0())) : Boolean.valueOf(k2Var.a1());
                }
                k2Var.X0();
                return null;
            case 23:
                if (k2Var.b1() != 9) {
                    return Boolean.valueOf(k2Var.S0());
                }
                k2Var.X0();
                return null;
            case 24:
                if (k2Var.b1() == 9) {
                    k2Var.X0();
                    return null;
                }
                try {
                    int iW2 = k2Var.w0();
                    if (iW2 <= 255 && iW2 >= -128) {
                        return Byte.valueOf((byte) iW2);
                    }
                    throw new zzcq("Lossy conversion from " + iW2 + " to byte; at path " + k2Var.g1(true));
                } catch (NumberFormatException e17) {
                    throw new zzcq(e17);
                }
            case 25:
                if (k2Var.b1() == 9) {
                    k2Var.X0();
                    return null;
                }
                try {
                    int iW3 = k2Var.w0();
                    if (iW3 <= 65535 && iW3 >= -32768) {
                        return Short.valueOf((short) iW3);
                    }
                    throw new zzcq("Lossy conversion from " + iW3 + " to short; at path " + k2Var.g1(true));
                } catch (NumberFormatException e18) {
                    throw new zzcq(e18);
                }
            case 26:
                if (k2Var.b1() == 9) {
                    k2Var.X0();
                    return null;
                }
                try {
                    return Integer.valueOf(k2Var.w0());
                } catch (NumberFormatException e19) {
                    throw new zzcq(e19);
                }
            case 27:
                try {
                    return new AtomicInteger(k2Var.w0());
                } catch (NumberFormatException e21) {
                    throw new zzcq(e21);
                }
            default:
                return new AtomicBoolean(k2Var.a1());
        }
    }

    public String toString() {
        switch (this.f28830a) {
            case 3:
                return "AnonymousOrNonStaticLocalClassAdapter";
            default:
                return super.toString();
        }
    }

    public static void c(l2 l2Var, b0 b0Var) {
        StringWriter stringWriter = l2Var.f28802b;
        if (b0Var == null || (b0Var instanceof c0)) {
            if (l2Var.f28810j != null) {
                l2Var.A();
            }
            l2Var.u();
            stringWriter.write("null");
            return;
        }
        if (b0Var instanceof e0) {
            e0 e0Var = (e0) b0Var;
            Serializable serializable = e0Var.f28732b;
            if (!(serializable instanceof Number)) {
                if (serializable instanceof Boolean) {
                    boolean zBooleanValue = ((Boolean) serializable).booleanValue();
                    l2Var.A();
                    l2Var.u();
                    stringWriter.write(true != zBooleanValue ? "false" : "true");
                    return;
                }
                String strB = e0Var.b();
                if (strB != null) {
                    l2Var.A();
                    l2Var.u();
                    l2Var.z(strB);
                    return;
                } else {
                    if (l2Var.f28810j != null) {
                        l2Var.A();
                    }
                    l2Var.u();
                    stringWriter.write("null");
                    return;
                }
            }
            Number numberA = e0Var.a();
            l2Var.A();
            String string = numberA.toString();
            Class<?> cls = numberA.getClass();
            if (cls != Integer.class && cls != Long.class && cls != Byte.class && cls != Short.class && cls != BigDecimal.class && cls != BigInteger.class && cls != AtomicInteger.class && cls != AtomicLong.class) {
                if (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN")) {
                    if (l2Var.f28809i != 1) {
                        throw new IllegalArgumentException("Numeric values must be finite, but was ".concat(string));
                    }
                } else if (cls != Float.class && cls != Double.class && !l2.k.matcher(string).matches()) {
                    throw new IllegalArgumentException(k2.a.W("String created by ", String.valueOf(cls), " is not a valid JSON number: ", string));
                }
            }
            l2Var.u();
            stringWriter.append((CharSequence) string);
            return;
        }
        if (b0Var instanceof a0) {
            l2Var.A();
            l2Var.u();
            int i11 = l2Var.f28804d;
            int[] iArr = l2Var.f28803c;
            if (i11 == iArr.length) {
                l2Var.f28803c = Arrays.copyOf(iArr, i11 + i11);
            }
            int[] iArr2 = l2Var.f28803c;
            int i12 = l2Var.f28804d;
            l2Var.f28804d = i12 + 1;
            iArr2[i12] = 1;
            stringWriter.write(91);
            ArrayList arrayList = ((a0) b0Var).f28673b;
            int size = arrayList.size();
            int i13 = 0;
            while (i13 < size) {
                Object obj = arrayList.get(i13);
                i13++;
                c(l2Var, (b0) obj);
            }
            l2Var.t(1, 2, ']');
            return;
        }
        if (!(b0Var instanceof d0)) {
            throw new IllegalArgumentException(URuwyANFoMYWXf.iVOtFHnuEpccFgX.concat(String.valueOf(b0Var.getClass())));
        }
        l2Var.A();
        l2Var.u();
        int i14 = l2Var.f28804d;
        int[] iArr3 = l2Var.f28803c;
        if (i14 == iArr3.length) {
            l2Var.f28803c = Arrays.copyOf(iArr3, i14 + i14);
        }
        int[] iArr4 = l2Var.f28803c;
        int i15 = l2Var.f28804d;
        l2Var.f28804d = i15 + 1;
        iArr4[i15] = 3;
        stringWriter.write(123);
        Iterator it = ((y0) ((d0) b0Var).f28728b.entrySet()).iterator();
        while (((x0) it).hasNext()) {
            z0 z0VarB = ((x0) it).a();
            String str = (String) z0VarB.getKey();
            Objects.requireNonNull(str, "name == null");
            if (l2Var.f28810j != null) {
                throw new IllegalStateException("Already wrote a name, expecting a value.");
            }
            int iS = l2Var.s();
            if (iS != 3 && iS != 5) {
                throw new IllegalStateException("Please begin an object before writing a name.");
            }
            l2Var.f28810j = str;
            c(l2Var, (b0) z0VarB.getValue());
        }
        l2Var.t(3, 5, '}');
    }
}
