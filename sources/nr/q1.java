package nr;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public enum q1 implements com.google.protobuf.s0 {
    SELECTION_CONTROL_TABLE_OPERATION_UNKNOWN(0),
    SELECTION_CONTROL_TABLE_OPERATION_MERGE_CELLS(1),
    SELECTION_CONTROL_TABLE_OPERATION_SPLIT_CELLS(2),
    SELECTION_CONTROL_TABLE_OPERATION_INSERT_ROW_ABOVE(3),
    SELECTION_CONTROL_TABLE_OPERATION_INSERT_ROW_BELOW(4),
    SELECTION_CONTROL_TABLE_OPERATION_INSERT_COLUMN_LEFT(5),
    SELECTION_CONTROL_TABLE_OPERATION_INSERT_COLUMN_RIGHT(6),
    SELECTION_CONTROL_TABLE_OPERATION_DELETE_SELECTED_CELLS(7),
    SELECTION_CONTROL_TABLE_OPERATION_EVENLY_SPACE_HEIGHT(8),
    SELECTION_CONTROL_TABLE_OPERATION_EVENLY_SPACE_WIDTH(9),
    UNRECOGNIZED(-1);


    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f30891b;

    q1(int i11) {
        this.f30891b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.protobuf.s0
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.f30891b;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }
}
