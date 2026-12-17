package im;

import oa.sa;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v35 im.b[], still in use, count: 1, list:
  (r0v35 im.b[]) from 0x01f5: INVOKE (r0v35 im.b[]) STATIC call: oa.sa.a(java.lang.Enum[]):w40.b A[MD:(java.lang.Enum[]):w40.b (m)] (LINE:431)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {
    UNKNOWN(-1),
    NONE(0),
    FILE_NOT_CREATED(1),
    CONNECTION_TIMED_OUT(2),
    UNKNOWN_HOST(3),
    HTTP_NOT_FOUND(4),
    WRITE_PERMISSION_DENIED(5),
    NO_STORAGE_SPACE(6),
    NO_NETWORK_CONNECTION(7),
    EMPTY_RESPONSE_FROM_SERVER(8),
    REQUEST_ALREADY_EXIST(9),
    DOWNLOAD_NOT_FOUND(10),
    FETCH_DATABASE_ERROR(11),
    REQUEST_WITH_ID_ALREADY_EXIST(13),
    REQUEST_WITH_FILE_PATH_ALREADY_EXIST(14),
    REQUEST_NOT_SUCCESSFUL(15),
    UNKNOWN_IO_ERROR(16),
    FILE_NOT_FOUND(17),
    FETCH_FILE_SERVER_URL_INVALID(19),
    INVALID_CONTENT_HASH(20),
    FAILED_TO_UPDATE_REQUEST(21),
    FAILED_TO_ADD_COMPLETED_DOWNLOAD(22),
    FETCH_FILE_SERVER_INVALID_RESPONSE(23),
    REQUEST_DOES_NOT_EXIST(24),
    ENQUEUE_NOT_SUCCESSFUL(25),
    COMPLETED_NOT_ADDED_SUCCESSFULLY(26),
    ENQUEUED_REQUESTS_ARE_NOT_DISTINCT(27),
    FAILED_TO_RENAME_INCOMPLETE_DOWNLOAD_FILE(28),
    FAILED_TO_RENAME_FILE(29),
    FILE_ALLOCATION_FAILED(30),
    HTTP_CONNECTION_NOT_ALLOWED(31);


    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final dc.f f23400c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f23423b;

    static {
        sa.a(bVarArr);
        f23400c = new dc.f();
    }

    public b(int i11) {
        super(str, i);
        this.f23423b = i11;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) I.clone();
    }
}
