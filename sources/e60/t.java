package e60;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long[] f17894e = new long[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c60.f f17895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g60.i f17896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f17897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f17898d;

    public t(c60.f descriptor, g60.i readIfAbsent) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(readIfAbsent, "readIfAbsent");
        this.f17895a = descriptor;
        this.f17896b = readIfAbsent;
        int iF = descriptor.f();
        if (iF <= 64) {
            this.f17897c = iF != 64 ? (-1) << iF : 0L;
            this.f17898d = f17894e;
            return;
        }
        this.f17897c = 0L;
        int i11 = (iF - 1) >>> 6;
        long[] jArr = new long[i11];
        if ((iF & 63) != 0) {
            Intrinsics.checkNotNullParameter(jArr, "<this>");
            jArr[i11 - 1] = (-1) << iF;
        }
        this.f17898d = jArr;
    }
}
