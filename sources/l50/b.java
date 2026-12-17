package l50;

import com.huawei.hms.network.embedded.c4;
import k50.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import la.r9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements Comparable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f27100c = new a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f27101d = d.b(4611686018427387903L);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f27102e = d.b(-4611686018427387903L);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f27103f = 9223372036854759646L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f27104b;

    public static final long a(long j11, long j12) {
        long j13 = 1000000;
        long j14 = j12 / j13;
        long jA = d.a(j11, j14);
        if (-4611686018426L > jA || jA >= 4611686018427L) {
            return d.b(jA);
        }
        return d.c((jA * j13) + (j12 - (j14 * j13)));
    }

    public static final void b(StringBuilder sb2, int i11, int i12, int i13, String str, boolean z5) {
        sb2.append(i11);
        if (i12 != 0) {
            sb2.append('.');
            String strX = r.x(i13, String.valueOf(i12));
            int i14 = -1;
            int length = strX.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i15 = length - 1;
                    if (strX.charAt(length) != '0') {
                        i14 = length;
                        break;
                    } else if (i15 < 0) {
                        break;
                    } else {
                        length = i15;
                    }
                }
            }
            int i16 = i14 + 1;
            if (z5 || i16 >= 3) {
                sb2.append((CharSequence) strX, 0, ((i14 + 3) / 3) * 3);
                Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            } else {
                sb2.append((CharSequence) strX, 0, i16);
                Intrinsics.checkNotNullExpressionValue(sb2, "append(...)");
            }
        }
        sb2.append(str);
    }

    public static int c(long j11, long j12) {
        long j13 = j11 ^ j12;
        if (j13 < 0 || (((int) j13) & 1) == 0) {
            return Intrinsics.compare(j11, j12);
        }
        int i11 = (((int) j11) & 1) - (((int) j12) & 1);
        return j11 < 0 ? -i11 : i11;
    }

    public static final long d(long j11) {
        return ((((int) j11) & 1) != 1 || f(j11)) ? h(j11, e.MILLISECONDS) : j11 >> 1;
    }

    public static final int e(long j11) {
        if (f(j11)) {
            return 0;
        }
        return (int) ((((int) j11) & 1) == 1 ? ((j11 >> 1) % ((long) 1000)) * ((long) 1000000) : (j11 >> 1) % ((long) 1000000000));
    }

    public static final boolean f(long j11) {
        return j11 == f27101d || j11 == f27102e;
    }

    public static final long g(long j11, long j12) {
        int i11 = ((int) j11) & 1;
        if (i11 != (((int) j12) & 1)) {
            return i11 == 1 ? a(j11 >> 1, j12 >> 1) : a(j12 >> 1, j11 >> 1);
        }
        if (i11 == 0) {
            long j13 = (j11 >> 1) + (j12 >> 1);
            return (-4611686018426999999L > j13 || j13 >= 4611686018427000000L) ? d.b(j13 / ((long) 1000000)) : d.c(j13);
        }
        long jA = d.a(j11 >> 1, j12 >> 1);
        if (jA == 9223372036854759646L) {
            throw new IllegalArgumentException("Summing infinite durations of different signs yields an undefined result.");
        }
        if (jA == 4611686018427387903L || jA == -4611686018427387903L) {
            return d.b(jA);
        }
        return (-4611686018426L > jA || jA >= 4611686018427L) ? d.b(r9.c(jA, -4611686018427387903L, 4611686018427387903L)) : d.c(jA * ((long) 1000000));
    }

    public static final long h(long j11, e targetUnit) {
        Intrinsics.checkNotNullParameter(targetUnit, "unit");
        if (j11 == f27101d) {
            return LongCompanionObject.MAX_VALUE;
        }
        if (j11 == f27102e) {
            return Long.MIN_VALUE;
        }
        long j12 = j11 >> 1;
        e sourceUnit = (((int) j11) & 1) == 0 ? e.NANOSECONDS : e.MILLISECONDS;
        Intrinsics.checkNotNullParameter(sourceUnit, "sourceUnit");
        Intrinsics.checkNotNullParameter(targetUnit, "targetUnit");
        return targetUnit.f27113b.convert(j12, sourceUnit.f27113b);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return c(this.f27104b, ((b) obj).f27104b);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f27104b == ((b) obj).f27104b;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f27104b);
    }

    public final String toString() {
        long j11 = this.f27104b;
        if (j11 == 0) {
            return "0s";
        }
        if (j11 == f27101d) {
            return "Infinity";
        }
        if (j11 == f27102e) {
            return "-Infinity";
        }
        int i11 = 0;
        boolean z5 = j11 < 0;
        StringBuilder sb2 = new StringBuilder();
        if (z5) {
            sb2.append('-');
        }
        if (j11 < 0) {
            j11 = ((long) (((int) j11) & 1)) + ((-(j11 >> 1)) << 1);
            int i12 = c.f27105a;
        }
        long jH = h(j11, e.DAYS);
        int iH = f(j11) ? 0 : (int) (h(j11, e.HOURS) % ((long) 24));
        int iH2 = f(j11) ? 0 : (int) (h(j11, e.MINUTES) % ((long) 60));
        int iH3 = f(j11) ? 0 : (int) (h(j11, e.SECONDS) % ((long) 60));
        int iE = e(j11);
        boolean z11 = jH != 0;
        boolean z12 = iH != 0;
        boolean z13 = iH2 != 0;
        boolean z14 = (iH3 == 0 && iE == 0) ? false : true;
        if (z11) {
            sb2.append(jH);
            sb2.append('d');
            i11 = 1;
        }
        if (z12 || (z11 && (z13 || z14))) {
            int i13 = i11 + 1;
            if (i11 > 0) {
                sb2.append(' ');
            }
            sb2.append(iH);
            sb2.append('h');
            i11 = i13;
        }
        if (z13 || (z14 && (z12 || z11))) {
            int i14 = i11 + 1;
            if (i11 > 0) {
                sb2.append(' ');
            }
            sb2.append(iH2);
            sb2.append('m');
            i11 = i14;
        }
        if (z14) {
            int i15 = i11 + 1;
            if (i11 > 0) {
                sb2.append(' ');
            }
            if (iH3 != 0 || z11 || z12 || z13) {
                b(sb2, iH3, iE, 9, "s", false);
            } else if (iE >= 1000000) {
                b(sb2, iE / 1000000, iE % 1000000, 6, "ms", false);
            } else if (iE >= 1000) {
                b(sb2, iE / 1000, iE % 1000, 3, "us", false);
            } else {
                sb2.append(iE);
                sb2.append("ns");
            }
            i11 = i15;
        }
        if (z5 && i11 > 1) {
            sb2.insert(1, c4.k).append(c4.f11940l);
        }
        return sb2.toString();
    }
}
