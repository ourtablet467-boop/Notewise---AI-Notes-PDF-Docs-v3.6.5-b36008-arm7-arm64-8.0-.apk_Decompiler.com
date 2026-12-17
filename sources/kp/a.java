package kp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import ax.c;
import com.google.android.gms.internal.p000firebaseauthapi.e9;
import com.google.android.material.button.MaterialButton;
import com.yygg.note.app.R;
import cy.f2;
import java.util.function.Consumer;
import na.nc;
import oa.hd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e9 f26658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public f2 f26659c;

    public a(Context context) {
        super(context);
        setup(context);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private void setup(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_breadcrumb_item, (ViewGroup) this, false);
        addView(viewInflate);
        int i11 = R.id.home_button;
        MaterialButton materialButton = (MaterialButton) hd.a(viewInflate, R.id.home_button);
        if (materialButton != null) {
            i11 = R.id.text_button;
            MaterialButton materialButton2 = (MaterialButton) hd.a(viewInflate, R.id.text_button);
            if (materialButton2 != null) {
                this.f26658b = new e9((FrameLayout) viewInflate, materialButton, materialButton2);
                return;
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i11)));
    }

    @Override // android.view.View
    public void setActivated(boolean z5) {
        if (z5) {
            ((MaterialButton) this.f26658b.f5128d).setTextColor(nc.d(this, R.attr.colorPrimary));
        } else {
            ((MaterialButton) this.f26658b.f5128d).setTextColor(nc.d(this, R.attr.colorOnSurface));
        }
    }

    public void setData(f2 f2Var) {
        this.f26659c = f2Var;
        if (f2Var.v()) {
            ((MaterialButton) this.f26658b.f5127c).setVisibility(0);
            ((MaterialButton) this.f26658b.f5128d).setVisibility(8);
        } else {
            ((MaterialButton) this.f26658b.f5127c).setVisibility(8);
            ((MaterialButton) this.f26658b.f5128d).setVisibility(0);
            ((MaterialButton) this.f26658b.f5128d).setText(f2Var.getName());
        }
    }

    public void setOnClickListener(Consumer<f2> consumer) {
        ((MaterialButton) this.f26658b.f5127c).setOnClickListener(new c(consumer, 20));
        ((MaterialButton) this.f26658b.f5128d).setOnClickListener(new iv.c(8, this, consumer));
    }
}
