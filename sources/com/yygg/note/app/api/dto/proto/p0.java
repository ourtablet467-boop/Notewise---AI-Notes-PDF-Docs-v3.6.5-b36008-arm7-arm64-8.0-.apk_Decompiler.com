package com.yygg.note.app.api.dto.proto;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum p0 implements com.google.protobuf.s0 {
    WIRE_PAGE_PREVIEW_USAGE_TYPE_UNKNOWN(0),
    WIRE_PAGE_PREVIEW_USAGE_TYPE_OCR(1),
    UNRECOGNIZED(-1);

    public static final int WIRE_PAGE_PREVIEW_USAGE_TYPE_OCR_VALUE = 1;
    public static final int WIRE_PAGE_PREVIEW_USAGE_TYPE_UNKNOWN_VALUE = 0;
    private static final com.google.protobuf.t0 internalValueMap = new com.google.protobuf.t0() { // from class: com.yygg.note.app.api.dto.proto.p0.a
        public p0 findValueByNumber(int i11) {
            return p0.forNumber(i11);
        }
    };
    private final int value;

    /* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
    public static final class b implements com.google.protobuf.u0 {
        static final com.google.protobuf.u0 INSTANCE = new b();

        private b() {
        }

        @Override // com.google.protobuf.u0
        public boolean isInRange(int i11) {
            return p0.forNumber(i11) != null;
        }
    }

    p0(int i11) {
        this.value = i11;
    }

    public static p0 forNumber(int i11) {
        if (i11 == 0) {
            return WIRE_PAGE_PREVIEW_USAGE_TYPE_UNKNOWN;
        }
        if (i11 != 1) {
            return null;
        }
        return WIRE_PAGE_PREVIEW_USAGE_TYPE_OCR;
    }

    public static com.google.protobuf.t0 internalGetValueMap() {
        return internalValueMap;
    }

    public static com.google.protobuf.u0 internalGetVerifier() {
        return b.INSTANCE;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static p0 valueOf(int i11) {
        return forNumber(i11);
    }
}
