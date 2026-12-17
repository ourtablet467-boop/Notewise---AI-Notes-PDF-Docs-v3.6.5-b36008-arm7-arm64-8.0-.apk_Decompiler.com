package ar;

import com.yygg.note.app.api.dto.proto.a0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f1409a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int[] f1410b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int[] f1411c;

    static {
        int[] iArr = new int[com.yygg.note.app.api.dto.proto.d.values().length];
        f1411c = iArr;
        try {
            iArr[com.yygg.note.app.api.dto.proto.d.WIRE_AI_ERROR_INTERNAL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f1411c[com.yygg.note.app.api.dto.proto.d.WIRE_AI_ERROR_UNKNOWN.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f1411c[com.yygg.note.app.api.dto.proto.d.UNRECOGNIZED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f1411c[com.yygg.note.app.api.dto.proto.d.WIRE_AI_ERROR_DEPRECATED_API.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f1411c[com.yygg.note.app.api.dto.proto.d.WIRE_AI_ERROR_NO_AI_ACCESS.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f1411c[com.yygg.note.app.api.dto.proto.d.WIRE_AI_ERROR_NO_AI_USAGE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f1411c[com.yygg.note.app.api.dto.proto.d.WIRE_AI_ERROR_NOTE_NOT_FOUND.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f1411c[com.yygg.note.app.api.dto.proto.d.WIRE_AI_ERROR_SESSION_NOT_FOUND.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f1411c[com.yygg.note.app.api.dto.proto.d.WIRE_AI_ERROR_NOTE_TOO_MANY_PAGES.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f1411c[com.yygg.note.app.api.dto.proto.d.WIRE_AI_ERROR_NOTE_CONTENT_TOO_LARGE.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f1411c[com.yygg.note.app.api.dto.proto.d.WIRE_AI_ERROR_NOTE_CONTENT_EMPTY.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        int[] iArr2 = new int[a0.values().length];
        f1410b = iArr2;
        try {
            iArr2[a0.WIRE_AI_WARNING_NOTE_TOO_MANY_PAGES.ordinal()] = 1;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            f1410b[a0.WIRE_AI_WARNING_NOTE_CONTENT_TOO_LARGE.ordinal()] = 2;
        } catch (NoSuchFieldError unused13) {
        }
        try {
            f1410b[a0.WIRE_AI_WARNING_NOTE_CONTENT_EMPTY.ordinal()] = 3;
        } catch (NoSuchFieldError unused14) {
        }
        try {
            f1410b[a0.WIRE_AI_WARNING_UNKNOWN.ordinal()] = 4;
        } catch (NoSuchFieldError unused15) {
        }
        try {
            f1410b[a0.UNRECOGNIZED.ordinal()] = 5;
        } catch (NoSuchFieldError unused16) {
        }
        int[] iArr3 = new int[h.values().length];
        f1409a = iArr3;
        try {
            iArr3[0] = 1;
        } catch (NoSuchFieldError unused17) {
        }
        try {
            f1409a[1] = 2;
        } catch (NoSuchFieldError unused18) {
        }
    }
}
