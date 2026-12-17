package re;

import android.util.SparseArray;
import com.huawei.hms.framework.common.ContainerUtils;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public enum w {
    OK(0),
    CANCELLED(1),
    UNKNOWN(2),
    /* JADX INFO: Fake field, exist only in values array */
    INVALID_ARGUMENT(3),
    /* JADX INFO: Fake field, exist only in values array */
    DEADLINE_EXCEEDED(4),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_FOUND(5),
    /* JADX INFO: Fake field, exist only in values array */
    ALREADY_EXISTS(6),
    PERMISSION_DENIED(7),
    /* JADX INFO: Fake field, exist only in values array */
    RESOURCE_EXHAUSTED(8),
    /* JADX INFO: Fake field, exist only in values array */
    FAILED_PRECONDITION(9),
    /* JADX INFO: Fake field, exist only in values array */
    ABORTED(10),
    /* JADX INFO: Fake field, exist only in values array */
    OUT_OF_RANGE(11),
    /* JADX INFO: Fake field, exist only in values array */
    UNIMPLEMENTED(12),
    INTERNAL(13),
    UNAVAILABLE(14),
    /* JADX INFO: Fake field, exist only in values array */
    DATA_LOSS(15),
    UNAUTHENTICATED(16);


    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final SparseArray f38148j;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f38149b;

    static {
        SparseArray sparseArray = new SparseArray();
        for (w wVar : values()) {
            w wVar2 = (w) sparseArray.get(wVar.f38149b);
            if (wVar2 != null) {
                throw new IllegalStateException("Code value duplication between " + wVar2 + ContainerUtils.FIELD_DELIMITER + wVar.name());
            }
            sparseArray.put(wVar.f38149b, wVar);
        }
        f38148j = sparseArray;
    }

    w(int i11) {
        this.f38149b = i11;
    }
}
