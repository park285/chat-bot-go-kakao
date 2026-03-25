package com.kakao.talk.bubble.leverage.view.content;

import an.C1580b;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.bubble.leverage.model.LeverageAttachment;
import com.kakao.talk.module.webview.contract.WebViewModuleFacade;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import ry0.C3093Z;
import sP.v;
import zf.p1;

/* JADX INFO: compiled from: CoverAgeViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u0015R\u0018\u0010\"\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010$\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001bR\u0018\u0010&\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001bR\u0016\u0010*\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/kakao/talk/bubble/leverage/view/content/h;", "Lcom/kakao/talk/bubble/leverage/view/content/n;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/leverage/model/LeverageAttachment;)V", "", "T", "()Z", "V", "Landroid/view/ViewGroup;", "layout", "", "r", "(Landroid/view/ViewGroup;)V", "V0", "X0", "Landroid/widget/TextView;", "s", "Landroid/widget/TextView;", "txtName", "t", "titleView", "Landroid/view/View;", "u", "Landroid/view/View;", "buttonContainer", "v", "buttonView", "Landroid/widget/ImageView;", "w", "Landroid/widget/ImageView;", "imageView", "x", "topLine", "y", "descriptionView", "Lzf/b;", "z", "Lzf/b;", "verifyState", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h extends n {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public TextView txtName;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public TextView titleView;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public View buttonContainer;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public TextView buttonView;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public ImageView imageView;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public View topLine;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public View descriptionView;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public zf.b verifyState;

    /* JADX INFO: compiled from: CoverAgeViewItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[zf.b.values().length];
            try {
                iArr[zf.b.NEED_VERIFY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[zf.b.NOT_ALLOWED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context, LeverageAttachment leverageAttachment) {
        super(context, leverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(leverageAttachment, "leverageAttachment");
        this.verifyState = p1.a.H();
    }

    public static final void Y0(h hVar, View view) {
        com.kakao.talk.activity.chatroom.d dVarN1;
        mf.h hVarM3;
        int i = a.a[hVar.verifyState.ordinal()];
        String strF = null;
        if (i != 1) {
            if (i != 2) {
                return;
            }
            hVar.p0(null, C1580b.a.AdultConfirm.getValue());
            com.kakao.talk.activity.a.a.u(hVar.getContext(), v.f.a.f());
            return;
        }
        hVar.p0(null, C1580b.a.AdultVerify.getValue());
        com.kakao.talk.activity.chatroom.e context = hVar.getContext();
        com.kakao.talk.activity.chatroom.e eVar = context instanceof com.kakao.talk.activity.chatroom.e ? context : null;
        if (eVar != null && (dVarN1 = eVar.N1()) != null && (hVarM3 = dVarN1.M3()) != null) {
            strF = hVarM3.f();
        }
        if (strF == null || StringsKt__StringsKt.z0(strF)) {
            C3093Z.g(2132019371, 0, hVar.getContext(), 0L, 10, null);
            return;
        }
        Context context2 = hVar.getContext();
        Intent intentB = WebViewModuleFacade.b.b(yM.t.Q(), hVar.getContext(), (Uri) null, false, 6, (Object) null);
        intentB.putExtra("finish_on_login", true);
        intentB.setData(Uri.parse(strF));
        context2.startActivity(intentB);
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public boolean T() {
        return false;
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public boolean V() {
        return true;
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void V0(ViewGroup layout) {
        String string;
        String string2;
        Integer num;
        String string3;
        Intrinsics.j(layout, "layout");
        X0(layout);
        int i = a.a[this.verifyState.ordinal()];
        boolean z = true;
        if (i != 1) {
            z = false;
            if (i != 2) {
                string3 = "";
                string = null;
                string2 = null;
                num = null;
            } else {
                string = getContext().getString(2132018052);
                string2 = getContext().getString(2132018051);
                num = 2131232956;
                string3 = getContext().getString(2132024365);
            }
        } else {
            string = getContext().getString(2132018050);
            string2 = getContext().getString(2132018049);
            num = 2131232955;
            string3 = getContext().getString(2132024366);
        }
        TextView textView = this.txtName;
        if (textView != null) {
            textView.setText(2132018048);
        }
        if (string == null || StringsKt__StringsKt.z0(string)) {
            TextView textView2 = this.titleView;
            if (textView2 != null) {
                s50.h.e(textView2);
            }
        } else {
            TextView textView3 = this.titleView;
            if (textView3 != null) {
                s50.h.o(textView3);
            }
            TextView textView4 = this.titleView;
            if (textView4 != null) {
                textView4.setText(string);
            }
        }
        if (num != null) {
            ImageView imageView = this.imageView;
            if (imageView != null) {
                s50.h.o(imageView);
            }
            ImageView imageView2 = this.imageView;
            if (imageView2 != null) {
                imageView2.setImageResource(num.intValue());
            }
            ImageView imageView3 = this.imageView;
            if (imageView3 != null) {
                imageView3.setContentDescription(string3);
            }
        } else {
            ImageView imageView4 = this.imageView;
            if (imageView4 != null) {
                s50.h.e(imageView4);
            }
        }
        HU.f fVar = HU.f.a;
        if (fVar.d3() || string2 == null || StringsKt__StringsKt.z0(string2)) {
            View view = this.buttonContainer;
            if (view != null) {
                s50.h.e(view);
            }
        } else {
            View view2 = this.buttonContainer;
            if (view2 != null) {
                s50.h.o(view2);
            }
            View view3 = this.buttonContainer;
            if (view3 != null) {
                view3.setBackgroundResource(z ? 2131235511 : 2131232176);
            }
            TextView textView5 = this.buttonView;
            if (textView5 != null) {
                textView5.setText(string2);
                P40.a.p(P40.a.a, textView5, (String) null, 2, (Object) null);
            }
        }
        if (fVar.d3()) {
            View view4 = this.buttonContainer;
            if (view4 != null) {
                s50.h.e(view4);
            }
            View view5 = this.topLine;
            if (view5 != null) {
                s50.h.o(view5);
            }
            View view6 = this.descriptionView;
            if (view6 != null) {
                s50.h.o(view6);
            }
        }
        TextView textView6 = this.buttonView;
        if (textView6 != null) {
            textView6.setOnClickListener(new View.OnClickListener() { // from class: Ym.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view7) {
                    com.kakao.talk.bubble.leverage.view.content.h.Y0(this.C, view7);
                }
            });
        }
        TextView textView7 = this.buttonView;
        if (textView7 != null) {
            textView7.setOnLongClickListener(getOnLongClickListener());
        }
    }

    public final void X0(ViewGroup layout) {
        this.txtName = (TextView) layout.findViewById(2131367576);
        this.titleView = (TextView) layout.findViewById(2131364991);
        this.buttonContainer = layout.findViewById(2131362524);
        this.buttonView = (TextView) layout.findViewById(2131362546);
        this.imageView = (ImageView) layout.findViewById(2131364416);
        this.topLine = layout.findViewById(2131367237);
        this.descriptionView = layout.findViewById(2131363200);
    }

    @Override // com.kakao.talk.bubble.leverage.view.content.n
    public void r(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        super.r(layout);
        getInflater().inflate(2131558875, layout, true);
        P40.a.a.d(layout);
    }
}
