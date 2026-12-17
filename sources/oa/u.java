package oa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final u f32372b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ u[] f32373c;

    static {
        u uVar = new u("DEFAULT", 0);
        f32372b = uVar;
        f32373c = new u[]{uVar, new u("SIGNED", 1), new u("FIXED", 2)};
    }

    public static u[] values() {
        return (u[]) f32373c.clone();
    }
}
