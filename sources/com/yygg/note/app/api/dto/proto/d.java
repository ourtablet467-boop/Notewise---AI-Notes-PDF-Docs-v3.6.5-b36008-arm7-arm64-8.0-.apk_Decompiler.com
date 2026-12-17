package com.yygg.note.app.api.dto.proto;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum d implements com.google.protobuf.s0 {
    WIRE_AI_ERROR_UNKNOWN(0),
    WIRE_AI_ERROR_INTERNAL(1),
    WIRE_AI_ERROR_DEPRECATED_API(2),
    WIRE_AI_ERROR_NO_AI_ACCESS(21),
    WIRE_AI_ERROR_NO_AI_USAGE(22),
    WIRE_AI_ERROR_NOTE_NOT_FOUND(41),
    WIRE_AI_ERROR_SESSION_NOT_FOUND(42),
    WIRE_AI_ERROR_NOTE_TOO_MANY_PAGES(81),
    WIRE_AI_ERROR_NOTE_CONTENT_TOO_LARGE(82),
    WIRE_AI_ERROR_NOTE_CONTENT_EMPTY(83),
    UNRECOGNIZED(-1);

    public static final int WIRE_AI_ERROR_DEPRECATED_API_VALUE = 2;
    public static final int WIRE_AI_ERROR_INTERNAL_VALUE = 1;
    public static final int WIRE_AI_ERROR_NOTE_CONTENT_EMPTY_VALUE = 83;
    public static final int WIRE_AI_ERROR_NOTE_CONTENT_TOO_LARGE_VALUE = 82;
    public static final int WIRE_AI_ERROR_NOTE_NOT_FOUND_VALUE = 41;
    public static final int WIRE_AI_ERROR_NOTE_TOO_MANY_PAGES_VALUE = 81;
    public static final int WIRE_AI_ERROR_NO_AI_ACCESS_VALUE = 21;
    public static final int WIRE_AI_ERROR_NO_AI_USAGE_VALUE = 22;
    public static final int WIRE_AI_ERROR_SESSION_NOT_FOUND_VALUE = 42;
    public static final int WIRE_AI_ERROR_UNKNOWN_VALUE = 0;
    private static final com.google.protobuf.t0 internalValueMap = new com.google.protobuf.t0() { // from class: com.yygg.note.app.api.dto.proto.d.a
        public d findValueByNumber(int i11) {
            return d.forNumber(i11);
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
            return d.forNumber(i11) != null;
        }
    }

    d(int i11) {
        this.value = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static d forNumber(int i11) {
        if (i11 == 0) {
            return WIRE_AI_ERROR_UNKNOWN;
        }
        if (i11 == 1) {
            return WIRE_AI_ERROR_INTERNAL;
        }
        if (i11 == 2) {
            return WIRE_AI_ERROR_DEPRECATED_API;
        }
        if (i11 == 21) {
            return WIRE_AI_ERROR_NO_AI_ACCESS;
        }
        if (i11 == 22) {
            return WIRE_AI_ERROR_NO_AI_USAGE;
        }
        if (i11 == 41) {
            return WIRE_AI_ERROR_NOTE_NOT_FOUND;
        }
        if (i11 == 42) {
            return WIRE_AI_ERROR_SESSION_NOT_FOUND;
        }
        switch (i11) {
            case WIRE_AI_ERROR_NOTE_TOO_MANY_PAGES_VALUE:
                return WIRE_AI_ERROR_NOTE_TOO_MANY_PAGES;
            case WIRE_AI_ERROR_NOTE_CONTENT_TOO_LARGE_VALUE:
                return WIRE_AI_ERROR_NOTE_CONTENT_TOO_LARGE;
            case WIRE_AI_ERROR_NOTE_CONTENT_EMPTY_VALUE:
                return WIRE_AI_ERROR_NOTE_CONTENT_EMPTY;
            default:
                return null;
        }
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
    public static d valueOf(int i11) {
        return forNumber(i11);
    }
}
