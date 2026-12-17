package j;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f24262a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24263b;

    public e(Context context) {
        this(context, f.e(context, 0));
    }

    public f create() {
        b bVar = this.f24262a;
        f fVar = new f(bVar.f24209a, this.f24263b);
        View view = bVar.f24213e;
        d dVar = fVar.f24268g;
        if (view != null) {
            dVar.f24258w = view;
        } else {
            CharSequence charSequence = bVar.f24212d;
            if (charSequence != null) {
                dVar.f24240d = charSequence;
                TextView textView = dVar.f24256u;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = bVar.f24211c;
            if (drawable != null) {
                dVar.f24254s = drawable;
                ImageView imageView = dVar.f24255t;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    dVar.f24255t.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = bVar.f24214f;
        if (charSequence2 != null) {
            dVar.f24241e = charSequence2;
            TextView textView2 = dVar.f24257v;
            if (textView2 != null) {
                textView2.setText(charSequence2);
            }
        }
        CharSequence charSequence3 = bVar.f24215g;
        if (charSequence3 != null) {
            dVar.c(-1, charSequence3, bVar.f24216h);
        }
        CharSequence charSequence4 = bVar.f24217i;
        if (charSequence4 != null) {
            dVar.c(-2, charSequence4, bVar.f24218j);
        }
        if (bVar.f24220m != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) bVar.f24210b.inflate(dVar.A, (ViewGroup) null);
            int i11 = bVar.f24223p ? dVar.B : dVar.C;
            ListAdapter cVar = bVar.f24220m;
            if (cVar == null) {
                cVar = new c(bVar.f24209a, i11, R.id.text1, null);
            }
            dVar.f24259x = cVar;
            dVar.f24260y = bVar.f24224q;
            if (bVar.f24221n != null) {
                alertController$RecycleListView.setOnItemClickListener(new a(bVar, dVar));
            }
            if (bVar.f24223p) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            dVar.f24242f = alertController$RecycleListView;
        }
        View view2 = bVar.f24222o;
        if (view2 != null) {
            dVar.f24243g = view2;
            dVar.f24244h = false;
        }
        fVar.setCancelable(bVar.k);
        if (bVar.k) {
            fVar.setCanceledOnTouchOutside(true);
        }
        fVar.setOnCancelListener(null);
        fVar.setOnDismissListener(null);
        o.l lVar = bVar.f24219l;
        if (lVar != null) {
            fVar.setOnKeyListener(lVar);
        }
        return fVar;
    }

    public Context getContext() {
        return this.f24262a.f24209a;
    }

    public e setNegativeButton(int i11, DialogInterface.OnClickListener onClickListener) {
        b bVar = this.f24262a;
        bVar.f24217i = bVar.f24209a.getText(i11);
        bVar.f24218j = onClickListener;
        return this;
    }

    public e setPositiveButton(int i11, DialogInterface.OnClickListener onClickListener) {
        b bVar = this.f24262a;
        bVar.f24215g = bVar.f24209a.getText(i11);
        bVar.f24216h = onClickListener;
        return this;
    }

    public e setTitle(CharSequence charSequence) {
        this.f24262a.f24212d = charSequence;
        return this;
    }

    public e setView(View view) {
        this.f24262a.f24222o = view;
        return this;
    }

    public e(Context context, int i11) {
        this.f24262a = new b(new ContextThemeWrapper(context, f.e(context, i11)));
        this.f24263b = i11;
    }
}
