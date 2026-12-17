package eu;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f18300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f18301c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f18302d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ f[] f18303e;

    static {
        f fVar = new f("NORMAL", 0);
        f18300b = fVar;
        f fVar2 = new f("CANDIDATE", 1);
        f18301c = fVar2;
        f fVar3 = new f("CORNER_RADIUS", 2);
        f18302d = fVar3;
        f18303e = new f[]{fVar, fVar2, fVar3};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f18303e.clone();
    }
}
