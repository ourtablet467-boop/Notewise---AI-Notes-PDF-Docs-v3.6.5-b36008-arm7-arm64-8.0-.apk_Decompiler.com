package t6;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f39978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f39979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f f39980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f39981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f39982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f39983g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ f[] f39984h;

    static {
        f fVar = new f("SET_ANIMATION", 0);
        f39978b = fVar;
        f fVar2 = new f("SET_PROGRESS", 1);
        f39979c = fVar2;
        f fVar3 = new f("SET_REPEAT_MODE", 2);
        f39980d = fVar3;
        f fVar4 = new f("SET_REPEAT_COUNT", 3);
        f39981e = fVar4;
        f fVar5 = new f("SET_IMAGE_ASSETS", 4);
        f39982f = fVar5;
        f fVar6 = new f("PLAY_OPTION", 5);
        f39983g = fVar6;
        f39984h = new f[]{fVar, fVar2, fVar3, fVar4, fVar5, fVar6};
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f39984h.clone();
    }
}
