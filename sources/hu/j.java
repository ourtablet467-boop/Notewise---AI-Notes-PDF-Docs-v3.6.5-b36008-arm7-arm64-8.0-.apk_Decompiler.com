package hu;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final j f22564b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f22565c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f22566d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f22567e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ j[] f22568f;

    static {
        j jVar = new j("TABLE", 0);
        f22564b = jVar;
        j jVar2 = new j("ROW", 1);
        f22565c = jVar2;
        j jVar3 = new j("COLUMN", 2);
        f22566d = jVar3;
        j jVar4 = new j("CELL", 3);
        f22567e = jVar4;
        f22568f = new j[]{jVar, jVar2, jVar3, jVar4};
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f22568f.clone();
    }
}
