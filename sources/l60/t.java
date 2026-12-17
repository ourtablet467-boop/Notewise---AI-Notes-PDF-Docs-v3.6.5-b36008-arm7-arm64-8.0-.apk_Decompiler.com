package l60;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class t implements k0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e0 f27233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Inflater f27234c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27235d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f27236e;

    public t(e0 source, Inflater inflater) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.f27233b = source;
        this.f27234c = inflater;
    }

    @Override // l60.k0
    public final long J(h sink, long j11) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        do {
            long jB = b(sink, j11);
            if (jB > 0) {
                return jB;
            }
            Inflater inflater = this.f27234c;
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
        } while (!this.f27233b.Y());
        throw new EOFException("source exhausted prematurely");
    }

    public final long b(h sink, long j11) throws IOException {
        Inflater inflater = this.f27234c;
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j11 < 0) {
            throw new IllegalArgumentException(n2.q.i(j11, "byteCount < 0: ").toString());
        }
        if (this.f27236e) {
            throw new IllegalStateException("closed");
        }
        if (j11 != 0) {
            try {
                f0 f0VarS0 = sink.S0(1);
                int iMin = (int) Math.min(j11, 8192 - f0VarS0.f27181c);
                boolean zNeedsInput = inflater.needsInput();
                e0 e0Var = this.f27233b;
                if (zNeedsInput && !e0Var.Y()) {
                    f0 f0Var = e0Var.f27169c.f27196b;
                    Intrinsics.checkNotNull(f0Var);
                    int i11 = f0Var.f27181c;
                    int i12 = f0Var.f27180b;
                    int i13 = i11 - i12;
                    this.f27235d = i13;
                    inflater.setInput(f0Var.f27179a, i12, i13);
                }
                int iInflate = inflater.inflate(f0VarS0.f27179a, f0VarS0.f27181c, iMin);
                int i14 = this.f27235d;
                if (i14 != 0) {
                    int remaining = i14 - inflater.getRemaining();
                    this.f27235d -= remaining;
                    e0Var.skip(remaining);
                }
                if (iInflate > 0) {
                    f0VarS0.f27181c += iInflate;
                    long j12 = iInflate;
                    sink.f27197c += j12;
                    return j12;
                }
                if (f0VarS0.f27180b == f0VarS0.f27181c) {
                    sink.f27196b = f0VarS0.a();
                    g0.a(f0VarS0);
                }
            } catch (DataFormatException e10) {
                throw new IOException(e10);
            }
        }
        return 0L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f27236e) {
            return;
        }
        this.f27234c.end();
        this.f27236e = true;
        this.f27233b.close();
    }

    @Override // l60.k0
    public final m0 timeout() {
        return this.f27233b.f27168b.timeout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public t(k0 source, Inflater inflater) {
        this(b.c(source), inflater);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
