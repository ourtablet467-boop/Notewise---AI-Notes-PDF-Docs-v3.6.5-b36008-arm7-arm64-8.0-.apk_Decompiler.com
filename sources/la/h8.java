package la;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class h8 {
    public static px.b a(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            return px.b.NOTE_WRITE_OPERATION_TYPE_UNKNOWN;
        }
        if (iIntValue == 1) {
            return px.b.NOTE_WRITE_OPERATION_TYPE_CREATE;
        }
        if (iIntValue == 2) {
            return px.b.NOTE_WRITE_OPERATION_TYPE_DELETE;
        }
        if (iIntValue != 3) {
            return null;
        }
        return px.b.NOTE_WRITE_OPERATION_TYPE_CREATE_ACCESS;
    }

    public static int b(px.b bVar) {
        if (bVar == null) {
            return 0;
        }
        return bVar.getNumber();
    }
}
