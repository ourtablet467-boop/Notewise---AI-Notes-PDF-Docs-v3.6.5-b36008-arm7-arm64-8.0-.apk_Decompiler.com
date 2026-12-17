package uc;

import java.util.Comparator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f0 implements Spliterator, Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f41180a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Spliterator f41181b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Predicate f41182c;

    public f0(Spliterator spliterator, Predicate predicate) {
        this.f41181b = spliterator;
        this.f41182c = predicate;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        this.f41180a = obj;
    }

    @Override // java.util.Spliterator
    public final int characteristics() {
        return this.f41181b.characteristics() & 277;
    }

    @Override // java.util.Spliterator
    public final long estimateSize() {
        return this.f41181b.estimateSize() / 2;
    }

    @Override // java.util.Spliterator
    public final Comparator getComparator() {
        return this.f41181b.getComparator();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Spliterator
    public final boolean tryAdvance(Consumer consumer) {
        while (this.f41181b.tryAdvance(this)) {
            try {
                Object obj = this.f41180a;
                if (this.f41182c.test(obj)) {
                    consumer.accept(obj);
                    this.f41180a = null;
                    return true;
                }
                this.f41180a = null;
            } catch (Throwable th2) {
                this.f41180a = null;
                throw th2;
            }
        }
        return false;
    }

    @Override // java.util.Spliterator
    public final Spliterator trySplit() {
        Spliterator spliteratorTrySplit = this.f41181b.trySplit();
        if (spliteratorTrySplit == null) {
            return null;
        }
        Predicate predicate = this.f41182c;
        predicate.getClass();
        return new f0(spliteratorTrySplit, predicate);
    }
}
