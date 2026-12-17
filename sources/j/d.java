package j;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.yygg.note.app.R;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final int A;
    public final int B;
    public final int C;
    public final boolean D;
    public final ii.b E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f24237a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f24238b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f24239c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CharSequence f24240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public CharSequence f24241e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public AlertController$RecycleListView f24242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f24243g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Button f24245i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f24246j;
    public Message k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Button f24247l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f24248m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Message f24249n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Button f24250o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f24251p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Message f24252q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public NestedScrollView f24253r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Drawable f24254s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ImageView f24255t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public TextView f24256u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public TextView f24257v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public View f24258w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ListAdapter f24259x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f24261z;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f24244h = false;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f24260y = -1;
    public final com.google.android.material.datepicker.l F = new com.google.android.material.datepicker.l(this, 2);

    public d(Context context, f fVar, Window window) {
        this.f24237a = context;
        this.f24238b = fVar;
        this.f24239c = window;
        ii.b bVar = new ii.b();
        bVar.f23371b = new WeakReference(fVar);
        this.E = bVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, i.a.f22645e, R.attr.alertDialogStyle, 0);
        this.f24261z = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.getResourceId(2, 0);
        this.A = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.B = typedArrayObtainStyledAttributes.getResourceId(7, 0);
        this.C = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        this.D = typedArrayObtainStyledAttributes.getBoolean(6, true);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        fVar.c().i(1);
    }

    public static boolean a(View view) {
        if (view.onCheckIsTextEditor()) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        while (childCount > 0) {
            childCount--;
            if (a(viewGroup.getChildAt(childCount))) {
                return true;
            }
        }
        return false;
    }

    public static ViewGroup b(View view, View view2) {
        View viewInflate = view;
        if (viewInflate == null) {
            if (view2 instanceof ViewStub) {
                view2 = ((ViewStub) view2).inflate();
            }
            return (ViewGroup) view2;
        }
        if (view2 != null) {
            ViewParent parent = view2.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(view2);
            }
        }
        if (viewInflate instanceof ViewStub) {
            viewInflate = ((ViewStub) viewInflate).inflate();
        }
        return (ViewGroup) viewInflate;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void c(int i11, CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
        Message messageObtainMessage = onClickListener != null ? this.E.obtainMessage(i11, onClickListener) : null;
        if (i11 == -3) {
            this.f24251p = charSequence;
            this.f24252q = messageObtainMessage;
        } else if (i11 == -2) {
            this.f24248m = charSequence;
            this.f24249n = messageObtainMessage;
        } else {
            if (i11 != -1) {
                throw new IllegalArgumentException("Button does not exist");
            }
            this.f24246j = charSequence;
            this.k = messageObtainMessage;
        }
    }
}
