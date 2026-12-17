package uc;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Map;
import java.util.Spliterator;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class v1 extends x0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f41339c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Serializable f41340d;

    public /* synthetic */ v1(int i11, Serializable serializable) {
        this.f41339c = i11;
        this.f41340d = serializable;
    }

    @Override // uc.x0
    public f1 a() {
        switch (this.f41339c) {
            case 1:
                return new s1(this, ((l1) this.f41340d).entrySet().a());
            default:
                return super.a();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.x0, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f41339c) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return ((y1) this.f41340d).b(entry.getKey(), entry.getValue());
            default:
                return obj != null && c0.j(new i1(this), obj);
        }
    }

    @Override // uc.x0
    public final boolean f() {
        switch (this.f41339c) {
            case 0:
                ((y1) this.f41340d).map.getClass();
                return false;
            default:
                return true;
        }
    }

    @Override // java.lang.Iterable
    public void forEach(Consumer consumer) {
        switch (this.f41339c) {
            case 1:
                consumer.getClass();
                ((l1) this.f41340d).forEach(new q1(consumer, 1));
                break;
            default:
                super.forEach(consumer);
                break;
        }
    }

    @Override // uc.x0
    /* JADX INFO: renamed from: g */
    public final e5 iterator() {
        switch (this.f41339c) {
            case 0:
                y1 y1Var = (y1) this.f41340d;
                y1Var.getClass();
                return new t1(y1Var);
            default:
                return new i1(this);
        }
    }

    @Override // uc.x0, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set, java.util.NavigableSet
    public Iterator iterator() {
        switch (this.f41339c) {
            case 1:
                return new i1(this);
            default:
                return super.iterator();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f41339c) {
            case 0:
                return ((y1) this.f41340d).size;
            default:
                return ((l1) this.f41340d).size();
        }
    }

    @Override // uc.x0, java.util.Collection, java.lang.Iterable, java.util.Set
    public Spliterator spliterator() {
        switch (this.f41339c) {
            case 1:
                return c0.B(((l1) this.f41340d).entrySet().spliterator(), new tv.j(13));
            default:
                return super.spliterator();
        }
    }
}
