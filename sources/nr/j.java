package nr;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum j implements com.google.protobuf.s0 {
    NOTE_KEYBOARD_SHORTCUT_UNKNOWN(0),
    NOTE_KEYBOARD_SHORTCUT_MOVE_UP(1),
    NOTE_KEYBOARD_SHORTCUT_MOVE_DOWN(2),
    NOTE_KEYBOARD_SHORTCUT_MOVE_LEFT(3),
    NOTE_KEYBOARD_SHORTCUT_MOVE_RIGHT(4),
    NOTE_KEYBOARD_SHORTCUT_MOVE_PAGE_UP(5),
    NOTE_KEYBOARD_SHORTCUT_MOVE_PAGE_DOWN(6),
    NOTE_KEYBOARD_SHORTCUT_ZOOM_IN(7),
    NOTE_KEYBOARD_SHORTCUT_ZOOM_OUT(8),
    NOTE_KEYBOARD_SHORTCUT_FIND(9),
    NOTE_KEYBOARD_SHORTCUT_FIND_NEXT(10),
    NOTE_KEYBOARD_SHORTCUT_FIND_PREVIOUS(11),
    NOTE_KEYBOARD_SHORTCUT_GO_TO_PAGE(12),
    NOTE_KEYBOARD_SHORTCUT_UNDO(13),
    NOTE_KEYBOARD_SHORTCUT_REDO(14),
    NOTE_KEYBOARD_SHORTCUT_SELECT_TOOL(15),
    NOTE_KEYBOARD_SHORTCUT_TEXT_BOLD(16),
    NOTE_KEYBOARD_SHORTCUT_TEXT_ITALIC(17),
    NOTE_KEYBOARD_SHORTCUT_TEXT_UNDERSCORE(18),
    NOTE_KEYBOARD_SHORTCUT_TEXT_STRIKETHROUGH(19),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30862b;

    j(int i11) {
        this.f30862b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f30862b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
