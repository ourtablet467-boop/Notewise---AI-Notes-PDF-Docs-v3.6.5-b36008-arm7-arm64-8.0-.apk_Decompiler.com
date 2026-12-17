package u30;

import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements r30.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f40820b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ b[] f40821c;

    static {
        b bVar = new b("DISPOSED", 0);
        f40820b = bVar;
        f40821c = new b[]{bVar};
    }

    public static void a(AtomicReference atomicReference) {
        r30.b bVar;
        r30.b bVar2 = (r30.b) atomicReference.get();
        b bVar3 = f40820b;
        if (bVar2 == bVar3 || (bVar = (r30.b) atomicReference.getAndSet(bVar3)) == bVar3 || bVar == null) {
            return;
        }
        bVar.dispose();
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f40821c.clone();
    }

    @Override // r30.b
    public final void dispose() {
    }
}
