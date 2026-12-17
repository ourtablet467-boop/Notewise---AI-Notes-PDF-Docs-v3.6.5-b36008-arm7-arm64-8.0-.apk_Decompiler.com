package ym;

import com.google.protobuf.s0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum g implements s0 {
    INSERT_ITEM_SOURCE_UNKNOWN(0),
    INSERT_ITEM_SOURCE_DRAG_AND_DROP(1),
    INSERT_ITEM_SOURCE_CONTEXT_MENU_PASTE(2),
    INSERT_ITEM_SOURCE_TOOLBOX_QUICK_CONTROL(3),
    INSERT_ITEM_SOURCE_TOOLBOX_QUICK_CONTROL_CAMERA(4),
    INSERT_ITEM_SOURCE_TOOLBOX_QUICK_CONTROL_STICKER(5),
    INSERT_ITEM_SOURCE_SKETCH_TOOL_DETAILS(6),
    INSERT_ITEM_SOURCE_SKETCH_TOOL_DETAILS_STICKER(7),
    INSERT_ITEM_SOURCE_SKETCH_TOOL_DETAILS_WIDGET(8),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f46418b;

    g(int i11) {
        this.f46418b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f46418b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
