package com.kakao.talk.bubble.plusleverage.view.content;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import cn.EnumC1821a;
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageAttachment;
import com.kakao.talk.util.IntentUtils;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import ry0.EnumC1925a;

/* JADX INFO: compiled from: PlusDefaultViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\fJ\u0019\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0018\u0010!\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0018\u0010#\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001dR\u0018\u0010%\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u0019R\u0018\u0010'\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010\u001dR\u0018\u0010)\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u0019R\u0016\u0010,\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/j;", "Lcom/kakao/talk/bubble/plusleverage/view/content/n;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;)V", "Landroid/view/ViewGroup;", "layout", "", "r1", "(Landroid/view/ViewGroup;)V", "", "g0", "()Z", "h0", "y", "p1", "Lcn/a;", "type", "s1", "(Lcn/a;)Lkotlin/Unit;", "Landroid/widget/TextView;", "v", "Landroid/widget/TextView;", "titleView", "Landroid/view/View;", "w", "Landroid/view/View;", "firstDividerView", "x", "secondDividerView", "messageView", "z", "messageIconView", "A", "messageReferenceTextView", "B", "buttonContainer", "C", "buttonView", "D", "Lcn/a;", "leverageType", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class j extends n {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public TextView messageReferenceTextView;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public View buttonContainer;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public TextView buttonView;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public EnumC1821a leverageType;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public TextView titleView;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public View firstDividerView;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public View secondDividerView;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public TextView messageView;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public View messageIconView;

    /* JADX INFO: compiled from: PlusDefaultViewItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnumC1821a.values().length];
            try {
                iArr[EnumC1821a.UPDATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1821a.ILLEGAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1821a.OMIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Context context, PlusLeverageAttachment plusLeverageAttachment) {
        super(context, plusLeverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(plusLeverageAttachment, "leverageAttachment");
        this.leverageType = EnumC1821a.UPDATE;
    }

    private final void r1(ViewGroup layout) {
        this.titleView = (TextView) layout.findViewById(2131367154);
        this.firstDividerView = layout.findViewById(2131363277);
        this.secondDividerView = layout.findViewById(2131363278);
        this.messageView = (TextView) layout.findViewById(2131365277);
        this.messageIconView = layout.findViewById(2131365286);
        this.messageReferenceTextView = (TextView) layout.findViewById(2131365291);
        this.buttonContainer = layout.findViewById(2131362524);
        this.buttonView = (TextView) layout.findViewById(2131362546);
    }

    public static final void t1(j jVar, View view) {
        EnumC1925a.C002.action(311).h();
        jVar.getContext().startActivity(IntentUtils.f.a.a());
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public boolean g0() {
        return this.leverageType != EnumC1821a.ILLEGAL;
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public boolean h0() {
        return true;
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void p1(ViewGroup layout) {
        String string;
        String string2;
        String string3;
        Intrinsics.j(layout, "layout");
        r1(layout);
        EnumC1821a enumC1821aC = EnumC1821a.INSTANCE.c(getLeverageInfo());
        this.leverageType = enumC1821aC;
        int i = a.a[enumC1821aC.ordinal()];
        boolean z = true;
        if (i != 1) {
            string = null;
            if (i == 2) {
                string2 = getContext().getString(2132021387);
                string3 = null;
            } else if (i != 3) {
                string2 = null;
                string3 = null;
            } else {
                String message = getLeverageInfo().getMessage();
                if (getLeverageInfo().getLink() != null) {
                    string3 = getContext().getString(2132019083);
                    string = message;
                    string2 = null;
                } else {
                    string3 = null;
                    string = message;
                    string2 = null;
                }
            }
        } else {
            string = getContext().getString(2132026366);
            string2 = getContext().getString(2132021386);
            string3 = getContext().getString(2132018062);
        }
        boolean z2 = string == null || StringsKt__StringsKt.z0(string);
        boolean z3 = string2 == null || StringsKt__StringsKt.z0(string2);
        boolean z4 = string3 == null || StringsKt__StringsKt.z0(string3);
        boolean z5 = (z2 || z3) ? false : true;
        if (z4 || (z2 && z3)) {
            z = false;
        }
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setVisibility(!z2 ? 0 : 8);
        }
        TextView textView2 = this.messageView;
        if (textView2 != null) {
            textView2.setVisibility(!z3 ? 0 : 8);
        }
        TextView textView3 = this.messageReferenceTextView;
        if (textView3 != null) {
            textView3.setVisibility(!z3 ? 4 : 8);
        }
        if (this.leverageType == EnumC1821a.ILLEGAL) {
            View view = this.messageIconView;
            if (view != null) {
                view.setVisibility(!z3 ? 0 : 8);
            }
            TextView textView4 = this.messageView;
            if (textView4 != null) {
                textView4.setTextSize(15.0f);
            }
            TextView textView5 = this.messageReferenceTextView;
            if (textView5 != null) {
                textView5.setTextSize(15.0f);
            }
        }
        View view2 = this.buttonContainer;
        if (view2 != null) {
            view2.setVisibility(!z4 ? 0 : 8);
        }
        View view3 = this.firstDividerView;
        if (view3 != null) {
            view3.setVisibility(z5 ? 0 : 8);
        }
        View view4 = this.secondDividerView;
        if (view4 != null) {
            view4.setVisibility(z ? 0 : 8);
        }
        TextView textView6 = this.titleView;
        if (textView6 != null) {
            textView6.setText(string);
        }
        TextView textView7 = this.messageView;
        if (textView7 != null) {
            textView7.setText(string2);
        }
        TextView textView8 = this.messageReferenceTextView;
        if (textView8 != null) {
            textView8.setText(string2);
        }
        TextView textView9 = this.buttonView;
        if (textView9 != null) {
            textView9.setText(string3);
        }
        s1(this.leverageType);
        View view5 = this.buttonContainer;
        if (view5 != null) {
            view5.setPadding(view5.getPaddingLeft(), view5.getPaddingTop(), view5.getPaddingRight(), getFooterType() == 2 ? (int) (11 * Resources.getSystem().getDisplayMetrics().density) : 0);
        }
    }

    public final Unit s1(EnumC1821a type) {
        int i = a.a[type.ordinal()];
        if (i == 1) {
            TextView textView = this.buttonView;
            if (textView == null) {
                return null;
            }
            textView.setOnClickListener(new View.OnClickListener() { // from class: jn.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.kakao.talk.bubble.plusleverage.view.content.j.t1(this.C, view);
                }
            });
            return Unit.a;
        }
        if (i == 2) {
            return Unit.a;
        }
        if (i != 3) {
            return Unit.a;
        }
        n.W0(this, this.buttonView, getLeverageInfo().getLink(), false, 4, null);
        return Unit.a;
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void y(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        getInflater().inflate(2131558923, layout, true);
    }
}
