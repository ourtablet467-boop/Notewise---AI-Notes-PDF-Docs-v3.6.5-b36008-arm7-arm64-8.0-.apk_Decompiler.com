package xb;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.yygg.note.app.R;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l extends FrameLayout implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f45202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f45203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f45204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public o.m f45205e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ColorStateList f45206f;

    public l(Context context) {
        super(context);
        LayoutInflater.from(context).inflate(R.layout.m3_navigation_menu_subheader, (ViewGroup) this, true);
        this.f45202b = (TextView) findViewById(R.id.navigation_menu_subheader_label);
    }

    @Override // o.x
    public final void a(o.m mVar) {
        this.f45205e = mVar;
        mVar.setCheckable(false);
        this.f45202b.setText(mVar.f31203f);
        b();
    }

    public final void b() {
        o.m mVar = this.f45205e;
        if (mVar != null) {
            setVisibility((!mVar.isVisible() || (!this.f45203c && this.f45204d)) ? 8 : 0);
        }
    }

    @Override // o.x
    public o.m getItemData() {
        return this.f45205e;
    }

    public void setCheckable(boolean z5) {
    }

    public void setChecked(boolean z5) {
    }

    @Override // android.view.View
    public void setEnabled(boolean z5) {
    }

    @Override // xb.h
    public void setExpanded(boolean z5) {
        this.f45203c = z5;
        b();
    }

    public void setIcon(Drawable drawable) {
    }

    @Override // xb.h
    public void setOnlyShowWhenExpanded(boolean z5) {
        this.f45204d = z5;
        b();
    }

    public void setTextAppearance(int i11) {
        TextView textView = this.f45202b;
        textView.setTextAppearance(i11);
        ColorStateList colorStateList = this.f45206f;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f45206f = colorStateList;
        if (colorStateList != null) {
            this.f45202b.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
    }
}
