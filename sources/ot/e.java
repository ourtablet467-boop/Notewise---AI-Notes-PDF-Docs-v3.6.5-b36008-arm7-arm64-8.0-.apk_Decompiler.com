package ot;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f33555b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f33556c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f33557d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ e[] f33558e;

    static {
        e eVar = new e("LEFT", 0);
        f33555b = eVar;
        e eVar2 = new e("RIGHT", 1);
        f33556c = eVar2;
        e eVar3 = new e("MOVE_HANDLE", 2);
        f33557d = eVar3;
        f33558e = new e[]{eVar, eVar2, eVar3};
    }

    public static e valueOf(String str) {
        return (e) Enum.valueOf(e.class, str);
    }

    public static e[] values() {
        return (e[]) f33558e.clone();
    }
}
