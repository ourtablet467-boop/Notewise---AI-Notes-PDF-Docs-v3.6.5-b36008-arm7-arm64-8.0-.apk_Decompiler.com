package uc;

import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e0 implements Spliterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Spliterator f41168a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function f41169b;

    public e0(Spliterator spliterator, Function function) {
        this.f41168a = spliterator;
        this.f41169b = function;
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f41168a.characteristics() & (-262);
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return this.f41168a.estimateSize();
    }

    @Override // java.util.Spliterator
    public final void forEachRemaining(Consumer consumer) {
        this.f41168a.forEachRemaining(new d0(consumer, this.f41169b, 0));
    }

    @Override // java.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        return this.f41168a.tryAdvance(new d0(consumer, this.f41169b, 1));
    }

    @Override // java.util.Spliterator
    public final Spliterator trySplit() {
        Spliterator spliteratorTrySplit = this.f41168a.trySplit();
        if (spliteratorTrySplit != null) {
            return c0.B(spliteratorTrySplit, this.f41169b);
        }
        return null;
    }
}
