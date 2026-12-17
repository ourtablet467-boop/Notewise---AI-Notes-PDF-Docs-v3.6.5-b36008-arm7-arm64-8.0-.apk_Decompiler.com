package pt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f35644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f35645c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f35646d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f35647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ i[] f35648f;

    static {
        i iVar = new i("TOP_LEFT", 0);
        f35644b = iVar;
        i iVar2 = new i("TOP_RIGHT", 1);
        f35645c = iVar2;
        i iVar3 = new i("BOTTOM_RIGHT", 2);
        f35646d = iVar3;
        i iVar4 = new i("BOTTOM_LEFT", 3);
        f35647e = iVar4;
        f35648f = new i[]{iVar, iVar2, iVar3, iVar4};
    }

    public static i valueOf(String str) {
        return (i) Enum.valueOf(i.class, str);
    }

    public static i[] values() {
        return (i[]) f35648f.clone();
    }
}
