package pp;

import com.google.protobuf.e1;
import com.google.protobuf.e2;
import com.google.protobuf.h0;
import com.google.protobuf.k0;
import com.google.protobuf.l0;
import com.google.protobuf.x1;
import cy.f2;
import cy.fa;
import cy.g2;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends l0 implements x1 {
    private static final l DEFAULT_INSTANCE;
    public static final int FILTER_FIELD_NUMBER = 1;
    public static final int FOLDER_HISTORY_FIELD_NUMBER = 6;
    public static final int HOME_TAB_FIELD_NUMBER = 8;
    public static final int IS_CHECKING_CREATE_NOTE_ELIGIBILITY_FIELD_NUMBER = 17;
    public static final int IS_CREATING_NEW_NOTE_FIELD_NUMBER = 16;
    public static final int IS_GOOGLE_PLAY_AVAILABLE_FIELD_NUMBER = 12;
    public static final int IS_INITIALIZING_FIELD_NUMBER = 7;
    public static final int IS_IN_SELECTION_MODE_FIELD_NUMBER = 9;
    public static final int IS_LOADING_FIELD_NUMBER = 5;
    private static volatile e2 PARSER = null;
    public static final int RECYCLE_BIN_SORT_OPTION_FIELD_NUMBER = 4;
    public static final int SELECTED_FOLDER_ID_FIELD_NUMBER = 10;
    public static final int SELECTED_NOTE_ID_FIELD_NUMBER = 11;
    public static final int SELECTED_TAG_ID_FIELD_NUMBER = 18;
    public static final int SHARED_NOTES_SORT_OPTION_FIELD_NUMBER = 3;
    public static final int SHOULD_SHOW_PDF_POPUP_FIELD_NUMBER = 15;
    public static final int SORT_OPTION_FIELD_NUMBER = 2;
    public static final int TOTAL_NOTE_COUNT_FIELD_NUMBER = 13;
    public static final int VIEW_MODE_FIELD_NUMBER = 14;
    private int bitField0_;
    private i filter_;
    private int homeTab_;
    private boolean isCheckingCreateNoteEligibility_;
    private boolean isCreatingNewNote_;
    private boolean isGooglePlayAvailable_;
    private boolean isInSelectionMode_;
    private boolean isInitializing_;
    private boolean isLoading_;
    private fa recycleBinSortOption_;
    private fa sharedNotesSortOption_;
    private boolean shouldShowPdfPopup_;
    private fa sortOption_;
    private int totalNoteCount_;
    private int viewMode_;
    private e1 folderHistory_ = l0.emptyProtobufList();
    private e1 selectedFolderId_ = l0.emptyProtobufList();
    private e1 selectedNoteId_ = l0.emptyProtobufList();
    private String selectedTagId_ = "";

    static {
        l lVar = new l();
        DEFAULT_INSTANCE = lVar;
        l0.registerDefaultInstance(l.class, lVar);
    }

    public static void A(l lVar, boolean z5) {
        lVar.isLoading_ = z5;
    }

    public static void B(l lVar, fa faVar) {
        lVar.getClass();
        faVar.getClass();
        lVar.recycleBinSortOption_ = faVar;
        lVar.bitField0_ |= 8;
    }

    public static void C(String str, l lVar) {
        lVar.getClass();
        str.getClass();
        lVar.bitField0_ |= 64;
        lVar.selectedTagId_ = str;
    }

    public static void D(l lVar, fa faVar) {
        lVar.getClass();
        faVar.getClass();
        lVar.sharedNotesSortOption_ = faVar;
        lVar.bitField0_ |= 4;
    }

    public static void E(l lVar, boolean z5) {
        lVar.shouldShowPdfPopup_ = z5;
    }

    public static void F(l lVar, fa faVar) {
        lVar.getClass();
        faVar.getClass();
        lVar.sortOption_ = faVar;
        lVar.bitField0_ |= 2;
    }

    public static void G(l lVar, int i11) {
        lVar.bitField0_ |= 32;
        lVar.totalNoteCount_ = i11;
    }

    public static void H(l lVar, g2 g2Var) {
        lVar.getClass();
        lVar.viewMode_ = g2Var.getNumber();
    }

    public static k d0() {
        return (k) DEFAULT_INSTANCE.createBuilder();
    }

    public static void l(l lVar, ArrayList arrayList) {
        e1 e1Var = lVar.folderHistory_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            lVar.folderHistory_ = l0.mutableCopy(e1Var);
        }
        com.google.protobuf.c.addAll(arrayList, lVar.folderHistory_);
    }

    public static void m(l lVar, HashSet hashSet) {
        e1 e1Var = lVar.selectedFolderId_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            lVar.selectedFolderId_ = l0.mutableCopy(e1Var);
        }
        com.google.protobuf.c.addAll(hashSet, lVar.selectedFolderId_);
    }

    public static void n(l lVar, HashSet hashSet) {
        e1 e1Var = lVar.selectedNoteId_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            lVar.selectedNoteId_ = l0.mutableCopy(e1Var);
        }
        com.google.protobuf.c.addAll(hashSet, lVar.selectedNoteId_);
    }

    public static void o(l lVar, f2 f2Var) {
        lVar.getClass();
        f2Var.getClass();
        e1 e1Var = lVar.folderHistory_;
        if (!((com.google.protobuf.d) e1Var).f9816b) {
            lVar.folderHistory_ = l0.mutableCopy(e1Var);
        }
        lVar.folderHistory_.add(f2Var);
    }

    public static void p(l lVar) {
        lVar.getClass();
        lVar.folderHistory_ = l0.emptyProtobufList();
    }

    public static void q(l lVar) {
        lVar.getClass();
        lVar.selectedFolderId_ = l0.emptyProtobufList();
    }

    public static void r(l lVar) {
        lVar.getClass();
        lVar.selectedNoteId_ = l0.emptyProtobufList();
    }

    public static void s(l lVar) {
        lVar.bitField0_ &= -65;
        lVar.selectedTagId_ = DEFAULT_INSTANCE.selectedTagId_;
    }

    public static void t(l lVar, i iVar) {
        lVar.getClass();
        iVar.getClass();
        lVar.filter_ = iVar;
        lVar.bitField0_ |= 1;
    }

    public static void u(l lVar, j jVar) {
        lVar.getClass();
        lVar.homeTab_ = jVar.getNumber();
    }

    public static void v(l lVar, boolean z5) {
        lVar.isCheckingCreateNoteEligibility_ = z5;
    }

    public static void w(l lVar, boolean z5) {
        lVar.isCreatingNewNote_ = z5;
    }

    public static void x(l lVar, boolean z5) {
        lVar.bitField0_ |= 16;
        lVar.isGooglePlayAvailable_ = z5;
    }

    public static void y(l lVar, boolean z5) {
        lVar.isInSelectionMode_ = z5;
    }

    public static void z(l lVar, boolean z5) {
        lVar.isInitializing_ = z5;
    }

    public final i I() {
        i iVarM = this.filter_;
        if (iVarM == null) {
            iVarM = i.m();
        }
        return iVarM;
    }

    public final f2 J(int i11) {
        return (f2) this.folderHistory_.get(i11);
    }

    public final int K() {
        return this.folderHistory_.size();
    }

    public final e1 L() {
        return this.folderHistory_;
    }

    public final j M() {
        j jVar;
        int i11 = this.homeTab_;
        if (i11 == 0) {
            jVar = j.HOME_TAB_UNKNOWN;
        } else if (i11 == 1) {
            jVar = j.HOME_TAB_HOME;
        } else if (i11 == 2) {
            jVar = j.HOME_TAB_SHARED;
        } else if (i11 != 3) {
            jVar = i11 != 4 ? null : j.HOME_TAB_RECYCLE_BIN;
        } else {
            jVar = j.HOME_TAB_MARKETPLACE;
        }
        if (jVar == null) {
            jVar = j.UNRECOGNIZED;
        }
        return jVar;
    }

    public final boolean N() {
        return this.isCheckingCreateNoteEligibility_;
    }

    public final boolean O() {
        return this.isCreatingNewNote_;
    }

    public final boolean P() {
        return this.isInSelectionMode_;
    }

    public final boolean Q() {
        return this.isInitializing_;
    }

    public final boolean R() {
        return this.isLoading_;
    }

    public final fa S() {
        fa faVarO = this.recycleBinSortOption_;
        if (faVarO == null) {
            faVarO = fa.o();
        }
        return faVarO;
    }

    public final int T() {
        return this.selectedFolderId_.size();
    }

    public final e1 U() {
        return this.selectedFolderId_;
    }

    public final int V() {
        return this.selectedNoteId_.size();
    }

    public final e1 W() {
        return this.selectedNoteId_;
    }

    public final String X() {
        return this.selectedTagId_;
    }

    public final fa Y() {
        fa faVarO = this.sharedNotesSortOption_;
        if (faVarO == null) {
            faVarO = fa.o();
        }
        return faVarO;
    }

    public final fa Z() {
        fa faVarO = this.sortOption_;
        if (faVarO == null) {
            faVarO = fa.o();
        }
        return faVarO;
    }

    public final int a0() {
        return this.totalNoteCount_;
    }

    public final g2 b0() {
        g2 g2VarA = g2.a(this.viewMode_);
        if (g2VarA == null) {
            g2VarA = g2.UNRECOGNIZED;
        }
        return g2VarA;
    }

    public final boolean c0() {
        return (this.bitField0_ & 64) != 0;
    }

    @Override // com.google.protobuf.l0
    public final Object dynamicMethod(k0 k0Var, Object obj, Object obj2) {
        e2 h0Var;
        switch (k0Var.ordinal()) {
            case 0:
                return (byte) 1;
            case 1:
                return null;
            case 2:
                return l0.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0012\u0000\u0001\u0001\u0012\u0012\u0000\u0003\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005\u0007\u0006\u001b\u0007\u0007\b\f\t\u0007\nȚ\u000bȚ\fဇ\u0004\rင\u0005\u000e\f\u000f\u0007\u0010\u0007\u0011\u0007\u0012ለ\u0006", new Object[]{"bitField0_", "filter_", "sortOption_", "sharedNotesSortOption_", "recycleBinSortOption_", "isLoading_", "folderHistory_", f2.class, "isInitializing_", "homeTab_", "isInSelectionMode_", "selectedFolderId_", "selectedNoteId_", "isGooglePlayAvailable_", "totalNoteCount_", "viewMode_", "shouldShowPdfPopup_", "isCreatingNewNote_", "isCheckingCreateNoteEligibility_", "selectedTagId_"});
            case 3:
                return new l();
            case 4:
                return new k(DEFAULT_INSTANCE);
            case 5:
                return DEFAULT_INSTANCE;
            case 6:
                e2 e2Var = PARSER;
                if (e2Var != null) {
                    return e2Var;
                }
                synchronized (l.class) {
                    try {
                        h0Var = PARSER;
                        if (h0Var == null) {
                            h0Var = new h0(DEFAULT_INSTANCE);
                            PARSER = h0Var;
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return h0Var;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
