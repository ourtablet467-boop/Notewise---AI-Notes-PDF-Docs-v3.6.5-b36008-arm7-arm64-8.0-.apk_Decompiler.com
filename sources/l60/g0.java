package l60;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final f0 f27193a = new f0(new byte[0], 0, 0, false, false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f27194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicReference[] f27195c;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f27194b = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i11 = 0; i11 < iHighestOneBit; i11++) {
            atomicReferenceArr[i11] = new AtomicReference();
        }
        f27195c = atomicReferenceArr;
    }

    public static final void a(f0 segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        if (segment.f27184f != null || segment.f27185g != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (segment.f27182d) {
            return;
        }
        AtomicReference atomicReference = f27195c[(int) (Thread.currentThread().getId() & (((long) f27194b) - 1))];
        f0 f0Var = f27193a;
        f0 f0Var2 = (f0) atomicReference.getAndSet(f0Var);
        if (f0Var2 == f0Var) {
            return;
        }
        int i11 = f0Var2 != null ? f0Var2.f27181c : 0;
        if (i11 >= 65536) {
            atomicReference.set(f0Var2);
            return;
        }
        segment.f27184f = f0Var2;
        segment.f27180b = 0;
        segment.f27181c = i11 + 8192;
        atomicReference.set(segment);
    }

    public static final f0 b() {
        AtomicReference atomicReference = f27195c[(int) (Thread.currentThread().getId() & (((long) f27194b) - 1))];
        f0 f0Var = f27193a;
        f0 f0Var2 = (f0) atomicReference.getAndSet(f0Var);
        if (f0Var2 == f0Var) {
            return new f0();
        }
        if (f0Var2 == null) {
            atomicReference.set(null);
            return new f0();
        }
        atomicReference.set(f0Var2.f27184f);
        f0Var2.f27184f = null;
        f0Var2.f27181c = 0;
        return f0Var2;
    }
}
