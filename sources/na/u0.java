package na;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class u0 {
    /* JADX WARN: Code duplicated, block: B:25:0x006d A[PHI: r5
      0x006d: PHI (r5v2 int) = (r5v1 int), (r5v4 int) binds: [B:19:0x0057, B:23:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x007f A[LOOP:0: B:14:0x0040->B:31:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:37:0x007a A[SYNTHETIC] */
    public static final o40.p a(String str) {
        int i11;
        int i12;
        int i13;
        Intrinsics.checkNotNullParameter(str, "<this>");
        t0.a(10);
        int length = str.length();
        if (length != 0) {
            int i14 = 0;
            char cCharAt = str.charAt(0);
            if (Intrinsics.compare((int) cCharAt, 48) < 0) {
                i11 = 1;
                if (length == 1 || cCharAt != '+') {
                }
            } else {
                i11 = 0;
            }
            int iDivideUnsigned = 119304647;
            while (i11 < length) {
                int iDigit = Character.digit((int) str.charAt(i11), 10);
                if (iDigit >= 0) {
                    if (Integer.compareUnsigned(i14, iDivideUnsigned) <= 0) {
                        i12 = i14 * 10;
                        i13 = iDigit + i12;
                        if (Integer.compareUnsigned(i13, i12) < 0) {
                            i11++;
                            i14 = i13;
                        }
                    } else if (iDivideUnsigned == 119304647) {
                        iDivideUnsigned = Integer.divideUnsigned(-1, 10);
                        if (Integer.compareUnsigned(i14, iDivideUnsigned) <= 0) {
                            i12 = i14 * 10;
                            i13 = iDigit + i12;
                            if (Integer.compareUnsigned(i13, i12) < 0) {
                                i11++;
                                i14 = i13;
                            }
                        }
                    }
                }
            }
            return new o40.p(i14);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0031 A[PHI: r2
      0x0031: PHI (r2v2 int) = (r2v1 int), (r2v6 int) binds: [B:6:0x0024, B:10:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x003c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX WARN: Code duplicated, block: B:24:0x005e A[PHI: r9
      0x005e: PHI (r9v2 long) = (r9v1 long), (r9v5 long) binds: [B:18:0x004b, B:22:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:28:0x0070 A[LOOP:0: B:13:0x003a->B:28:0x0070, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x006d A[SYNTHETIC] */
    public static final o40.r b(String str) {
        long j11;
        long j12;
        long jDivideUnsigned;
        int iDigit;
        long j13;
        long j14;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(str, "<this>");
        t0.a(10);
        int length = str.length();
        if (length != 0) {
            int i11 = 0;
            char cCharAt = str.charAt(0);
            if (Intrinsics.compare((int) cCharAt, 48) >= 0) {
                j11 = 10;
                j12 = 0;
                jDivideUnsigned = 512409557603043100L;
                while (i11 < length) {
                    iDigit = Character.digit((int) str.charAt(i11), 10);
                    if (iDigit >= 0) {
                        if (Long.compareUnsigned(j12, jDivideUnsigned) <= 0) {
                            j13 = j12 * j11;
                            j14 = (((long) iDigit) & 4294967295L) + j13;
                            if (Long.compareUnsigned(j14, j13) < 0) {
                                i11++;
                                j12 = j14;
                            }
                        } else if (jDivideUnsigned == 512409557603043100L) {
                            jDivideUnsigned = Long.divideUnsigned(-1L, j11);
                            if (Long.compareUnsigned(j12, jDivideUnsigned) > 0) {
                                j13 = j12 * j11;
                                j14 = (((long) iDigit) & 4294967295L) + j13;
                                if (Long.compareUnsigned(j14, j13) < 0) {
                                    i11++;
                                    j12 = j14;
                                }
                            }
                        }
                    }
                }
                return new o40.r(j12);
            }
            i11 = 1;
            if (length != 1 && cCharAt == '+') {
                j11 = 10;
                j12 = 0;
                jDivideUnsigned = 512409557603043100L;
                while (i11 < length) {
                    iDigit = Character.digit((int) str.charAt(i11), 10);
                    if (iDigit >= 0) {
                        if (Long.compareUnsigned(j12, jDivideUnsigned) <= 0) {
                            j13 = j12 * j11;
                            j14 = (((long) iDigit) & 4294967295L) + j13;
                            if (Long.compareUnsigned(j14, j13) < 0) {
                                i11++;
                                j12 = j14;
                            }
                        } else if (jDivideUnsigned == 512409557603043100L) {
                            jDivideUnsigned = Long.divideUnsigned(-1L, j11);
                            if (Long.compareUnsigned(j12, jDivideUnsigned) > 0) {
                                j13 = j12 * j11;
                                j14 = (((long) iDigit) & 4294967295L) + j13;
                                if (Long.compareUnsigned(j14, j13) < 0) {
                                    i11++;
                                    j12 = j14;
                                }
                            }
                        }
                    }
                }
                return new o40.r(j12);
            }
        }
        return null;
    }
}
