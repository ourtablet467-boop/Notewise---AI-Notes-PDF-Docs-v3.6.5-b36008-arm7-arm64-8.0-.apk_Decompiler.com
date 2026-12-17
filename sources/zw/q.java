package zw;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f48128a;

    static {
        int[] iArr = new int[com.yygg.note.app.api.dto.proto.a.values().length];
        f48128a = iArr;
        try {
            iArr[com.yygg.note.app.api.dto.proto.a.UNRECOGNIZED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f48128a[com.yygg.note.app.api.dto.proto.a.WIRE_ACTIVATE_BUSINESS_UNLIMITED_LICENSE_ERROR_UNKNOWN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f48128a[com.yygg.note.app.api.dto.proto.a.WIRE_ACTIVATE_BUSINESS_UNLIMITED_LICENSE_ERROR_INVALID_LICENSE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f48128a[com.yygg.note.app.api.dto.proto.a.WIRE_ACTIVATE_BUSINESS_UNLIMITED_LICENSE_ERROR_LICENSE_EXHAUSTED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
