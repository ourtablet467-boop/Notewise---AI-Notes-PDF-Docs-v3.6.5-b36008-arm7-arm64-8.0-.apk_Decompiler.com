package m60;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import l60.k0;
import l60.p;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends p {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f28518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f28519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f28520e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(k0 delegate, long j11, boolean z5) {
        super(delegate);
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f28518c = j11;
        this.f28519d = z5;
    }

    @Override // l60.p, l60.k0
    public final long J(l60.h sink, long j11) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j12 = this.f28520e;
        long j13 = this.f28518c;
        if (j12 > j13) {
            j11 = 0;
        } else if (this.f28519d) {
            long j14 = j13 - j12;
            if (j14 == 0) {
                return -1L;
            }
            j11 = Math.min(j11, j14);
        }
        long J = super.J(sink, j11);
        if (J != -1) {
            this.f28520e += J;
        }
        long j15 = this.f28520e;
        if ((j15 >= j13 || J != -1) && j15 <= j13) {
            return J;
        }
        if (J > 0 && j15 > j13) {
            long j16 = sink.f27197c - (j15 - j13);
            l60.h hVar = new l60.h();
            hVar.U0(sink);
            sink.B0(hVar, j16);
            hVar.s();
        }
        StringBuilder sbG = xt.c.g(j13, "expected ", " bytes but got ");
        sbG.append(this.f28520e);
        throw new IOException(sbG.toString());
    }
}
