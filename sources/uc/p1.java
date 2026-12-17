package uc;

import java.util.Map;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class p1 extends d2 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f41282e;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.x0
    public int b(Object[] objArr, int i11) {
        switch (this.f41282e) {
            case 1:
                return a().b(objArr, i11);
            default:
                return super.b(objArr, i11);
        }
    }

    @Override // uc.x0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = y().get(entry.getKey());
            if (obj2 != null && obj2.equals(entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // uc.x0
    public boolean f() {
        y().getClass();
        return false;
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer consumer) {
        switch (this.f41282e) {
            case 1:
                consumer.getClass();
                int size = size();
                for (int i11 = 0; i11 < size; i11++) {
                    consumer.accept(get(i11));
                }
                break;
            default:
                super.forEach(consumer);
                break;
        }
    }

    @Override // uc.x0
    /* JADX INFO: renamed from: g */
    public e5 iterator() {
        return a().iterator();
    }

    public abstract Object get(int i11);

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.h2, java.util.Collection, java.util.Set
    public int hashCode() {
        switch (this.f41282e) {
            case 0:
                return y().hashCode();
            default:
                return super.hashCode();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.h2
    public boolean o() {
        switch (this.f41282e) {
            case 0:
                y().getClass();
                return false;
            default:
                return super.o();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return y().size();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.x0, java.util.Collection, java.lang.Iterable, java.util.Set
    public Spliterator spliterator() {
        switch (this.f41282e) {
            case 1:
                return c0.y(size(), 1297, new aw.b0(this, 9), null);
            default:
                return super.spliterator();
        }
    }

    @Override // uc.d2
    public f1 x() {
        switch (this.f41282e) {
            case 1:
                return new n2(this);
            default:
                return super.x();
        }
    }

    public abstract l1 y();
}
