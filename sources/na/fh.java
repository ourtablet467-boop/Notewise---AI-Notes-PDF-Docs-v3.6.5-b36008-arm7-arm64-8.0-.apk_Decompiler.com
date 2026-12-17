package na;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class fh {
    public static int a(double d11, long j11) {
        if (!Double.isNaN(d11) && d11 >= -9.223372036854776E18d) {
            if (d11 >= 9.223372036854776E18d) {
                return 1;
            }
            int iCompare = Long.compare((long) d11, j11);
            return iCompare != 0 ? iCompare : b(d11, j11);
        }
        return -1;
    }

    public static int b(double d11, double d12) {
        if (d11 < d12) {
            return -1;
        }
        if (d11 > d12) {
            return 1;
        }
        if (d11 == d12) {
            return 0;
        }
        if (Double.isNaN(d12)) {
            return !Double.isNaN(d11) ? 1 : 0;
        }
        return -1;
    }
}
