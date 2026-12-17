package v0;

import android.os.Bundle;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeProvider;
import com.yygg.note.app.R;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final View.AccessibilityDelegate f41794c = new View.AccessibilityDelegate();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View.AccessibilityDelegate f41795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f41796b;

    public b() {
        this(f41794c);
    }

    public boolean a(View view, AccessibilityEvent accessibilityEvent) {
        return this.f41795a.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public rt.a b(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.f41795a.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return new rt.a(accessibilityNodeProvider, 20);
        }
        return null;
    }

    public void c(View view, AccessibilityEvent accessibilityEvent) {
        this.f41795a.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void d(View view, w0.d dVar) {
        this.f41795a.onInitializeAccessibilityNodeInfo(view, dVar.f43731a);
    }

    public void e(View view, AccessibilityEvent accessibilityEvent) {
        this.f41795a.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.f41795a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public boolean g(View view, int i11, Bundle bundle) {
        ClickableSpan[] clickableSpanArr;
        boolean zPerformAccessibilityAction;
        WeakReference weakReference;
        ClickableSpan clickableSpan;
        List list = (List) view.getTag(R.id.tag_accessibility_actions);
        if (list == null) {
            list = Collections.EMPTY_LIST;
        }
        boolean z5 = false;
        int i12 = 0;
        while (true) {
            clickableSpanArr = null;
            if (i12 < list.size()) {
                w0.c cVar = (w0.c) list.get(i12);
                if (cVar.a() == i11) {
                    Class cls = cVar.f43729c;
                    w0.m mVar = cVar.f43730d;
                    if (mVar != null) {
                        if (cls != null) {
                            try {
                                if (cls.getDeclaredConstructor(null).newInstance(null) == null) {
                                    throw null;
                                }
                                throw new ClassCastException();
                            } catch (Exception unused) {
                            }
                        }
                        zPerformAccessibilityAction = mVar.a(view);
                        break;
                    }
                } else {
                    i12++;
                }
            }
            zPerformAccessibilityAction = false;
            break;
        }
        if (!zPerformAccessibilityAction) {
            zPerformAccessibilityAction = this.f41795a.performAccessibilityAction(view, i11, bundle);
        }
        if (!zPerformAccessibilityAction && i11 == R.id.accessibility_action_clickable_span && bundle != null) {
            int i13 = bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1);
            SparseArray sparseArray = (SparseArray) view.getTag(R.id.tag_accessibility_clickable_spans);
            if (sparseArray == null || (weakReference = (WeakReference) sparseArray.get(i13)) == null || (clickableSpan = (ClickableSpan) weakReference.get()) == null) {
                break;
            }
            CharSequence text = view.createAccessibilityNodeInfo().getText();
            if (text instanceof Spanned) {
                clickableSpanArr = (ClickableSpan[]) ((Spanned) text).getSpans(0, text.length(), ClickableSpan.class);
            }
            int i14 = 0;
            while (true) {
                if (clickableSpanArr == null || i14 >= clickableSpanArr.length) {
                    break;
                    break;
                }
                if (clickableSpan.equals(clickableSpanArr[i14])) {
                    clickableSpan.onClick(view);
                    z5 = true;
                    break;
                }
                i14++;
            }
            zPerformAccessibilityAction = z5;
        }
        return zPerformAccessibilityAction;
    }

    public void h(View view, int i11) {
        this.f41795a.sendAccessibilityEvent(view, i11);
    }

    public void i(View view, AccessibilityEvent accessibilityEvent) {
        this.f41795a.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }

    public b(View.AccessibilityDelegate accessibilityDelegate) {
        this.f41795a = accessibilityDelegate;
        this.f41796b = new a(this);
    }
}
