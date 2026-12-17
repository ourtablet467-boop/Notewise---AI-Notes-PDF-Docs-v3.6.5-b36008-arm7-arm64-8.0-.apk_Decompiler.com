package t1;

import gt.ZllD.AZrwAcPg;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f39509b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f39510c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f39511d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f39512e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ a[] f39513f;

    /* JADX INFO: Fake field, exist only in values array */
    a EF0;

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f39513f.clone();
    }

    static {
        a aVar = new a("PENALTY_LOG", 0);
        a aVar2 = new a("PENALTY_DEATH", 1);
        a aVar3 = new a("DETECT_FRAGMENT_REUSE", 2);
        f39509b = aVar3;
        a aVar4 = new a("DETECT_FRAGMENT_TAG_USAGE", 3);
        f39510c = aVar4;
        a aVar5 = new a("DETECT_WRONG_NESTED_HIERARCHY", 4);
        f39511d = aVar5;
        a aVar6 = new a("DETECT_RETAIN_INSTANCE_USAGE", 5);
        a aVar7 = new a("DETECT_SET_USER_VISIBLE_HINT", 6);
        a aVar8 = new a(AZrwAcPg.NxtLQxqrS, 7);
        a aVar9 = new a("DETECT_WRONG_FRAGMENT_CONTAINER", 8);
        f39512e = aVar9;
        f39513f = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9};
    }
}
