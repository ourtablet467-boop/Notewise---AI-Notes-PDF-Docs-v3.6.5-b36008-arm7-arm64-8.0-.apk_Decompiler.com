package w0;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import com.huawei.hms.feature.dynamic.ModuleCopy;
import com.huawei.hms.network.embedded.b2;
import com.huawei.hms.network.embedded.l9;
import com.huawei.hms.network.embedded.p9;
import com.huawei.hms.network.embedded.va;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c f43717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final c f43718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f43719g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f43720h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f43721i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final c f43722j;
    public static final c k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c f43723l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f43724m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f43725n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final c f43726o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f43727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f43728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f43729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f43730d;

    static {
        new c(1, (String) null);
        new c(2, (String) null);
        new c(4, (String) null);
        new c(8, (String) null);
        f43717e = new c(16, (String) null);
        new c(32, (String) null);
        new c(64, (String) null);
        new c(128, (String) null);
        new c(256, f.class);
        new c(512, f.class);
        new c(1024, g.class);
        new c(ModuleCopy.f10510b, g.class);
        f43718f = new c(p9.b.k, (String) null);
        f43719g = new c(8192, (String) null);
        new c(16384, (String) null);
        new c(b2.f11821e, (String) null);
        new c(va.f14034h, (String) null);
        new c(131072, k.class);
        f43720h = new c(l9.f12755p, (String) null);
        f43721i = new c(524288, (String) null);
        f43722j = new c(1048576, (String) null);
        new c(com.huawei.hms.network.embedded.k.e.f12587b, l.class);
        int i11 = Build.VERSION.SDK_INT;
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        k = new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, i.class);
        f43723l = new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        f43724m = new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        new c(i11 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
        new c(i11 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
        new c(i11 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
        new c(i11 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        f43725n = new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, j.class);
        new c(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, h.class);
        new c(i11 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
        new c(i11 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
        new c(i11 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
        new c(i11 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        new c(i11 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
        new c(i11 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
        new c(i11 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
        new c(i11 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
        f43726o = new c(i11 >= 34 ? e.a.b() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
    }

    public c(int i11, String str) {
        this(null, i11, str, null, null);
    }

    public final int a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f43727a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof c)) {
            Object obj2 = ((c) obj).f43727a;
            Object obj3 = this.f43727a;
            if (obj3 == null) {
                if (obj2 != null) {
                    return false;
                }
            } else if (!obj3.equals(obj2)) {
                return false;
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f43727a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AccessibilityActionCompat: ");
        String strD = d.d(this.f43728b);
        if (strD.equals("ACTION_UNKNOWN")) {
            Object obj = this.f43727a;
            if (((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel() != null) {
                strD = ((AccessibilityNodeInfo.AccessibilityAction) obj).getLabel().toString();
            }
        }
        sb2.append(strD);
        return sb2.toString();
    }

    public c(int i11, Class cls) {
        this(null, i11, null, null, cls);
    }

    public c(Object obj, int i11, CharSequence charSequence, m mVar, Class cls) {
        this.f43728b = i11;
        this.f43730d = mVar;
        if (obj == null) {
            this.f43727a = new AccessibilityNodeInfo.AccessibilityAction(i11, charSequence);
        } else {
            this.f43727a = obj;
        }
        this.f43729c = cls;
    }
}
