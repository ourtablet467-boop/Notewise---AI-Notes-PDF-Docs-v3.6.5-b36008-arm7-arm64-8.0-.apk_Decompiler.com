package hr;

import com.yygg.note.app.api.dto.proto.t;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f22485a;

    static {
        int[] iArr = new int[t.d.b.values().length];
        f22485a = iArr;
        try {
            iArr[t.d.b.WIRE_TEXT_DISPLAY_TYPE_PLAINTEXT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f22485a[t.d.b.WIRE_TEXT_DISPLAY_TYPE_GENERATE_PODCAST.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f22485a[t.d.b.WIRE_TEXT_DISPLAY_TYPE_GENERATE_QUIZ.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f22485a[t.d.b.WIRE_TEXT_DISPLAY_TYPE_UNKNOWN.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f22485a[t.d.b.UNRECOGNIZED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
