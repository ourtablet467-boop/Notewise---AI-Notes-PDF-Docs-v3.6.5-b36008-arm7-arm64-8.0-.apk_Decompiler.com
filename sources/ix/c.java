package ix;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.huawei.hms.network.inner.utils.CheckConfigUtils;
import com.yygg.note.app.R;
import dx.k0;
import dx.m;
import fk.XuY.lBAtoRHGDs;
import is.l;
import lo.q;
import na.nc;
import oa.hd;
import uc.f1;
import uc.w3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class c extends LinearLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f24172b;

    public c(Context context, int i11, k0 k0Var, m mVar) {
        int i12;
        int i13;
        Iterable iterableV;
        int iOrdinal;
        super(context, null);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_purchase_benefit_group, (ViewGroup) this, false);
        addView(viewInflate);
        int i14 = R.id.benefits_container;
        LinearLayout linearLayout = (LinearLayout) hd.a(viewInflate, R.id.benefits_container);
        if (linearLayout != null) {
            i14 = R.id.group_icon;
            ImageView imageView = (ImageView) hd.a(viewInflate, R.id.group_icon);
            if (imageView != null) {
                i14 = R.id.group_title;
                TextView textView = (TextView) hd.a(viewInflate, R.id.group_title);
                if (textView != null) {
                    LinearLayout linearLayout2 = (LinearLayout) viewInflate;
                    this.f24172b = new q(linearLayout2, linearLayout, imageView, textView);
                    setOrientation(1);
                    int iE = z.d.e(i11);
                    int i15 = 3;
                    k0 k0Var2 = k0.PLAN_CLOUD;
                    if (iE == 0) {
                        i12 = (k0Var == k0Var2 && mVar == m.CLOUD_STORAGE_TIER_100GB) ? R.string.benefits_group_notewise_ai_higher_usage : R.string.notewise_ai;
                    } else if (iE == 1) {
                        i12 = R.string.benefits_group_sync_and_collaboration;
                    } else if (iE == 2) {
                        i12 = R.string.benefits_group_advanced_creation_tools;
                    } else {
                        if (iE != 3) {
                            throw new IllegalStateException("Unexpected benefit group type ".concat(df.f.y(i11)));
                        }
                        i12 = R.string.benefits_group_capacity_and_limits;
                    }
                    int iE2 = z.d.e(i11);
                    if (iE2 == 0) {
                        i13 = R.drawable.ic_notewise_ai;
                    } else if (iE2 == 1) {
                        i13 = R.drawable.ic_cloud;
                    } else if (iE2 == 2) {
                        i13 = R.drawable.ic_magic_wand;
                    } else {
                        if (iE2 != 3) {
                            throw new IllegalStateException("Unexpected benefit group type ".concat(df.f.y(i11)));
                        }
                        i13 = R.drawable.ic_note_stack;
                    }
                    boolean z5 = i11 != 1;
                    textView.setText(i12);
                    imageView.setImageResource(i13);
                    if (z5) {
                        imageView.setImageTintList(ColorStateList.valueOf(nc.d(linearLayout2, R.attr.colorOnSurface)));
                    } else {
                        imageView.setImageTintList(null);
                    }
                    Context context2 = getContext();
                    int iE3 = z.d.e(i11);
                    d dVar = d.f24173b;
                    d dVar2 = d.f24175d;
                    if (iE3 != 0) {
                        k0 k0Var3 = k0.PLAN_UNLIMITED;
                        k0 k0Var4 = k0.PLAN_FREE;
                        if (iE3 == 1) {
                            iterableV = (k0Var == k0Var4 || k0Var == k0Var3) ? f1.u(new e(dVar, context2.getString(R.string.benefits_line_collaboration)), new e(dVar, context2.getString(R.string.benefits_line_sync_across_device)), new e(dVar, context2.getString(R.string.benefits_line_share_note)), new e(dVar, context2.getString(R.string.benefits_line_view_notes_on_browsers))) : f1.u(new e(dVar2, context2.getString(R.string.benefits_line_collaboration)), new e(dVar2, context2.getString(R.string.benefits_line_sync_across_device)), new e(dVar2, context2.getString(R.string.benefits_line_share_note)), new e(dVar2, context2.getString(R.string.benefits_line_view_notes_on_browsers)));
                        } else if (iE3 == 2) {
                            iterableV = k0Var == k0Var4 ? f1.u(new e(dVar, context2.getString(R.string.benefits_line_import_more_formats)), new e(dVar, context2.getString(R.string.premium_feature_ai_image_background_removal)), new e(dVar, context2.getString(R.string.benefits_line_advanced_creation_tools_summary)), new e(dVar, context2.getString(R.string.benefits_line_remove_watermark))) : k0Var == k0Var3 ? f1.r(new e(dVar2, context2.getString(R.string.premium_feature_ai_image_background_removal)), new e(dVar2, context2.getString(R.string.benefits_line_advanced_creation_tools_summary)), new e(dVar2, context2.getString(R.string.benefits_line_remove_watermark))) : f1.u(new e(dVar2, context2.getString(R.string.benefits_line_import_more_formats)), new e(dVar2, context2.getString(R.string.premium_feature_ai_image_background_removal)), new e(dVar2, context2.getString(R.string.benefits_line_advanced_creation_tools_summary)), new e(dVar2, context2.getString(R.string.benefits_line_remove_watermark)));
                        } else if (iE3 != 3) {
                            int i16 = f1.f41183c;
                            iterableV = w3.f41348e;
                        } else if (k0Var == k0Var4) {
                            String string = context2.getString(R.string.benefits_line_limited_notes, Integer.valueOf(oz.a.f()));
                            d dVar3 = d.f24174c;
                            iterableV = f1.q(new e(dVar3, string), new e(dVar3, context2.getString(R.string.benefits_line_limited_pages, 50)));
                        } else {
                            iterableV = f1.q(new e(dVar2, context2.getString(R.string.benefits_line_many_notes)), new e(dVar2, context2.getString(R.string.premium_feature_many_pages, Integer.valueOf(CheckConfigUtils.Constants.MAX_REQUEST_DISCRETE_TIME))));
                        }
                    } else if (k0Var == k0Var2) {
                        if (mVar == null || (iOrdinal = mVar.ordinal()) == 0) {
                            dVar = dVar2;
                        } else if (iOrdinal != 1) {
                            if (iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 4) {
                                throw new IncompatibleClassChangeError();
                            }
                            dVar = dVar2;
                        }
                        iterableV = f1.v(new e(dVar, context2.getString(R.string.benefits_line_chat_with_note)), new e(dVar, context2.getString(R.string.benefits_line_guided_podcast)), new e(dVar2, context2.getString(R.string.benefits_line_ai_insight)), new e(dVar2, context2.getString(R.string.benefits_line_text_recognition)), new e(dVar, context2.getString(R.string.benefits_line_more_ai_features)));
                    } else {
                        iterableV = f1.v(new e(dVar, context2.getString(R.string.benefits_line_chat_with_note)), new e(dVar, context2.getString(R.string.benefits_line_guided_podcast)), new e(dVar, context2.getString(R.string.benefits_line_ai_insight)), new e(dVar, context2.getString(R.string.benefits_line_text_recognition)), new e(dVar, context2.getString(R.string.benefits_line_more_ai_features)));
                    }
                    linearLayout.removeAllViews();
                    iterableV.forEach(new l(this, i15));
                    return;
                }
            }
        }
        throw new NullPointerException(lBAtoRHGDs.yIZSUlnRTVqbAS.concat(viewInflate.getResources().getResourceName(i14)));
    }
}
