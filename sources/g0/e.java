package g0;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends ViewGroup.MarginLayoutParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f19570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f19571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f19572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19575f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19576g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f19577h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f19578i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f19579j;
    public View k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f19580l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f19581m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f19582n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f19583o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f19584p;

    public e() {
        super(-2, -2);
        this.f19571b = false;
        this.f19572c = 0;
        this.f19573d = 0;
        this.f19574e = -1;
        this.f19575f = -1;
        this.f19576g = 0;
        this.f19577h = 0;
        this.f19584p = new Rect();
    }

    public final boolean a(int i11) {
        if (i11 == 0) {
            return this.f19581m;
        }
        if (i11 != 1) {
            return false;
        }
        return this.f19582n;
    }

    public final void b(b bVar) {
        b bVar2 = this.f19570a;
        if (bVar2 != bVar) {
            if (bVar2 != null) {
                bVar2.j();
            }
            this.f19570a = bVar;
            this.f19571b = true;
            if (bVar != null) {
                bVar.g(this);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public e(Context context, AttributeSet attributeSet) {
        b bVar;
        super(context, attributeSet);
        this.f19571b = false;
        this.f19572c = 0;
        this.f19573d = 0;
        this.f19574e = -1;
        this.f19575f = -1;
        this.f19576g = 0;
        this.f19577h = 0;
        this.f19584p = new Rect();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f0.a.f18725b);
        this.f19572c = typedArrayObtainStyledAttributes.getInteger(0, 0);
        this.f19575f = typedArrayObtainStyledAttributes.getResourceId(1, -1);
        this.f19573d = typedArrayObtainStyledAttributes.getInteger(2, 0);
        this.f19574e = typedArrayObtainStyledAttributes.getInteger(6, -1);
        this.f19576g = typedArrayObtainStyledAttributes.getInt(5, 0);
        this.f19577h = typedArrayObtainStyledAttributes.getInt(4, 0);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(3);
        this.f19571b = zHasValue;
        if (zHasValue) {
            String string = typedArrayObtainStyledAttributes.getString(3);
            String str = CoordinatorLayout.f725u;
            if (TextUtils.isEmpty(string)) {
                bVar = null;
            } else {
                if (string.startsWith(".")) {
                    string = context.getPackageName() + string;
                } else if (string.indexOf(46) < 0) {
                    String str2 = CoordinatorLayout.f725u;
                    if (!TextUtils.isEmpty(str2)) {
                        string = str2 + '.' + string;
                    }
                }
                try {
                    ThreadLocal threadLocal = CoordinatorLayout.f727w;
                    Map map = (Map) threadLocal.get();
                    if (map == null) {
                        map = new HashMap();
                        threadLocal.set(map);
                    }
                    Constructor<?> constructor = (Constructor) map.get(string);
                    if (constructor == null) {
                        constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.f726v);
                        constructor.setAccessible(true);
                        map.put(string, constructor);
                    }
                    bVar = (b) constructor.newInstance(context, attributeSet);
                } catch (Exception e10) {
                    throw new RuntimeException(df.f.k("Could not inflate Behavior subclass ", string), e10);
                }
            }
            this.f19570a = bVar;
        }
        typedArrayObtainStyledAttributes.recycle();
        b bVar2 = this.f19570a;
        if (bVar2 != null) {
            bVar2.g(this);
        }
    }

    public e(e eVar) {
        super((ViewGroup.MarginLayoutParams) eVar);
        this.f19571b = false;
        this.f19572c = 0;
        this.f19573d = 0;
        this.f19574e = -1;
        this.f19575f = -1;
        this.f19576g = 0;
        this.f19577h = 0;
        this.f19584p = new Rect();
    }

    public e(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.f19571b = false;
        this.f19572c = 0;
        this.f19573d = 0;
        this.f19574e = -1;
        this.f19575f = -1;
        this.f19576g = 0;
        this.f19577h = 0;
        this.f19584p = new Rect();
    }

    public e(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.f19571b = false;
        this.f19572c = 0;
        this.f19573d = 0;
        this.f19574e = -1;
        this.f19575f = -1;
        this.f19576g = 0;
        this.f19577h = 0;
        this.f19584p = new Rect();
    }
}
