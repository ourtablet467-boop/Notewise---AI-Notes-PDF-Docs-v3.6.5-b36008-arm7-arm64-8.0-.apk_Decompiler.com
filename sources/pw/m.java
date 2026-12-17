package pw;

import c9.tz.ShkgrRFrwilc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f35902b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f35903c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f35904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final m f35905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final m f35906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final m f35907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ m[] f35908h;

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f35908h.clone();
    }

    static {
        m mVar = new m(ShkgrRFrwilc.GHZKQio, 0);
        f35902b = mVar;
        m mVar2 = new m("USER_INPUT_PENDING", 1);
        f35903c = mVar2;
        m mVar3 = new m("PANNING", 2);
        f35904d = mVar3;
        m mVar4 = new m("SCALING", 3);
        f35905e = mVar4;
        m mVar5 = new m("FLINGING", 4);
        f35906f = mVar5;
        m mVar6 = new m("ANIMATING_ZOOM", 5);
        f35907g = mVar6;
        f35908h = new m[]{mVar, mVar2, mVar3, mVar4, mVar5, mVar6};
    }
}
