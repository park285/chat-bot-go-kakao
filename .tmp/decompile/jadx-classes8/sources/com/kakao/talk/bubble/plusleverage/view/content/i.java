package com.kakao.talk.bubble.plusleverage.view.content;

import an.C1582d;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageAttachment;
import com.kakao.talk.module.webview.contract.WebViewModuleFacade;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import ry0.C3093Z;
import sP.v;
import yM.t;
import zf.p1;

/* JADX INFO: compiled from: PlusCoverAgeViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0018\u0010!\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001bR\u0018\u0010%\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001bR\u0016\u0010)\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/i;", "Lcom/kakao/talk/bubble/plusleverage/view/content/n;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;)V", "", "g0", "()Z", "h0", "Landroid/view/ViewGroup;", "layout", "", "y", "(Landroid/view/ViewGroup;)V", "p1", "r1", "Landroid/widget/TextView;", "v", "Landroid/widget/TextView;", "txtName", "w", "titleView", "Landroid/view/View;", "x", "Landroid/view/View;", "buttonContainer", "buttonView", "Landroid/widget/ImageView;", "z", "Landroid/widget/ImageView;", "imageView", "A", "topLine", "B", "descriptionView", "Lzf/b;", "C", "Lzf/b;", "verifyState", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class i extends n {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public View topLine;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public View descriptionView;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public zf.b verifyState;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public TextView txtName;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public TextView titleView;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public View buttonContainer;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public TextView buttonView;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public ImageView imageView;

    /* JADX INFO: compiled from: PlusCoverAgeViewItem.kt */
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
    public i(Context context, PlusLeverageAttachment plusLeverageAttachment) {
        super(context, plusLeverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(plusLeverageAttachment, "leverageAttachment");
        this.verifyState = p1.a.H();
    }

    public static final void s1(i iVar, View view) {
        com.kakao.talk.activity.chatroom.d dVarN1;
        mf.h hVarM3;
        int i = a.a[iVar.verifyState.ordinal()];
        String strF = null;
        if (i != 1) {
            if (i != 2) {
                return;
            }
            iVar.E0(null, C1582d.a.AdultConfirm.getValue());
            com.kakao.talk.activity.a.a.u(iVar.getContext(), v.f.a.f());
            return;
        }
        iVar.E0(null, C1582d.a.AdultVerify.getValue());
        com.kakao.talk.activity.chatroom.e context = iVar.getContext();
        com.kakao.talk.activity.chatroom.e eVar = context instanceof com.kakao.talk.activity.chatroom.e ? context : null;
        if (eVar != null && (dVarN1 = eVar.N1()) != null && (hVarM3 = dVarN1.M3()) != null) {
            strF = hVarM3.f();
        }
        if (strF == null || StringsKt__StringsKt.z0(strF)) {
            C3093Z.g(2132019371, 0, iVar.getContext(), 0L, 10, null);
            return;
        }
        Context context2 = iVar.getContext();
        Intent intentB = WebViewModuleFacade.b.b(t.Q(), iVar.getContext(), (Uri) null, false, 6, (Object) null);
        intentB.putExtra("finish_on_login", true);
        intentB.setData(Uri.parse(strF));
        context2.startActivity(intentB);
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public boolean g0() {
        return false;
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public boolean h0() {
        return true;
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void p1(ViewGroup layout) {
        String string;
        String string2;
        Integer num;
        String string3;
        Intrinsics.j(layout, "layout");
        r1(layout);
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
            }
            TextView textView6 = this.buttonView;
            if (textView6 != null) {
                textView6.setText(string2);
                P40.a.p(P40.a.a, textView6, (String) null, 2, (Object) null);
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
        TextView textView7 = this.buttonView;
        if (textView7 != null) {
            textView7.setOnClickListener(new View.OnClickListener() { // from class: jn.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view7) {
                    com.kakao.talk.bubble.plusleverage.view.content.i.s1(this.C, view7);
                }
            });
        }
    }

    public final void r1(ViewGroup layout) {
        this.txtName = (TextView) layout.findViewById(2131367576);
        this.titleView = (TextView) layout.findViewById(2131364991);
        this.buttonContainer = layout.findViewById(2131362524);
        this.buttonView = (TextView) layout.findViewById(2131362546);
        this.imageView = (ImageView) layout.findViewById(2131364416);
        this.topLine = layout.findViewById(2131367237);
        this.descriptionView = layout.findViewById(2131363200);
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void y(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        super.y(layout);
        getInflater().inflate(2131558922, layout, true);
        P40.a.a.d(layout);
    }
}
