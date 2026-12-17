package ym;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum r implements s0 {
    TEXT_SELECTION_SOURCE_UNKNOWN(0),
    TEXT_SELECTION_SOURCE_PDF_TEXT(1),
    TEXT_SELECTION_SOURCE_TEXT_BLOCK(2),
    TEXT_SELECTION_SOURCE_PDF_OCR(3),
    TEXT_SELECTION_SOURCE_PAGE_OCR(4),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46450b;

    r(int i11) {
        this.f46450b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f46450b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
