package us;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum c implements s0 {
    PREMIUM_FEATURE_TYPE_UNKNOWN(0),
    PREMIUM_FEATURE_TYPE_AI_IMAGE_BACKGROUND_REMOVAL(1),
    PREMIUM_FEATURE_TYPE_MANY_PAGES(2),
    PREMIUM_FEATURE_TYPE_MANY_NOTES(3),
    PREMIUM_FEATURE_TYPE_HOLD_TO_DRAW(4),
    PREMIUM_FEATURE_TYPE_SCRIBBLE_TO_ERASE(5),
    PREMIUM_FEATURE_TYPE_IMPORT_INTO_EXISTING_NOTE(6),
    PREMIUM_FEATURE_TYPE_SHARE_NOTE(7),
    PREMIUM_FEATURE_TYPE_BULK_EXPORT(8),
    PREMIUM_FEATURE_TYPE_RULER(9),
    PREMIUM_FEATURE_TYPE_IMPORT_MORE_FORMATS(10),
    PREMIUM_FEATURE_TYPE_EXPORT_NO_WATERMARK(11),
    PREMIUM_FEATURE_TYPE_ADVANCED_NOTEWISE_AI(12),
    PREMIUM_FEATURE_TYPE_AI_INSIGHT(13),
    PREMIUM_FEATURE_TYPE_OCR(14),
    PREMIUM_FEATURE_TYPE_VIDEO_WIDGET(15),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f41550b;

    c(int i11) {
        this.f41550b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f41550b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
