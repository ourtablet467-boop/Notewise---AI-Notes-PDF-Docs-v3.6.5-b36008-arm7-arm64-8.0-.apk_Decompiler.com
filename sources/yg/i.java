package yg;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f46367b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ i[] f46368c;

    /* JADX INFO: Fake field, exist only in values array */
    i EF0;

    static {
        i iVar = new i(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0);
        i iVar2 = new i("BASE", 1);
        i iVar3 = new i("TRANSLATE", 2);
        i iVar4 = new i("ENTITY_EXTRACTION", 3);
        i iVar5 = new i("CUSTOM", 4);
        i iVar6 = new i("DIGITAL_INK", 5);
        f46367b = iVar6;
        f46368c = new i[]{iVar, iVar2, iVar3, iVar4, iVar5, iVar6, new i("DIGITAL_INK_SEGMENTATION", 6), new i("TOXICITY_DETECTION", 7), new i("IMAGE_CAPTIONING", 8)};
    }

    public static i[] values() {
        return (i[]) f46368c.clone();
    }
}
