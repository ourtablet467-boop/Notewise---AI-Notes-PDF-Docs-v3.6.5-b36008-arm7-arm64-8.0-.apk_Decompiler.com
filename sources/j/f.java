package j;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import com.yygg.note.app.R;
import java.util.WeakHashMap;
import p.s1;
import v0.i0;
import v0.q0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends z implements DialogInterface {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final d f24268g;

    public f(ContextThemeWrapper contextThemeWrapper, int i11) {
        super(contextThemeWrapper, e(contextThemeWrapper, i11));
        this.f24268g = new d(getContext(), this, getWindow());
    }

    public static int e(Context context, int i11) {
        if (((i11 >>> 24) & 255) >= 1) {
            return i11;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // j.z, e.r, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i11;
        ListAdapter listAdapter;
        View viewFindViewById;
        super.onCreate(bundle);
        d dVar = this.f24268g;
        dVar.f24238b.setContentView(dVar.f24261z);
        Context context = dVar.f24237a;
        Window window = dVar.f24239c;
        View viewFindViewById2 = window.findViewById(R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R.id.customPanel);
        View view = dVar.f24243g;
        if (view == null) {
            view = null;
        }
        boolean z5 = view != null;
        if (!z5 || !d.a(view)) {
            window.setFlags(131072, 131072);
        }
        if (z5) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (dVar.f24244h) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (dVar.f24242f != null) {
                ((LinearLayout.LayoutParams) ((s1) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupB = d.b(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupB2 = d.b(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupB3 = d.b(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        dVar.f24253r = nestedScrollView;
        nestedScrollView.setFocusable(false);
        dVar.f24253r.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupB2.findViewById(android.R.id.message);
        dVar.f24257v = textView;
        if (textView != null) {
            CharSequence charSequence = dVar.f24241e;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                dVar.f24253r.removeView(dVar.f24257v);
                if (dVar.f24242f != null) {
                    ViewGroup viewGroup2 = (ViewGroup) dVar.f24253r.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(dVar.f24253r);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(dVar.f24242f, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupB2.setVisibility(8);
                }
            }
        }
        Button button = (Button) viewGroupB3.findViewById(android.R.id.button1);
        dVar.f24245i = button;
        com.google.android.material.datepicker.l lVar = dVar.F;
        button.setOnClickListener(lVar);
        if (TextUtils.isEmpty(dVar.f24246j)) {
            dVar.f24245i.setVisibility(8);
            i11 = 0;
        } else {
            dVar.f24245i.setText(dVar.f24246j);
            dVar.f24245i.setVisibility(0);
            i11 = 1;
        }
        Button button2 = (Button) viewGroupB3.findViewById(android.R.id.button2);
        dVar.f24247l = button2;
        button2.setOnClickListener(lVar);
        if (TextUtils.isEmpty(dVar.f24248m)) {
            dVar.f24247l.setVisibility(8);
        } else {
            dVar.f24247l.setText(dVar.f24248m);
            dVar.f24247l.setVisibility(0);
            i11 |= 2;
        }
        Button button3 = (Button) viewGroupB3.findViewById(android.R.id.button3);
        dVar.f24250o = button3;
        button3.setOnClickListener(lVar);
        if (TextUtils.isEmpty(dVar.f24251p)) {
            dVar.f24250o.setVisibility(8);
        } else {
            dVar.f24250o.setText(dVar.f24251p);
            dVar.f24250o.setVisibility(0);
            i11 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i11 == 1) {
                Button button4 = dVar.f24245i;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button4.setLayoutParams(layoutParams);
            } else if (i11 == 2) {
                Button button5 = dVar.f24247l;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i11 == 4) {
                Button button6 = dVar.f24250o;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i11 == 0) {
            viewGroupB3.setVisibility(8);
        }
        if (dVar.f24258w != null) {
            viewGroupB.addView(dVar.f24258w, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            dVar.f24255t = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(dVar.f24240d) || !dVar.D) {
                window.findViewById(R.id.title_template).setVisibility(8);
                dVar.f24255t.setVisibility(8);
                viewGroupB.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                dVar.f24256u = textView2;
                textView2.setText(dVar.f24240d);
                Drawable drawable = dVar.f24254s;
                if (drawable != null) {
                    dVar.f24255t.setImageDrawable(drawable);
                } else {
                    dVar.f24256u.setPadding(dVar.f24255t.getPaddingLeft(), dVar.f24255t.getPaddingTop(), dVar.f24255t.getPaddingRight(), dVar.f24255t.getPaddingBottom());
                    dVar.f24255t.setVisibility(8);
                }
            }
        }
        boolean z11 = viewGroup.getVisibility() != 8;
        int i12 = (viewGroupB == null || viewGroupB.getVisibility() == 8) ? 0 : 1;
        boolean z12 = viewGroupB3.getVisibility() != 8;
        if (!z12 && (viewFindViewById = viewGroupB2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i12 != 0) {
            NestedScrollView nestedScrollView2 = dVar.f24253r;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = (dVar.f24241e == null && dVar.f24242f == null) ? null : viewGroupB.findViewById(R.id.titleDividerNoCustom);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupB2.findViewById(R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = dVar.f24242f;
        if (alertController$RecycleListView != null && (!z12 || i12 == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i12 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f536b, alertController$RecycleListView.getPaddingRight(), z12 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.f537c);
        }
        if (!z11) {
            View view2 = dVar.f24242f;
            if (view2 == null) {
                view2 = dVar.f24253r;
            }
            if (view2 != null) {
                int i13 = z12 ? 2 : 0;
                View viewFindViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = q0.f41885a;
                i0.b(view2, i12 | i13, 3);
                if (viewFindViewById11 != null) {
                    viewGroupB2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupB2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = dVar.f24242f;
        if (alertController$RecycleListView2 == null || (listAdapter = dVar.f24259x) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i14 = dVar.f24260y;
        if (i14 > -1) {
            alertController$RecycleListView2.setItemChecked(i14, true);
            alertController$RecycleListView2.setSelection(i14);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f24268g.f24253r;
        if (nestedScrollView == null || !nestedScrollView.i(keyEvent)) {
            return super.onKeyDown(i11, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i11, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f24268g.f24253r;
        if (nestedScrollView == null || !nestedScrollView.i(keyEvent)) {
            return super.onKeyUp(i11, keyEvent);
        }
        return true;
    }

    @Override // j.z, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        d dVar = this.f24268g;
        dVar.f24240d = charSequence;
        TextView textView = dVar.f24256u;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
