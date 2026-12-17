package v0;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import com.yygg.note.app.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakHashMap f41885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f41886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f41887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f41888d = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final c0 f41889e = new c0();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e0 f41890f = new e0();

    public static v0 a(View view) {
        if (f41885a == null) {
            f41885a = new WeakHashMap();
        }
        v0 v0Var = (v0) f41885a.get(view);
        if (v0Var == null) {
            v0Var = new v0(view);
            f41885a.put(view, v0Var);
        }
        return v0Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static boolean b(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT < 28) {
            ArrayList arrayList = p0.f41880d;
            p0 p0Var = (p0) view.getTag(R.id.tag_unhandled_key_event_manager);
            if (p0Var == null) {
                p0Var = new p0();
                p0Var.f41881a = null;
                p0Var.f41882b = null;
                p0Var.f41883c = null;
                view.setTag(R.id.tag_unhandled_key_event_manager, p0Var);
            }
            if (keyEvent.getAction() == 0) {
                WeakHashMap weakHashMap = p0Var.f41881a;
                if (weakHashMap != null) {
                    weakHashMap.clear();
                }
                ArrayList arrayList2 = p0.f41880d;
                if (!arrayList2.isEmpty()) {
                    synchronized (arrayList2) {
                        try {
                            if (p0Var.f41881a == null) {
                                p0Var.f41881a = new WeakHashMap();
                            }
                            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                                ArrayList arrayList3 = p0.f41880d;
                                View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                                if (view2 == null) {
                                    arrayList3.remove(size);
                                } else {
                                    p0Var.f41881a.put(view2, Boolean.TRUE);
                                    for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                        p0Var.f41881a.put((View) parent, Boolean.TRUE);
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
            View viewA = p0Var.a(view);
            if (keyEvent.getAction() == 0) {
                int keyCode = keyEvent.getKeyCode();
                if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                    if (p0Var.f41882b == null) {
                        p0Var.f41882b = new SparseArray();
                    }
                    p0Var.f41882b.put(keyCode, new WeakReference(viewA));
                }
            }
            if (viewA != null) {
                return true;
            }
        }
        return false;
    }

    public static View.AccessibilityDelegate c(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return m0.a(view);
        }
        if (!f41887c) {
            if (f41886b == null) {
                try {
                    Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                    f41886b = declaredField;
                    declaredField.setAccessible(true);
                } catch (Throwable unused) {
                    f41887c = true;
                }
            }
            try {
                Object obj = f41886b.get(view);
                if (obj instanceof View.AccessibilityDelegate) {
                    return (View.AccessibilityDelegate) obj;
                }
            } catch (Throwable unused2) {
                f41887c = true;
            }
        }
        return null;
    }

    public static CharSequence d(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = l0.a(view);
        } else {
            tag = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    public static ArrayList e(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList == null) {
            arrayList = new ArrayList();
            view.setTag(R.id.tag_accessibility_actions, arrayList);
        }
        return arrayList;
    }

    public static String[] f(p.u uVar) {
        return Build.VERSION.SDK_INT >= 31 ? o0.a(uVar) : (String[]) uVar.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static w1 g(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return n0.b(view);
        }
        Context context = view.getContext();
        while (true) {
            Context context2 = context;
            if (!(context2 instanceof ContextWrapper)) {
                return null;
            }
            if (context2 instanceof Activity) {
                Window window = ((Activity) context2).getWindow();
                if (window != null) {
                    return new w1(window, view);
                }
                return null;
            }
            context = ((ContextWrapper) context2).getBaseContext();
        }
    }

    public static void h(View view, int i11) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z5 = d(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            int i12 = 32;
            if (view.getAccessibilityLiveRegion() != 0 || z5) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                if (!z5) {
                    i12 = 2048;
                }
                accessibilityEventObtain.setEventType(i12);
                accessibilityEventObtain.setContentChangeTypes(i11);
                if (z5) {
                    accessibilityEventObtain.getText().add(d(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i11 != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i11);
                        return;
                    } catch (AbstractMethodError unused) {
                        view.getParent().getClass();
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i11);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(d(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static g i(View view, g gVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(gVar);
            view.getClass();
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return o0.b(view, gVar);
        }
        y0.j jVar = (y0.j) view.getTag(R.id.tag_on_receive_content_listener);
        v vVar = f41889e;
        if (jVar == null) {
            if (view instanceof v) {
                vVar = (v) view;
            }
            return vVar.a(gVar);
        }
        g gVarA = y0.j.a(view, gVar);
        if (gVarA == null) {
            return null;
        }
        if (view instanceof v) {
            vVar = (v) view;
        }
        return vVar.a(gVarA);
    }

    public static void j(View view, int i11) {
        ArrayList arrayListE = e(view);
        for (int i12 = 0; i12 < arrayListE.size(); i12++) {
            if (((w0.c) arrayListE.get(i12)).a() == i11) {
                arrayListE.remove(i12);
                return;
            }
        }
    }

    public static void k(View view, w0.c cVar, w0.m mVar) {
        b bVar;
        w0.c cVar2 = new w0.c(null, cVar.f43728b, null, mVar, cVar.f43729c);
        View.AccessibilityDelegate accessibilityDelegateC = c(view);
        if (accessibilityDelegateC == null) {
            bVar = null;
        } else {
            bVar = accessibilityDelegateC instanceof a ? ((a) accessibilityDelegateC).f41789a : new b(accessibilityDelegateC);
        }
        if (bVar == null) {
            bVar = new b();
        }
        m(view, bVar);
        j(view, cVar2.a());
        e(view).add(cVar2);
        h(view, 0);
    }

    public static void l(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i11) {
        if (Build.VERSION.SDK_INT >= 29) {
            m0.b(view, context, iArr, attributeSet, typedArray, i11, 0);
        }
    }

    public static void m(View view, b bVar) {
        if (bVar == null && (c(view) instanceof a)) {
            bVar = new b();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(bVar == null ? null : bVar.f41796b);
    }

    public static void n(View view, CharSequence charSequence) {
        new d0(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).g(view, charSequence);
        e0 e0Var = f41890f;
        if (charSequence == null) {
            e0Var.f41814b.remove(view);
            view.removeOnAttachStateChangeListener(e0Var);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(e0Var);
        } else {
            e0Var.f41814b.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(e0Var);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(e0Var);
            }
        }
    }
}
