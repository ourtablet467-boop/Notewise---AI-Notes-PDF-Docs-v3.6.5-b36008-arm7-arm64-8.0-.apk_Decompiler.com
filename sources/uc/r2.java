package uc;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r2 implements Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r2 f41300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ r2[] f41301c;

    static {
        r2 r2Var = new r2("INSTANCE", 0);
        f41300b = r2Var;
        f41301c = new r2[]{r2Var};
    }

    public static r2 valueOf(String str) {
        return (r2) Enum.valueOf(r2.class, str);
    }

    public static r2[] values() {
        return (r2[]) f41301c.clone();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.Iterator
    public final Object next() {
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        tc.b.p("no calls to next() since the last call to remove()", false);
    }
}
