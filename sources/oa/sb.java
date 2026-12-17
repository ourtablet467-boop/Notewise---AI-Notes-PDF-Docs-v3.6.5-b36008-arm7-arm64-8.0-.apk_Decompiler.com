package oa;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class sb {
    public static final long a(long j11, float f10) {
        return w.g.a(d(j11) / f10, e(j11) / f10);
    }

    public static final float b(long j11, long j12) {
        return (e(j12) * e(j11)) + (d(j12) * d(j11));
    }

    public static final float c(long j11) {
        return (float) Math.sqrt((e(j11) * e(j11)) + (d(j11) * d(j11)));
    }

    public static final float d(long j11) {
        return Float.intBitsToFloat((int) (j11 >> 32));
    }

    public static final float e(long j11) {
        return Float.intBitsToFloat((int) (j11 & 4294967295L));
    }

    public static final long f(long j11, long j12) {
        return w.g.a(d(j11) - d(j12), e(j11) - e(j12));
    }

    public static final long g(long j11, long j12) {
        return w.g.a(d(j12) + d(j11), e(j12) + e(j11));
    }

    public static final long h(long j11, float f10) {
        return w.g.a(d(j11) * f10, e(j11) * f10);
    }
}
