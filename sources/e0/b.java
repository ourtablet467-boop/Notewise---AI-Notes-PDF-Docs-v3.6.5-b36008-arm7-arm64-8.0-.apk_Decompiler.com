package e0;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class b extends View {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f17380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Context f17382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b0.i f17383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f17384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f17385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public HashMap f17386h;

    public b(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17380b = new int[32];
        this.f17386h = new HashMap();
        this.f17382d = context;
        g(attributeSet);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    public final void a(String str) {
        int identifier;
        HashMap map;
        Context context = this.f17382d;
        if (str != null) {
            if (str.length() != 0 && context != null) {
                String strTrim = str.trim();
                ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
                if (!isInEditMode() || constraintLayout == null) {
                    identifier = 0;
                } else {
                    Object obj = (strTrim == null || (map = constraintLayout.f721n) == null || !map.containsKey(strTrim)) ? null : constraintLayout.f721n.get(strTrim);
                    if (obj instanceof Integer) {
                        identifier = ((Integer) obj).intValue();
                    } else {
                        identifier = 0;
                    }
                }
                if (identifier == 0 && constraintLayout != null) {
                    identifier = f(constraintLayout, strTrim);
                }
                if (identifier == 0) {
                    try {
                        identifier = p.class.getField(strTrim).getInt(null);
                    } catch (Exception unused) {
                    }
                }
                if (identifier == 0) {
                    identifier = context.getResources().getIdentifier(strTrim, DiagnosticsEntry.ID_KEY, context.getPackageName());
                }
                if (identifier != 0) {
                    this.f17386h.put(Integer.valueOf(identifier), strTrim);
                    b(identifier);
                }
            }
        }
    }

    public final void b(int i11) {
        if (i11 == getId()) {
            return;
        }
        int i12 = this.f17381c + 1;
        int[] iArr = this.f17380b;
        if (i12 > iArr.length) {
            this.f17380b = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f17380b;
        int i13 = this.f17381c;
        iArr2[i13] = i11;
        this.f17381c = i13 + 1;
    }

    public final void c(String str) {
        if (str != null) {
            if (str.length() != 0 && this.f17382d != null) {
                String strTrim = str.trim();
                ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
                if (constraintLayout == null) {
                    return;
                }
                int childCount = constraintLayout.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = constraintLayout.getChildAt(i11);
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    if ((layoutParams instanceof d) && strTrim.equals(((d) layoutParams).Y)) {
                        if (childAt.getId() != -1) {
                            b(childAt.getId());
                        }
                    }
                }
            }
        }
    }

    public final void d(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i11 = 0; i11 < this.f17381c; i11++) {
            View view = (View) constraintLayout.f710b.get(this.f17380b[i11]);
            if (view != null) {
                view.setVisibility(visibility);
                if (elevation > 0.0f) {
                    view.setTranslationZ(view.getTranslationZ() + elevation);
                }
            }
        }
    }

    public void e(ConstraintLayout constraintLayout) {
    }

    public final int f(ConstraintLayout constraintLayout, String str) {
        Resources resources;
        String resourceEntryName;
        if (str != null && (resources = this.f17382d.getResources()) != null) {
            int childCount = constraintLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = constraintLayout.getChildAt(i11);
                if (childAt.getId() != -1) {
                    try {
                        resourceEntryName = resources.getResourceEntryName(childAt.getId());
                    } catch (Resources.NotFoundException unused) {
                        resourceEntryName = null;
                    }
                    if (str.equals(resourceEntryName)) {
                        return childAt.getId();
                    }
                }
            }
        }
        return 0;
    }

    public void g(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, q.f17535b);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == 35) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f17384f = string;
                    setIds(string);
                } else if (index == 36) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f17385g = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f17380b, this.f17381c);
    }

    public abstract void h(b0.d dVar, boolean z5);

    public final void i() {
        if (this.f17383e == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof d) {
            ((d) layoutParams).f17417p0 = this.f17383e;
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f17384f;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f17385g;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        setMeasuredDimension(0, 0);
    }

    public void setIds(String str) {
        this.f17384f = str;
        if (str == null) {
            return;
        }
        int i11 = 0;
        this.f17381c = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i11);
            if (iIndexOf == -1) {
                a(str.substring(i11));
                return;
            } else {
                a(str.substring(i11, iIndexOf));
                i11 = iIndexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f17385g = str;
        if (str == null) {
            return;
        }
        int i11 = 0;
        this.f17381c = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i11);
            if (iIndexOf == -1) {
                c(str.substring(i11));
                return;
            } else {
                c(str.substring(i11, iIndexOf));
                i11 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f17384f = null;
        this.f17381c = 0;
        for (int i11 : iArr) {
            b(i11);
        }
    }

    @Override // android.view.View
    public final void setTag(int i11, Object obj) {
        super.setTag(i11, obj);
        if (obj == null && this.f17384f == null) {
            b(i11);
        }
    }
}
