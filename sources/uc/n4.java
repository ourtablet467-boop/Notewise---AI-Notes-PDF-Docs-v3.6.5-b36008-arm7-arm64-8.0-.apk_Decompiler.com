package uc;

import com.google.android.gms.internal.mlkit_vision_digital_ink.h5;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n4 extends h5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j4 f41267c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i4 f41268d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(i4 i4Var) {
        super(3);
        this.f41268d = i4Var;
        this.f41267c = i4Var.f41215e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f41267c.f41227c.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        boolean zContains;
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (entry.getKey() != null && (entry.getValue() instanceof Map)) {
                Set setEntrySet = this.f41268d.f41215e.f41227c.entrySet();
                setEntrySet.getClass();
                try {
                    zContains = setEntrySet.contains(entry);
                } catch (ClassCastException | NullPointerException unused) {
                    zContains = false;
                }
                if (zContains) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f41267c.f41227c.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        Set setKeySet = this.f41268d.f41215e.f41227c.keySet();
        return new e3(setKeySet.iterator(), new m4(this));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (entry.getKey() != null && (entry.getValue() instanceof Map) && this.f41268d.f41215e.f41227c.entrySet().remove(entry)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f41268d.f41215e.f41227c.size();
    }
}
