package com.kakao.talk.bubble.leverage.view.content;

import an.C1580b;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.application.App;
import com.kakao.talk.bubble.leverage.model.Content;
import com.kakao.talk.bubble.leverage.model.LeverageAttachment;
import com.kakao.talk.bubble.leverage.model.component.Profile;
import com.kakao.talk.bubble.leverage.model.component.Social;
import com.kakao.talk.bubble.leverage.model.component.TitleDesc;
import com.kakao.talk.bubble.leverage.model.content.ProfileContent;
import com.kakao.talk.imagekiller.e;
import com.kakao.talk.widget.ProfileView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: ProfileViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001d\u0010\u001aJ\u000f\u0010\u001e\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\fH\u0002¢\u0006\u0004\b \u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010(\u001a\u0004\u0018\u00010%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/u;", "Lcom/kakao/talk/bubble/leverage/view/content/n;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;)V", "Landroid/view/ViewGroup;", "layout", "Lcom/kakao/talk/bubble/leverage/model/component/Profile;", "profile", "", "Y0", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/leverage/model/component/Profile;)V", "Landroid/view/View;", "view", "", "socialType", "Lcom/kakao/talk/bubble/leverage/model/component/Social;", "social", "Z0", "(Landroid/view/View;ILcom/kakao/talk/bubble/leverage/model/component/Social;)V", "a1", "(Landroid/view/ViewGroup;Lcom/kakao/talk/bubble/leverage/model/component/Social;)V", "X0", "(Landroid/view/ViewGroup;)V", "r", "V0", "c1", "W0", "()V", "b1", "Lcom/kakao/talk/bubble/leverage/model/content/ProfileContent;", "s", "Lcom/kakao/talk/bubble/leverage/model/content/ProfileContent;", "profileContent", "", "t", "Ljava/lang/String;", "service_ID", "Lcom/kakao/talk/imagekiller/h;", "u", "Lcom/kakao/talk/imagekiller/h;", "imageHttpWorkerForProfile", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class u extends n {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public ProfileContent profileContent;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public String service_ID;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public com.kakao.talk.imagekiller.h imageHttpWorkerForProfile;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context context, LeverageAttachment leverageAttachment) {
        super(context, leverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(leverageAttachment, "leverageAttachment");
        Content content = leverageAttachment.getContent();
        Intrinsics.h(content, "null cannot be cast to non-null type com.kakao.talk.bubble.leverage.model.content.ProfileContent");
        this.profileContent = (ProfileContent) content;
        this.imageHttpWorkerForProfile = new com.kakao.talk.imagekiller.h(App.I.a());
        this.service_ID = getLeverageInfo().getServiceId();
        W0();
        com.kakao.talk.imagekiller.h hVar = this.imageHttpWorkerForProfile;
        hVar.v(com.kakao.talk.imagekiller.e.i(e.b.Profile));
        hVar.F(Bitmap.Config.RGB_565);
        hVar.w(false);
    }

    private final void X0(ViewGroup layout) {
        View viewFindViewById = layout.findViewById(2131362533);
        Intrinsics.i(viewFindViewById, "findViewById(...)");
        S0((ViewGroup) viewFindViewById, this.profileContent.h(), 0);
    }

    private final void Y0(ViewGroup layout, Profile profile) {
        TextView textView;
        TextView textView2;
        if (profile != null) {
            ProfileView profileViewFindViewById = layout.findViewById(2131365925);
            profileViewFindViewById.load(profile.c());
            profileViewFindViewById.setBorderColor(D2.b.getColor(getContext(), 2131100187));
            String strD = profile.d();
            if (strD != null && !StringsKt__StringsKt.z0(strD) && (textView2 = (TextView) layout.findViewById(2131364985)) != null) {
                textView2.setText(profile.d());
                x(textView2);
                TitleDesc titleDesc = profile.getTitleDesc();
                Wm.b.d(textView2, titleDesc != null ? titleDesc.getTitleAttr() : null);
            }
            String strA = profile.a();
            if (strA != null && !StringsKt__StringsKt.z0(strA) && (textView = (TextView) layout.findViewById(2131364984)) != null) {
                textView.setText(profile.a());
                s50.h.o(textView);
                x(textView);
                TitleDesc titleDesc2 = profile.getTitleDesc();
                Wm.b.d(textView, titleDesc2 != null ? titleDesc2.getDescAttr() : null);
            }
        }
        View viewFindViewById = layout.findViewById(2131365943);
        Intrinsics.g(viewFindViewById);
        E0(viewFindViewById, C1580b.a.Profile.getValue());
        n.A0(this, viewFindViewById, null, false, 4, null);
    }

    private final void Z0(View view, int socialType, Social social) {
        ImageView imageView = (ImageView) view.findViewById(2131366631);
        TextView textView = (TextView) view.findViewById(2131366630);
        int iA = social != null ? social.a(socialType) : 0;
        int iB = social != null ? social.b(socialType) : 0;
        if (iA == 0 || iB == 0) {
            s50.h.e(view);
        } else {
            imageView.setBackgroundResource(iB);
            textView.setText(Social.INSTANCE.b(iA));
        }
    }

    private final void a1(ViewGroup layout, Social social) {
        int i;
        View viewFindViewById = layout.findViewById(2131366626);
        if (social == null) {
            Intrinsics.g(viewFindViewById);
            s50.h.e(viewFindViewById);
            return;
        }
        Intrinsics.g(viewFindViewById);
        s50.h.o(viewFindViewById);
        int[] iArrC = social.c(1);
        int i2 = 0;
        View viewFindViewById2 = layout.findViewById(new int[]{2131366627}[0]);
        if (iArrC == null || (i = iArrC[0]) == 0) {
            Intrinsics.g(viewFindViewById2);
            s50.h.e(viewFindViewById2);
        } else {
            int iA = social.a(i);
            Intrinsics.g(viewFindViewById2);
            Z0(viewFindViewById2, iArrC[0], social);
            i2 = iA;
        }
        if (i2 == 0) {
            s50.h.e(viewFindViewById);
        } else {
            E0(viewFindViewById, C1580b.a.Social.getValue());
            n.A0(this, viewFindViewById, null, false, 4, null);
        }
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void V0(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        Y0(layout, this.profileContent.getProfile());
        a1(layout, this.profileContent.getSocial());
        X0(layout);
        c1(layout);
    }

    public final void W0() {
        b1();
    }

    public final void b1() {
        Social social = this.profileContent.getSocial();
        if (social != null) {
            social.c(1);
        }
    }

    public void c1(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        layout.setPadding(layout.getPaddingLeft(), layout.getPaddingTop(), layout.getPaddingRight(), getFooterType() == 2 ? (int) (11 * Resources.getSystem().getDisplayMetrics().density) : 0);
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void r(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        super.r(layout);
        getInflater().inflate(2131558894, layout, true);
        View viewFindViewById = layout.findViewById(2131362533);
        Intrinsics.i(viewFindViewById, "findViewById(...)");
        p((ViewGroup) viewFindViewById, this.profileContent.h(), 0);
    }
}
