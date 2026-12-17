package ym;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum a implements s0 {
    /* JADX INFO: Fake field, exist only in values array */
    AI_MAGIC_SELECT_SOURCE_UNKNOWN(0),
    AI_MAGIC_SELECT_SOURCE_AI_MENU(1),
    AI_MAGIC_SELECT_SOURCE_AI_IN_CHAT(2),
    AI_MAGIC_SELECT_SOURCE_CANVAS_CONTEXT_MENU(3),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46400b;

    a(int i11) {
        this.f46400b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f46400b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
