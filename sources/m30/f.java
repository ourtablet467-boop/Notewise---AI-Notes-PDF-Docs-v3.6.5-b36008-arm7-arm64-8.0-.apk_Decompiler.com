package m30;

import java.util.Random;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class f implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f28361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ f[] f28362c;

    static {
        f fVar = new f("INSTANCE", 0);
        f28361b = fVar;
        f28362c = new f[]{fVar};
        if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            Random random = w20.a.f43779b;
        }
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f28362c.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "RandomIdGenerator{}";
    }
}
