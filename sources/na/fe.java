package na;

import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class fe {
    public static List a(Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        List listAsList = Arrays.asList(objArr);
        Intrinsics.checkNotNullExpressionValue(listAsList, "asList(...)");
        return listAsList;
    }

    public static boolean b(Object[] objArr, Object[] objArr2) {
        if (objArr == objArr2) {
            return true;
        }
        if (objArr == null || objArr2 == null || objArr.length != objArr2.length) {
            return false;
        }
        int length = objArr.length;
        for (int i11 = 0; i11 < length; i11++) {
            Object obj = objArr[i11];
            Object obj2 = objArr2[i11];
            if (obj != obj2) {
                if (obj != null && obj2 != null) {
                    if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                        if (!b((Object[]) obj, (Object[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                        if (!Arrays.equals((byte[]) obj, (byte[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                        if (!Arrays.equals((short[]) obj, (short[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                        if (!Arrays.equals((int[]) obj, (int[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                        if (!Arrays.equals((long[]) obj, (long[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                        if (!Arrays.equals((float[]) obj, (float[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                        if (!Arrays.equals((double[]) obj, (double[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                        if (!Arrays.equals((char[]) obj, (char[]) obj2)) {
                            return false;
                        }
                    } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                        if (!Arrays.equals((boolean[]) obj, (boolean[]) obj2)) {
                            return false;
                        }
                    } else {
                        byte[] bArr = null;
                        if ((obj instanceof o40.o) && (obj2 instanceof o40.o)) {
                            byte[] bArr2 = ((o40.o) obj).f31506b;
                            byte[] bArr3 = ((o40.o) obj2).f31506b;
                            if (bArr2 == null) {
                                bArr2 = null;
                            }
                            if (!Arrays.equals(bArr2, bArr3 == null ? bArr : bArr3)) {
                                return false;
                            }
                        } else if ((obj instanceof o40.v) && (obj2 instanceof o40.v)) {
                            short[] sArr = ((o40.v) obj).f31516b;
                            short[] sArr2 = ((o40.v) obj2).f31516b;
                            if (sArr == null) {
                                sArr = null;
                            }
                            if (!Arrays.equals(sArr, sArr2 == null ? bArr : sArr2)) {
                                return false;
                            }
                        } else if ((obj instanceof o40.q) && (obj2 instanceof o40.q)) {
                            int[] iArr = ((o40.q) obj).f31509b;
                            int[] iArr2 = ((o40.q) obj2).f31509b;
                            if (iArr == null) {
                                iArr = null;
                            }
                            if (!Arrays.equals(iArr, iArr2 == null ? bArr : iArr2)) {
                                return false;
                            }
                        } else if ((obj instanceof o40.s) && (obj2 instanceof o40.s)) {
                            long[] jArr = ((o40.s) obj).f31512b;
                            long[] jArr2 = ((o40.s) obj2).f31512b;
                            if (jArr == null) {
                                jArr = null;
                            }
                            if (!Arrays.equals(jArr, jArr2 == null ? bArr : jArr2)) {
                                return false;
                            }
                        } else if (!Intrinsics.areEqual(obj, obj2)) {
                            return false;
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    public static void c(int i11, int i12, int i13, int[] iArr, int[] destination) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        System.arraycopy(iArr, i12, destination, i11, i13 - i12);
    }

    public static void d(int i11, int i12, int i13, Object[] objArr, Object[] destination) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        System.arraycopy(objArr, i12, destination, i11, i13 - i12);
    }

    public static void e(byte[] bArr, int i11, byte[] destination, int i12, int i13) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        System.arraycopy(bArr, i12, destination, i11, i13 - i12);
    }

    public static /* synthetic */ void f(int i11, int i12, int i13, Object[] objArr, Object[] objArr2) {
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if ((i13 & 8) != 0) {
            i12 = objArr.length;
        }
        d(0, i11, i12, objArr, objArr2);
    }

    public static byte[] g(byte[] bArr, int i11, int i12) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        i(i12, bArr.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i11, i12);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOfRange, "copyOfRange(...)");
        return bArrCopyOfRange;
    }

    public static Object[] h(int i11, int i12, Object[] objArr) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        i(i12, objArr.length);
        Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i11, i12);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOfRange, "copyOfRange(...)");
        return objArrCopyOfRange;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final void i(int i11, int i12) {
        if (i11 <= i12) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i11 + ") is greater than size (" + i12 + ").");
    }

    public static void j(Object[] objArr, Object obj, int i11, int i12) {
        Intrinsics.checkNotNullParameter(objArr, "<this>");
        Arrays.fill(objArr, i11, i12, obj);
    }

    public static byte[] l(byte[] bArr, byte[] elements) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(elements, "elements");
        int length = bArr.length;
        int length2 = elements.length;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
        System.arraycopy(elements, 0, bArrCopyOf, length, length2);
        Intrinsics.checkNotNull(bArrCopyOf);
        return bArrCopyOf;
    }
}
