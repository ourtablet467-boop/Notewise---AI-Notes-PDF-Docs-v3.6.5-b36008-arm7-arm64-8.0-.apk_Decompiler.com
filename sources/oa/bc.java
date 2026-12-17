package oa;

import com.revenuecat.purchases.common.networking.Xf.jYGed;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bc {
    public static int a(dx.m mVar) {
        int iOrdinal = mVar.ordinal();
        if (iOrdinal == 1) {
            return 1;
        }
        if (iOrdinal != 2) {
            return iOrdinal != 3 ? -1 : 100;
        }
        return 10;
    }

    public static String b(cy.g0 g0Var) {
        int iOrdinal = g0Var.ordinal();
        if (iOrdinal == 0) {
            return "unknown";
        }
        if (iOrdinal == 1) {
            return ao.n.COLLECTION_NAME;
        }
        if (iOrdinal == 2) {
            return ao.e.COLLECTION_NAME;
        }
        if (iOrdinal == 3) {
            return "notewise";
        }
        if (iOrdinal == 4) {
            return "unknown";
        }
        throw new IncompatibleClassChangeError();
    }

    public static String c(cy.i3 i3Var) {
        int iOrdinal = i3Var.ordinal();
        if (iOrdinal == 0) {
            return "unknown";
        }
        if (iOrdinal == 1) {
            return "template";
        }
        if (iOrdinal == 2) {
            return "unknown";
        }
        throw new IncompatibleClassChangeError();
    }

    public static String d(cy.j9 j9Var) {
        switch (j9Var) {
            case TOOL_TYPE_UNKNOWN:
            case UNRECOGNIZED:
                return "unknown";
            case TOOL_TYPE_PEN:
                return "pen";
            case TOOL_TYPE_HIGHLIGHTER:
                return "highlighter";
            case TOOL_TYPE_ERASER:
                return "eraser";
            case TOOL_TYPE_LASSO:
                return "lasso";
            case TOOL_TYPE_SHAPE:
                return "shape";
            case TOOL_TYPE_IMAGE:
                return ao.e.COLLECTION_NAME;
            case TOOL_TYPE_TEXT:
                return "text";
            case TOOL_TYPE_LIBRARY:
                return "library";
            case TOOL_TYPE_POINTER:
                return "pointer";
            case TOOL_TYPE_TABLE:
                return "table";
            case TOOL_TYPE_RULER:
                return "ruler";
            case TOOL_TYPE_AUDIO:
                return "audio";
            case TOOL_TYPE_ZOOMBOX:
                return "zoombox";
            case TOOL_TYPE_TAPE:
                return "tape";
            case TOOL_TYPE_STICKY_NOTE:
                return "sticky_note";
            case TOOL_TYPE_CREATIVE_BRUSH:
                return "creative_brush";
            case TOOL_TYPE_STICKER:
                return "sticker";
            case TOOL_TYPE_WIDGET:
                return "widget";
            default:
                throw new IncompatibleClassChangeError();
        }
    }

    public static String e(ls.a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            return "unknown";
        }
        if (iOrdinal == 1) {
            return "freeform";
        }
        if (iOrdinal == 2) {
            return "rectangle";
        }
        if (iOrdinal == 3) {
            return "unknown";
        }
        throw new IncompatibleClassChangeError();
    }

    public static String f(px.a aVar) {
        int iOrdinal = aVar.ordinal();
        if (iOrdinal == 0) {
            return "unknown";
        }
        if (iOrdinal == 1) {
            return "download";
        }
        if (iOrdinal == 2) {
            return "upload";
        }
        if (iOrdinal == 3) {
            return "unknown";
        }
        throw new IncompatibleClassChangeError();
    }

    public static String h(px.c cVar) {
        int iOrdinal = cVar.ordinal();
        if (iOrdinal == 0) {
            return "unknown";
        }
        if (iOrdinal == 1) {
            return "upsert";
        }
        if (iOrdinal == 2) {
            return "delete";
        }
        if (iOrdinal == 3) {
            return "unknown";
        }
        throw new IncompatibleClassChangeError();
    }

    public static String i(px.d dVar) {
        int iOrdinal = dVar.ordinal();
        if (iOrdinal == 0) {
            return "unknown";
        }
        if (iOrdinal == 1) {
            return "pending";
        }
        if (iOrdinal == 2) {
            return "in_progress";
        }
        if (iOrdinal == 3) {
            return "completed";
        }
        if (iOrdinal == 4) {
            return "error";
        }
        if (iOrdinal == 5) {
            return "unknown";
        }
        throw new IncompatibleClassChangeError();
    }

    public static String g(px.b bVar) {
        int iOrdinal = bVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal == 3) {
                        return jYGed.xrVAYs;
                    }
                    if (iOrdinal != 4) {
                        throw new IncompatibleClassChangeError();
                    }
                    return "unknown";
                }
                return "delete";
            }
            return "create";
        }
        return "unknown";
    }
}
