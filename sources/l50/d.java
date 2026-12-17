package l50;

import kotlin.jvm.internal.Intrinsics;
import la.r9;
import na.la;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d {
    public static final long a(long j11, long j12) {
        if (j11 != 4611686018427387903L && j11 != -4611686018427387903L) {
            return (j12 == 4611686018427387903L || j12 == -4611686018427387903L) ? j12 : r9.c(j11 + j12, -4611686018427387903L, 4611686018427387903L);
        }
        if ((-4611686018427387903L >= j12 || j12 >= 4611686018427387903L) && (j12 ^ j11) < 0) {
            return 9223372036854759646L;
        }
        return j11;
    }

    public static final long b(long j11) {
        long j12 = (j11 << 1) + 1;
        b.f27100c.getClass();
        int i11 = c.f27105a;
        return j12;
    }

    public static final long c(long j11) {
        a aVar = b.f27100c;
        long j12 = j11 << 1;
        int i11 = c.f27105a;
        return j12;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x016f  */
    /* JADX WARN: Code duplicated, block: B:109:0x0194 A[LOOP:7: B:108:0x0192->B:109:0x0194, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:141:0x0232  */
    /* JADX WARN: Code duplicated, block: B:144:0x023c  */
    /* JADX WARN: Code duplicated, block: B:146:0x0240  */
    /* JADX WARN: Code duplicated, block: B:148:0x0244  */
    /* JADX WARN: Code duplicated, block: B:150:0x0248  */
    /* JADX WARN: Code duplicated, block: B:151:0x024a  */
    /* JADX WARN: Code duplicated, block: B:152:0x024d  */
    /* JADX WARN: Code duplicated, block: B:153:0x0250  */
    /* JADX WARN: Code duplicated, block: B:154:0x0253  */
    /* JADX WARN: Code duplicated, block: B:156:0x0257  */
    /* JADX WARN: Code duplicated, block: B:164:0x026c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:165:0x026e  */
    /* JADX WARN: Code duplicated, block: B:168:0x027c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:169:0x027e  */
    /* JADX WARN: Code duplicated, block: B:171:0x0291  */
    /* JADX WARN: Code duplicated, block: B:211:0x02ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x0276 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x02a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x029f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x018d A[EDGE_INSN: B:237:0x018d->B:107:0x018d BREAK  A[LOOP:6: B:100:0x016b->B:106:0x017d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0078  */
    /* JADX WARN: Code duplicated, block: B:89:0x0128  */
    /* JADX WARN: Code duplicated, block: B:91:0x0138  */
    /* JADX WARN: Code duplicated, block: B:98:0x0157 A[LOOP:5: B:97:0x0155->B:98:0x0157, LOOP_END] */
    public static long d(String str) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        long j11;
        int i17;
        char cCharAt;
        e eVar;
        long jA;
        int i18;
        int iMin;
        int i19;
        int i21;
        int i22;
        int iMin2;
        int i23;
        int i24;
        int i25;
        double d11;
        char cCharAt2;
        char cCharAt3;
        int i26;
        char cCharAt4;
        char cCharAt5;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The string is empty");
        }
        char cCharAt6 = str.charAt(0);
        char c8 = '-';
        char c11 = '+';
        if (cCharAt6 != '+') {
            i12 = cCharAt6 != '-' ? 0 : 1;
            i11 = i12;
        } else {
            i11 = 0;
            i12 = 1;
        }
        if (str.length() <= i12) {
            throw new IllegalArgumentException("No components");
        }
        if (str.charAt(i12) != 'P') {
            throw new IllegalArgumentException("");
        }
        int i27 = i12 + 1;
        if (i27 == str.length()) {
            throw new IllegalArgumentException("");
        }
        boolean z5 = false;
        e eVar2 = null;
        long jB = 0;
        long jRound = 0;
        while (i27 < str.length()) {
            char cCharAt7 = str.charAt(i27);
            if (cCharAt7 != 'T') {
                f fVar = f.f27114e;
                if (fVar.f27116b) {
                    char cCharAt8 = str.charAt(i27);
                    if (cCharAt8 == c11) {
                        i13 = i27 + 1;
                        i14 = 1;
                    } else if (cCharAt8 != c8) {
                        i13 = i27;
                        i14 = 1;
                    } else {
                        i13 = i27 + 1;
                        i14 = -1;
                    }
                } else {
                    i13 = i27;
                    i14 = 1;
                }
                while (i13 < str.length() && str.charAt(i13) == '0') {
                    i13++;
                }
                long j12 = 0;
                while (true) {
                    if (i13 < str.length()) {
                        char cCharAt9 = str.charAt(i13);
                        i15 = i27;
                        if ('0' <= cCharAt9 && cCharAt9 < ':') {
                            int i28 = cCharAt9 - '0';
                            i16 = i11;
                            long j13 = fVar.f27117c;
                            if (j12 > j13 || (j12 == j13 && i28 > fVar.f27118d)) {
                                while (i13 < str.length() && '0' <= (cCharAt5 = str.charAt(i13)) && cCharAt5 < ':') {
                                    i13++;
                                }
                                if (i13 != str.length()) {
                                    if (i13 != i15 + ((cCharAt7 == '+' || cCharAt7 == '-') ? 1 : 0)) {
                                        j11 = fVar.f27115a;
                                    }
                                }
                                throw new IllegalArgumentException("");
                            }
                            j12 = (j12 << 3) + (j12 << 1) + ((long) i28);
                            i13++;
                            i11 = i16;
                            i27 = i15;
                        }
                        if (str.charAt(i13) == '.') {
                            i18 = i13 + 1;
                            iMin = Math.min(i13 + 7, str.length());
                            i19 = i18;
                            i21 = 0;
                            while (i19 < iMin) {
                                cCharAt4 = str.charAt(i19);
                                if ('0' > cCharAt4 || cCharAt4 >= ':') {
                                    break;
                                }
                                i21 = (cCharAt4 - '0') + (i21 << 3) + (i21 << 1);
                                i19++;
                            }
                            for (i22 = 0; i22 < 6 - (i19 - i18); i22++) {
                                i21 = (i21 << 1) + (i21 << 3);
                            }
                            iMin2 = Math.min(i19 + 9, str.length());
                            i23 = i19;
                            i24 = 0;
                            while (true) {
                                i17 = i16;
                                if (i23 < iMin2) {
                                    break;
                                }
                                cCharAt3 = str.charAt(i23);
                                i26 = iMin2;
                                if ('0' > cCharAt3 || cCharAt3 >= ':') {
                                    break;
                                }
                                i24 = (cCharAt3 - '0') + (i24 << 3) + (i24 << 1);
                                i23++;
                                i16 = i17;
                                iMin2 = i26;
                            }
                            for (i25 = 0; i25 < 9 - (i23 - i19); i25++) {
                                i24 = (i24 << 1) + (i24 << 3);
                            }
                            i13 = i23;
                            while (i13 < str.length() && '0' <= (cCharAt2 = str.charAt(i13)) && cCharAt2 < ':') {
                                i13++;
                            }
                            if (i13 != i18 || i13 == str.length() || str.charAt(i13) != 'S') {
                                throw new IllegalArgumentException("");
                            }
                            long j14 = (((long) i21) * ((long) 1000000000)) + ((long) i24);
                            long j15 = i14;
                            e eVar3 = e.SECONDS;
                            double d12 = j14;
                            switch (eVar3.ordinal()) {
                                case 0:
                                    d11 = 1.0E-15d;
                                    break;
                                case 1:
                                    d11 = 1.0E-12d;
                                    break;
                                case 2:
                                    d11 = 1.0E-9d;
                                    break;
                                case 3:
                                    d11 = 1.0E-6d;
                                    break;
                                case 4:
                                    d11 = 6.0E-5d;
                                    break;
                                case 5:
                                    d11 = 0.0036d;
                                    break;
                                case 6:
                                    d11 = 0.0864d;
                                    break;
                                default:
                                    throw new IllegalStateException(("Unknown unit: " + eVar3).toString());
                            }
                            double d13 = d12 * d11;
                            if (Double.isNaN(d13)) {
                                throw new IllegalArgumentException("Cannot round NaN value.");
                            }
                            jRound = Math.round(d13) * j15;
                        } else {
                            i17 = i16;
                        }
                        cCharAt = str.charAt(i13);
                        if (cCharAt != 'D') {
                            eVar = e.DAYS;
                        } else if (cCharAt != 'H') {
                            eVar = e.HOURS;
                        } else if (cCharAt != 'M') {
                            eVar = e.MINUTES;
                        } else if (cCharAt != 'S') {
                            eVar = null;
                        } else {
                            eVar = e.SECONDS;
                        }
                        if (eVar != null) {
                            throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i13));
                        }
                        if (eVar2 == null && eVar2.compareTo(eVar) <= 0) {
                            throw new IllegalArgumentException("Unexpected order of duration components");
                        }
                        if (eVar == e.DAYS) {
                            if (!z5) {
                                throw new IllegalArgumentException("");
                            }
                            jB = la.b(j11, eVar) * ((long) i14);
                        } else {
                            if (z5) {
                                throw new IllegalArgumentException("");
                            }
                            jA = a(jB, la.b(j11, eVar) * ((long) i14));
                            if (jA != 9223372036854759646L) {
                                throw new IllegalArgumentException("");
                            }
                            jB = jA;
                        }
                        e eVar4 = eVar;
                        i27 = i13 + 1;
                        eVar2 = eVar4;
                        i11 = i17;
                        c8 = '-';
                        c11 = '+';
                    } else {
                        i15 = i27;
                    }
                    i16 = i11;
                    if (i13 != str.length()) {
                        if (i13 != i15 + ((cCharAt7 == '+' || cCharAt7 == '-') ? 1 : 0)) {
                            j11 = j12;
                            if (str.charAt(i13) == '.') {
                                i18 = i13 + 1;
                                iMin = Math.min(i13 + 7, str.length());
                                i19 = i18;
                                i21 = 0;
                                while (i19 < iMin) {
                                    cCharAt4 = str.charAt(i19);
                                    if ('0' > cCharAt4) {
                                        break;
                                    }
                                    break;
                                    break;
                                }
                                while (i22 < 6 - (i19 - i18)) {
                                    i21 = (i21 << 1) + (i21 << 3);
                                }
                                iMin2 = Math.min(i19 + 9, str.length());
                                i23 = i19;
                                i24 = 0;
                                while (true) {
                                    i17 = i16;
                                    if (i23 < iMin2) {
                                        break;
                                        break;
                                    }
                                    cCharAt3 = str.charAt(i23);
                                    i26 = iMin2;
                                    if ('0' > cCharAt3) {
                                        break;
                                    }
                                    break;
                                    break;
                                    i24 = (cCharAt3 - '0') + (i24 << 3) + (i24 << 1);
                                    i23++;
                                    i16 = i17;
                                    iMin2 = i26;
                                }
                                while (i25 < 9 - (i23 - i19)) {
                                    i24 = (i24 << 1) + (i24 << 3);
                                }
                                i13 = i23;
                                while (i13 < str.length()) {
                                    i13++;
                                }
                                if (i13 != i18) {
                                }
                                throw new IllegalArgumentException("");
                            }
                            i17 = i16;
                            cCharAt = str.charAt(i13);
                            if (cCharAt != 'D') {
                                eVar = e.DAYS;
                            } else if (cCharAt != 'H') {
                                eVar = e.HOURS;
                            } else if (cCharAt != 'M') {
                                eVar = e.MINUTES;
                            } else if (cCharAt != 'S') {
                                eVar = null;
                            } else {
                                eVar = e.SECONDS;
                            }
                            if (eVar != null) {
                                throw new IllegalArgumentException("Unknown duration unit short name: " + str.charAt(i13));
                            }
                            if (eVar2 == null) {
                            }
                            if (eVar == e.DAYS) {
                                if (!z5) {
                                    throw new IllegalArgumentException("");
                                }
                                jB = la.b(j11, eVar) * ((long) i14);
                            } else {
                                if (z5) {
                                    throw new IllegalArgumentException("");
                                }
                                jA = a(jB, la.b(j11, eVar) * ((long) i14));
                                if (jA != 9223372036854759646L) {
                                    throw new IllegalArgumentException("");
                                }
                                jB = jA;
                            }
                            e eVar5 = eVar;
                            i27 = i13 + 1;
                            eVar2 = eVar5;
                            i11 = i17;
                            c8 = '-';
                            c11 = '+';
                        }
                    }
                    throw new IllegalArgumentException("");
                }
            }
            if (z5 || (i27 = i27 + 1) == str.length()) {
                throw new IllegalArgumentException("");
            }
            z5 = true;
        }
        int i29 = i11;
        long jG = b.g(f(jB, e.MILLISECONDS), f(jRound, e.NANOSECONDS));
        if (i29 == 0 || jG == b.f27103f) {
            return jG;
        }
        long j16 = ((-(jG >> 1)) << 1) + ((long) (((int) jG) & 1));
        int i31 = c.f27105a;
        return j16;
    }

    public static final long e(int i11, e unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        return unit.compareTo(e.SECONDS) <= 0 ? c(la.a(i11, unit, e.NANOSECONDS)) : f(i11, unit);
    }

    public static final long f(long j11, e sourceUnit) {
        Intrinsics.checkNotNullParameter(sourceUnit, "unit");
        e eVar = e.NANOSECONDS;
        long jA = la.a(4611686018426999999L, eVar, sourceUnit);
        if ((-jA) <= j11 && j11 <= jA) {
            return c(la.a(j11, sourceUnit, eVar));
        }
        e targetUnit = e.MILLISECONDS;
        if (sourceUnit.compareTo(targetUnit) < 0) {
            Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
            Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
            return b(r9.c(targetUnit.f27113b.convert(j11, sourceUnit.f27113b), -4611686018427387903L, 4611686018427387903L));
        }
        long jSignum = Long.signum(j11);
        if (j11 < -9223372036854775807L) {
            j11 = -9223372036854775807L;
        }
        return b(la.b(Math.abs(j11), sourceUnit) * jSignum);
    }
}
