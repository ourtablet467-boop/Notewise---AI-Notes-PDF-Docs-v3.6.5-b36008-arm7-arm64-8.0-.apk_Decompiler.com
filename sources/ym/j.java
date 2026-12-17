package ym;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum j implements s0 {
    MOVE_ITEMS_SOURCE_UNKNOWN(0),
    MOVE_ITEMS_SOURCE_DRAG_AND_DROP(1),
    MOVE_ITEMS_SOURCE_ITEM_POPUP(2),
    MOVE_ITEMS_SOURCE_HOME_ACTION_BAR(3),
    MOVE_ITEMS_SOURCE_NOTE_POPUP(4),
    MOVE_ITEMS_SOURCE_NOTE_OVERVIEW(5),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46427b;

    j(int i11) {
        this.f46427b = i11;
    }

    public static j a(int i11) {
        if (i11 == 0) {
            return MOVE_ITEMS_SOURCE_UNKNOWN;
        }
        if (i11 == 1) {
            return MOVE_ITEMS_SOURCE_DRAG_AND_DROP;
        }
        if (i11 == 2) {
            return MOVE_ITEMS_SOURCE_ITEM_POPUP;
        }
        if (i11 == 3) {
            return MOVE_ITEMS_SOURCE_HOME_ACTION_BAR;
        }
        if (i11 == 4) {
            return MOVE_ITEMS_SOURCE_NOTE_POPUP;
        }
        if (i11 != 5) {
            return null;
        }
        return MOVE_ITEMS_SOURCE_NOTE_OVERVIEW;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f46427b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
