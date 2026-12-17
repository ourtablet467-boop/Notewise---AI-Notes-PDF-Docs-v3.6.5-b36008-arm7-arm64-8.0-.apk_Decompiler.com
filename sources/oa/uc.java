package oa;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.IntCompanionObject;
import org.msgpack.core.MessagePack;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class uc {
    public static List a(int... iArr) {
        return iArr.length == 0 ? Collections.EMPTY_LIST : new yc.b(iArr, 0, iArr.length);
    }

    public static int b(long j11) {
        int i11 = (int) j11;
        tc.b.c(j11, "Out of range: %s", ((long) i11) == j11);
        return i11;
    }

    public static int c(byte b11, byte b12, byte b13, byte b14) {
        return (b11 << 24) | ((b12 & MessagePack.Code.EXT_TIMESTAMP) << 16) | ((b13 & MessagePack.Code.EXT_TIMESTAMP) << 8) | (b14 & MessagePack.Code.EXT_TIMESTAMP);
    }

    public static int d(long j11) {
        if (j11 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return j11 < -2147483648L ? IntCompanionObject.MIN_VALUE : (int) j11;
    }

    public static int[] e(Collection collection) {
        if (collection instanceof yc.b) {
            yc.b bVar = (yc.b) collection;
            return Arrays.copyOfRange(bVar.f46191b, bVar.f46192c, bVar.f46193d);
        }
        Object[] array = collection.toArray();
        int length = array.length;
        int[] iArr = new int[length];
        for (int i11 = 0; i11 < length; i11++) {
            Object obj = array[i11];
            obj.getClass();
            iArr[i11] = ((Number) obj).intValue();
        }
        return iArr;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000b  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Integer f(String str) {
        byte b11;
        Integer num;
        Long l11;
        Long lValueOf;
        Long lValueOf2;
        byte b12;
        str.getClass();
        if (str.isEmpty()) {
            l11 = 0;
            num = null;
        } else {
            int i11 = str.charAt(0) == '-' ? 1 : 0;
            if (i11 == str.length()) {
                l11 = 0;
                num = null;
            } else {
                int i12 = i11 + 1;
                char cCharAt = str.charAt(i11);
                if (cCharAt < 128) {
                    b11 = yc.c.f46194a[cCharAt];
                } else {
                    byte[] bArr = yc.c.f46194a;
                    b11 = -1;
                }
                if (b11 < 0 || b11 >= 10) {
                    num = null;
                    l11 = num;
                } else {
                    long j11 = -b11;
                    long j12 = 10;
                    long j13 = Long.MIN_VALUE / j12;
                    while (true) {
                        if (i12 < str.length()) {
                            int i13 = i12 + 1;
                            char cCharAt2 = str.charAt(i12);
                            if (cCharAt2 < 128) {
                                b12 = yc.c.f46194a[cCharAt2];
                            } else {
                                byte[] bArr2 = yc.c.f46194a;
                                b12 = -1;
                            }
                            if (b12 < 0 || b12 >= 10 || j11 < j13) {
                                num = null;
                            } else {
                                long j14 = j11 * j12;
                                num = null;
                                long j15 = b12;
                                if (j14 >= j15 - Long.MIN_VALUE) {
                                    j11 = j14 - j15;
                                    i12 = i13;
                                }
                            }
                        } else {
                            num = null;
                            if (i11 != 0) {
                                lValueOf2 = Long.valueOf(j11);
                            } else if (j11 != Long.MIN_VALUE) {
                                lValueOf = Long.valueOf(-j11);
                            }
                        }
                        l11 = num;
                    }
                }
            }
        }
        if (l11 != 0) {
            l11 = lValueOf;
            l11 = lValueOf2;
            if (l11.longValue() == l11.intValue()) {
                return Integer.valueOf(l11.intValue());
            }
        }
        l11 = lValueOf;
        l11 = lValueOf2;
        return num;
    }
}
