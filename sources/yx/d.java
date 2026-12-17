package yx;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f47190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f47191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final d f47192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f47193e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ d[] f47194f;

    /* JADX INFO: Fake field, exist only in values array */
    d EF0;

    static {
        d dVar = new d(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0);
        d dVar2 = new d("OUTLINE", 1);
        f47190b = dVar2;
        d dVar3 = new d("PDF_TEXT", 2);
        f47191c = dVar3;
        d dVar4 = new d("TEXT_BLOCK", 3);
        f47192d = dVar4;
        d dVar5 = new d("OCR", 4);
        f47193e = dVar5;
        f47194f = new d[]{dVar, dVar2, dVar3, dVar4, dVar5};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f47194f.clone();
    }
}
