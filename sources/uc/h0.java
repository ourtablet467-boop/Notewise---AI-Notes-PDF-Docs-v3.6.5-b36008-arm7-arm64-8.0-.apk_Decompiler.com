package uc;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.IntConsumer;
import java.util.function.IntFunction;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h0 implements Spliterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Spliterator.OfInt f41200a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IntFunction f41201b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f41202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Comparator f41203d;

    public h0(Spliterator.OfInt ofInt, IntFunction intFunction, int i11, Comparator comparator) {
        this.f41201b = intFunction;
        this.f41202c = i11;
        this.f41203d = comparator;
        this.f41200a = ofInt;
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f41202c | 16464;
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return this.f41200a.estimateSize();
    }

    @Override // java.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        this.f41200a.forEachRemaining((IntConsumer) new g0(consumer, this.f41201b, 0));
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Spliterator
    public final Comparator getComparator() {
        if (hasCharacteristics(4)) {
            return this.f41203d;
        }
        throw new IllegalStateException();
    }

    @Override // java.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        return this.f41200a.tryAdvance((IntConsumer) new g0(consumer, this.f41201b, 1));
    }

    @Override // java.util.Spliterator
    public final Spliterator trySplit() {
        Spliterator.OfInt ofIntTrySplit = this.f41200a.trySplit();
        if (ofIntTrySplit == null) {
            return null;
        }
        return new h0(ofIntTrySplit, this.f41201b, this.f41202c, this.f41203d);
    }
}
